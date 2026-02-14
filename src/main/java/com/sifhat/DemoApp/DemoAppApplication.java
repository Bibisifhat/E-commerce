package com.sifhat.DemoApp;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoAppApplication {

	public static void main(String[] args) {

		//Run IoC container (spring container) which is in JVM where objects of classes are created
		//creates all Spring-managed objects (beans)
		ApplicationContext context = SpringApplication.run(DemoAppApplication.class, args);

		//fetch the Hello bean from Spring IOC container 
		Hello obj = context.getBean(Hello.class); //Get object of Hello class 

		obj.greet();

	}

}
