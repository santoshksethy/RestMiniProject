package com.app.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class StudentConsumingRunner implements CommandLineRunner
{

	@Override
	public void run(String... args) throws Exception
	{
		RestTemplate template= new RestTemplate();
		
		String serviceURL= "http://localhost:9090/SpringRestProj08-MiniProject-Producer/student-api/find/1021";
		
		ResponseEntity<String> response= template.getForEntity(serviceURL, String.class);
		
		System.out.println(response.getHeaders());
		System.out.println(response.getStatusCode());
		System.out.println(response.getBody());

	}

}
