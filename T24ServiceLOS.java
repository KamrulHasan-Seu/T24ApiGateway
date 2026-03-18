package com.ipdc.t24.apigateway;


import com.ipdc.t24.apigateway.t24client.T24Client;


public class T24ServiceLOS extends T24Service{
	
	   
	protected T24ServiceLOS(T24Client t24Client,ServiceEntity se) throws Exception {
	   super(t24Client,se);
	   secretKeyAlias = "2IvVyuTDE3gwwITbY7mj1adi5uMe3A5S4yNLjMmx19U=";  // if secret key alias is to set other than base class then set here
	   t24Client.setT24user(T24user);
	   if(ServiceMap.encryptionEnabled)
	   	    //t24Client.setT24password(getPlainPassword(secretKeyAlias,T24password));
		   t24Client.setT24password(getPlainPassword(T24password));
	   else
	    	t24Client.setT24password(T24password);
	}

	@Override
	public T24ServiceResponse callT24Service(T24ServiceRequest t24ServiceRequest) throws Exception {
		T24ServiceResponse t24ServiceResponse;
		System.out.println("T24 Service LOS is called in "+t24Client.getClass().getSimpleName()+" mode with User:"+t24Client.getT24user()+" and password :########"); //+t24Client.getT24password()); //+" outcome:"+t24Client.invokeT24(t24ServiceRequest);
		t24ServiceResponse = t24Client.invokeT24(t24ServiceRequest);
	
		return 	t24ServiceResponse;	
	}
	
	

}
