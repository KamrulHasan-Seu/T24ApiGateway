package com.ipdc.t24.apigateway;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class SpringApplicationContext implements ApplicationContextAware{
	public static ApplicationContext context;
	
	public void setApplicationContext(ApplicationContext ctx) throws BeansException {
	    context = ctx;
	  }
}
