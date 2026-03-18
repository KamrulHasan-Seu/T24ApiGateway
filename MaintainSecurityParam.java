package com.ipdc.t24.apigateway;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class MaintainSecurityParam {

	public static void main(String[] args) throws JsonProcessingException {
		/*
		System.out.println("Start");
		
		SecurityCheck sc = new SecurityCheck();
		//ExVbk0zidm1jZ5aY7mcW1pIJnI9npxSwvSTKFU6saC8=
		String securityAlias = "2IvVyuTDE3gwwITbY7mj1adi5uMe3A5S4yNLjMmx19U=";
		/*******store and retrive key*/
		//sc.getSecretKey();
		//sc.storeKey(securityAlias);
		//sc.retriveKey(securityAlias);
		
		/********encrypt/decrypt*/
		//sc.getSecretKey();
		//String ciperText = sc.encrypt(securityAlias, "123456");
		//System.out.println(ciperText);
		//System.out.println(sc.decrypt(securityAlias, ciperText));
		
		T24ServiceResponse a = new T24ServiceResponse();
		a.setT24ServiceInfo(new T24ServiceInfo());
		a.setT24ServiceData(new T24ServiceData());
		a.setT24ServiceStatus(new T24ServiceStatus());
		a.getT24ServiceInfo().setInfName("crm-los");
		a.getT24ServiceInfo().setServiceId("1001");
		a.getT24ServiceInfo().setPassword("123");
		a.setT24ServiceData(new T24ServiceData());
		a.getT24ServiceDataList().get(0).getDataMap().put("@ID", "19537");
		//a.getT24ServiceData().getDataMap().put("name", "name");
		
		ObjectMapper Obj = new ObjectMapper(); 

        String jsonStr = Obj.writeValueAsString(a); 
        System.out.println(jsonStr); 

	}

}
