package com.example.lab4_secure_api.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicController {
	@GetMapping("/api/public")
	public String publicEndpoint() {
		return "This is public!";
	}
}
