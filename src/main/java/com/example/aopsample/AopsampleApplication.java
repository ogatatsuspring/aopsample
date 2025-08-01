package com.example.aopsample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.aopsample.service.TargetService;

@SpringBootApplication
public class AopsampleApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(AopsampleApplication.class, args);
	}
	
	@Autowired
	private TargetService service;
	
	@Override
	public void run( String... args ) throws Exception {
	  service.sayHello( "太郎" );
	  System.out.println( "■□■□■□■□");
	  service.sayGoodbye( "花子" );
	}

}
