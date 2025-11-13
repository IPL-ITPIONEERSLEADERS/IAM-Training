package com.example.lab4_secure_api.api;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecureController {
	@GetMapping("/api/hello")
	public String hello(@AuthenticationPrincipal Jwt jwt) {
		return "Hello, " + jwt.getSubject() + "!";
	}

	@GetMapping("/api/user")
	public String user() {
		return "Welcome, regular user!";
	}

	@GetMapping("/api/admin")
	public String admin() {
		return "Welcome, admin!";
	}
}