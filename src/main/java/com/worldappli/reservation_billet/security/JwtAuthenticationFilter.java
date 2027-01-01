package com.worldappli.reservation_billet.security;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.worldappli.reservation_billet.repository.CompagnieRepository;
import com.worldappli.reservation_billet.repository.UtilisateurRepository;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UtilisateurRepository utilisateurRepository;
    private final CompagnieRepository compagnieRepository;

    public JwtAuthenticationFilter(JwtService jwtService, UtilisateurRepository utilisateurRepository,
            CompagnieRepository compagnieRepository) {
        this.jwtService = jwtService;
        this.utilisateurRepository = utilisateurRepository;
        this.compagnieRepository = compagnieRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            // Sans compte valide, la requête continue sans connexion : les routes protégées répondent 401.
            compte(authHeader.substring(7)).ifPresent(compte -> {
                List<GrantedAuthority> autorites = compte.autorite() == null
                        ? List.of()
                        : List.of(new SimpleGrantedAuthority(compte.autorite()));
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(compte, null, autorites);
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
            });
        }

        filterChain.doFilter(request, response);
    }

    /** Le rôle et le statut sont relus en base à chaque requête : un compte bloqué ou supprimé perd l'accès tout de suite. */
    private Optional<CompteConnecte> compte(String token) {
        JwtService.Identite identite;
        try {
            identite = jwtService.validateToken(token);
        } catch (JwtException | IllegalArgumentException | NullPointerException e) {
            return Optional.empty();
        }
        if (identite.type() == CompteConnecte.Type.COMPAGNIE) {
            return compagnieRepository.findByEmail(identite.email())
                    .map(c -> new CompteConnecte(identite.type(), c.getId(), c.getEmail(), false, actif(c.getStatut())));
        }
        return utilisateurRepository.findByEmail(identite.email())
                .map(u -> new CompteConnecte(identite.type(), u.getId(), u.getEmail(),
                        u.getRole() != null && "admin".equalsIgnoreCase(u.getRole().trim()), actif(u.getStatut())));
    }

    private static boolean actif(String statut) {
        return statut != null && "actif".equalsIgnoreCase(statut.trim());
    }
}
