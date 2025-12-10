package com.tcs.boot;

import java.awt.image.renderable.ContextualRenderedImageFactory;

import org.hibernate.cfg.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import com.tcs.boot.service.LoanService;

@EnableDiscoveryClient
@SpringBootApplication

@PropertySources(value = {@PropertySource("connection.properties"),
		@PropertySource("connection2.properties")})

public class FirstRestApplication implements CommandLineRunner {
	
	
	
	@Value("${username}")
	String username;
	
	Environment environment;
	
//	@Value("${city2}")
//	String city2;
	
	public static void main(String[] args) {
		SpringApplication.run(FirstRestApplication.class, args);
		
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		System.out.println(username);
		//System.out.println(city2);
		
	}

}
