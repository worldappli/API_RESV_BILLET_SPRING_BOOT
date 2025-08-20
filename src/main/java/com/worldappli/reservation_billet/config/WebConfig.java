package com.worldappli.reservation_billet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {
	 @Bean
	    public WebMvcConfigurer corsConfigurer() {
	        return new WebMvcConfigurer() {
	            @Override
	            public void addCorsMappings(CorsRegistry registry) {
	                registry.addMapping("/api/**") // applique les règles CORS pour ton API
	                        .allowedOrigins("http://localhost:5173") // autorise ton frontend React Vite
	                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // méthodes HTTP permises
	                        .allowedHeaders("*") // tous les headers autorisés
	                        .allowCredentials(true); // autorise cookies/headers d'auth
	            }
	        };
	    }

}
