package com.product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ProductController {
	
	@Autowired
	private RestTemplate restTemplate;
	
	@GetMapping("/getProduct")
	public String getProduct() {
		
		return restTemplate.getForObject("http://ORDERSERVIECE/getOrder", String.class);
	}
	
}
