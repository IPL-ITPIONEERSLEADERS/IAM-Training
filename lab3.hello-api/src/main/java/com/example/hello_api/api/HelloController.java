package com.example.hello_api.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	@GetMapping("/api/hello")
	public String hello() {
		return "Hello, World!";
	}
	
	
	@GetMapping("/api/mock-customer")
	public Customer mockCustomer() {
		return new Customer("Daniel",24);
	}
}
