//package com.tcs.boot;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Profile;
//import org.springframework.stereotype.Component;
//
//import jakarta.annotation.PostConstruct;
//
//
//@Component
//@Profile(value= {"dev"})
//public class DummyComponent {
//	
//	
//	@Value("${sample.data}")
//	String data;
//	
//	
//	@Value("${server.port}")
//	String port;
//	
//	@Value("${sample.data2}")
//	String prop;
//	
//	public DummyComponent() {
//		
//	}
//	
//	
//	@PostConstruct
//	public void method() {
//		System.out.println(data);
//		System.out.println(port);
//		System.out.println(prop);
//	}
//	
//	
//	
//	
//	
//	
//	
//	
//	
//	
//}
