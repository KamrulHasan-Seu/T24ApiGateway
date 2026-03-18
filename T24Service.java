package com.ipdc.t24.apigateway;

import java.util.Map;

import javax.jms.JMSException;

import org.springframework.beans.factory.annotation.Autowired;

import com.ipdc.t24.apigateway.t24client.T24Client;

//import org.json.JSONObject;


public abstract class T24Service {
	protected static String secretKeyAlias= "ExVbk0zidm1jZ5aY7mcW1pIJnI9npxSwvSTKFU6saC8=";
	protected T24Client t24Client;
	protected ServiceEntity se;
	protected String T24user;
	protected String T24password;
	protected static SecurityCheck sc = new SecurityCheck();

	 
	protected T24Service(T24Client twsClient,ServiceEntity se){
		this.t24Client = twsClient;
		this.se = se;
		this.T24user = se.getT24son();
		this.T24password = se.getT24Password();
	}
	
	
	protected T24Client getT24Client() {
		return t24Client;
	}


	protected void setT24Client(T24Client t24Client) {
		this.t24Client = t24Client;
	}


	protected String getT24user() {
		return T24user;
	}

	public void setT24user(String t24user) {
		T24user = t24user;
	}

	protected String getT24password() {
		return T24password;
	}

	public void setT24password(String t24password) {
		T24password = t24password;
	}
	
	protected String getPlainPassword(String secretKeyAlias,String encryptedPassword){
		return sc.decrypt(secretKeyAlias, T24password);
		
	}
	protected String getPlainPassword(String encryptedPassword) throws Exception{
		return EncryptorAesGcmPassword.decrypt(encryptedPassword);
	}
    
    public String callT24OFS(String ofsString) throws JMSException {
    	String ofsResponse = "";
    	ofsResponse = t24Client.invokeT24OFS(ofsString);
    	return ofsResponse;
    }
	//public abstract String callT24Service(JSONObject obj);
	public abstract T24ServiceResponse callT24Service(T24ServiceRequest t24ServiceRequest) throws Exception;
	
}
