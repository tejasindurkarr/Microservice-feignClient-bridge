 package com.tejasandjava.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.tejasandjava.GreetAPIClient;

@RestController
public class WelcomeRestController {
	
	//***** This is RESt method to connect APis but is outdated******
//	@Autowired
//	RestTemplate restTemplate;
	
	
	//******* FeignClient method this is recommended *********
	@Autowired
	GreetAPIClient apiClient;
	
	@GetMapping("/welcome0")
	public String welcommsg() {
		
		//String greetApiResponse = restTemplate.getForObject("http://localhost:9090/", String.class);
		
		String greetApiResponse = apiClient.getGreetApiResponse();
		String msg="Welcome, we are learning microservices";
		
		return greetApiResponse + msg;
	}

}
