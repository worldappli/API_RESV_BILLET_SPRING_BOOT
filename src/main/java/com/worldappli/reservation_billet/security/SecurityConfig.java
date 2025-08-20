package com.worldappli.reservation_billet.security;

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

	public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		.csrf(csrf -> csrf.disable())
		.cors(cors -> cors.configurationSource(corsConfigurationSource())) // ✅ Active CORS avec ton bean
		.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.authorizeHttpRequests(auth -> auth
				.requestMatchers("/api/auth/**").permitAll() // login et register publics
				.anyRequest().authenticated() // toutes les autres routes protégées
				);

		http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	//	 @Bean
	//	    public CorsConfigurationSource corsConfigurationSource() {
	//	        CorsConfiguration configuration = new CorsConfiguration();
	//	        configuration.setAllowedOrigins(Arrays.asList("http://localhost:5173")); // React
	//	        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	//	        configuration.setAllowedHeaders(Arrays.asList("*"));
	//	        configuration.setAllowCredentials(true);
	//
	//	        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	//	        source.registerCorsConfiguration("/**", configuration);
	//	        return (CorsConfigurationSource) source;
	//	    }

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(List.of("http://localhost:5173"));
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

	//    private final JwtAuthenticationFilter jwtAuthenticationFilter;
	//
	//    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
	//        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
	//    }
	//    
	//    @Bean
	//    public PasswordEncoder passwordEncoder() {
	//        return new BCryptPasswordEncoder();
	//    }
	//
	//    @Bean
	//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	//        http
	//                .csrf(csrf -> csrf.disable())
	//                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
	//                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	//                .authorizeHttpRequests(auth -> auth
	//                        .requestMatchers("/api/auth/**").permitAll()   // login et register accessibles
	//                        .anyRequest().authenticated()                 // le reste = token obligatoire
	//                )
	//                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
	//
	//        return http.build();
	//    }
	//
	//    @Bean
	//    public CorsConfigurationSource corsConfigurationSource() {
	//        CorsConfiguration configuration = new CorsConfiguration();
	//        configuration.setAllowedOrigins(Arrays.asList("http://localhost:5173")); // React
	//        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	//        configuration.setAllowedHeaders(Arrays.asList("*"));
	//        configuration.setAllowCredentials(true);
	//
	//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	//        source.registerCorsConfiguration("/**", configuration);
	//        return source;
	//    }
	//
	//    @Bean
	//    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	//        return config.getAuthenticationManager();
	//    }
}