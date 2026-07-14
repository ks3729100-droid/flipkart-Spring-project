package com.flipcart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile;

@SpringBootApplication
public class FlipcarSpringProjectApplication {

	public static void main(String[] args) {
		showDevInviroment();
		SpringApplication.run(FlipcarSpringProjectApplication.class, args);
	}

	 @Profile("dev")
	    public static void showDevInviroment()
	    {
	    	System.out.println("active dev profile....!");
	    }
		
}
