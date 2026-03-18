package com.ipdc.t24.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class T24ApiGatewayApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(T24ApiGatewayApplication.class, args);
		//ConfigJMS c = context.getBean(ConfigJMS.class);
		//System.out.print("JMS Config bean:"+c);
	}

}
