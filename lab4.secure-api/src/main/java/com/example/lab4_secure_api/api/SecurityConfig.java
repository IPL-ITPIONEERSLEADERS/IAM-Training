package com.example.lab4_secure_api.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import com.example.lab4_secure_api.confiiig.JwtAuthConverter;

@Configuration
public class SecurityConfig {

	/*
	 * @Bean public SecurityFilterChain filterChain(HttpSecurity http) throws
	 * Exception { http.authorizeHttpRequests(auth ->
	 * auth.requestMatchers("/api/public").permitAll().anyRequest().authenticated())
	 * .oauth2ResourceServer(oauth2 -> oauth2.jwt()); return http.build(); }
	 */
	
	private final JwtAuthConverter jwtAuthConverter;

	public SecurityConfig(JwtAuthConverter jwtAuthConverter) {
		this.jwtAuthConverter = jwtAuthConverter;
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth.requestMatchers("/api/public").permitAll().requestMatchers("/api/user")
				.hasRole("USER").requestMatchers("/api/admin").hasRole("ADMIN").anyRequest().authenticated())
				.oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthConverter)));
		return http.build();
	}
}