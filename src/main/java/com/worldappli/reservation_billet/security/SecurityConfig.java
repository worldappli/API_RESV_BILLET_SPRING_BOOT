package com.worldappli.reservation_billet.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import jakarta.servlet.DispatcherType;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {

	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	private final List<String> originesAutorisees;

	public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
			@Value("${app.frontend.url}") List<String> originesAutorisees) {
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
		this.originesAutorisees = originesAutorisees;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		.csrf(csrf -> csrf.disable())
		.cors(cors -> cors.configurationSource(corsConfigurationSource())) // ✅ Active CORS avec ton bean
		.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.authorizeHttpRequests(auth -> auth
				.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
				// connexion, inscription et activation de compte
				.requestMatchers(HttpMethod.POST, "/api/auth/login", "/api/auth/c/login").permitAll()
				.requestMatchers(HttpMethod.POST, "/api/utilisateur", "/api/compagnie").permitAll()
				.requestMatchers(HttpMethod.GET, "/api/verification", "/api/c/verification").permitAll()
				// un compte pas encore activé peut seulement lire son propre statut
				.requestMatchers(HttpMethod.GET, "/api/auth/me").authenticated()
				.requestMatchers(HttpMethod.GET, "/api/auth/c/me").authenticated()
				.requestMatchers(HttpMethod.GET, "/api/utilisateur").hasRole("ADMIN")
				// l'offre de transport est gérée par les compagnies
				.requestMatchers(HttpMethod.GET, "/api/transport/**", "/api/gare/**", "/api/trajet/**", "/api/horaire/**")
					.hasAnyRole("CLIENT", "COMPAGNIE", "ADMIN")
				.requestMatchers("/api/transport/**", "/api/gare/**", "/api/trajet/**", "/api/horaire/**")
					.hasAnyRole("COMPAGNIE", "ADMIN")
				// les encaissements sont enregistrés par la compagnie ou l'admin, jamais par le client
				.requestMatchers(HttpMethod.GET, "/api/paiement/**").hasAnyRole("CLIENT", "COMPAGNIE", "ADMIN")
				.requestMatchers("/api/paiement/**").hasAnyRole("COMPAGNIE", "ADMIN")
				// le reste : compte activé, puis contrôle du propriétaire dans les services
				.anyRequest().hasAnyRole("CLIENT", "COMPAGNIE", "ADMIN")
				)
		.exceptionHandling(ex -> ex.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)));

		http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
	

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(originesAutorisees);
		configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
		configuration.setAllowedHeaders(List.of("*"));
		configuration.setAllowCredentials(true);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
	}


    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
		return authConfig.getAuthenticationManager();
	}

    @Bean
    PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}