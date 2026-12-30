package com.akib.secondSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SecondSpringBootApplication {

	public static void main(String[] args) {
		ApplicationContext context =SpringApplication.run(SecondSpringBootApplication.class, args);

		Dev d = context.getBean(Dev.class);
		d.build();
	}

}
