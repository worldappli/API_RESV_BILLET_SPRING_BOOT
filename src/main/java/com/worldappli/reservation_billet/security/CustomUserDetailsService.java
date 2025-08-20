package com.worldappli.reservation_billet.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.worldappli.reservation_billet.model.Utilisateur;
import com.worldappli.reservation_billet.repository.UtilisateurRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	  private final UtilisateurRepository utilisateurRepository;

	    public CustomUserDetailsService(UtilisateurRepository utilisateurRepository) {
	        this.utilisateurRepository = utilisateurRepository;
	    }

	    @Override
	    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
	        // 1️⃣ Cherche l'utilisateur par email dans la BDD
	        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
	                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé : " + email));

	        // 2️⃣ Transforme l'entité Utilisateur en UserDetails Spring Security
	        return User.builder()
	                .username(utilisateur.getEmail())       // email comme username
	                .password(utilisateur.getMotDePasse())    // mot de passe hashé
	                .roles(utilisateur.getRole())           // rôle(s) : USER ou ADMIN
	                .build();
	    }

}
