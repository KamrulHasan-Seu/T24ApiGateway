package com.ipdc.t24.apigateway;

import java.util.Map;


public class ServiceMap {

	public static Map<String,ServiceEntity> serviceEntityMap;
	public static boolean encryptionEnabled;
	public static String t24ConnMode;

	public  Map<String, ServiceEntity> getServiceEntityMap() {
		return serviceEntityMap;
	}

	public  void setServiceEntityMap(Map<String, ServiceEntity> serviceEntityMap) {
		this.serviceEntityMap = serviceEntityMap;
	}

	public  String getT24ConnMode() {
		return t24ConnMode;
	}

	public  void setT24ConnMode(String t24ConnMode) {
        this.t24ConnMode = t24ConnMode;
	}

	public  boolean isEncryptionEnabled() {
		return encryptionEnabled;
	}

	public  void setEncryptionEnabled(boolean encryptionEnabled) {
		this.encryptionEnabled = encryptionEnabled;
	}
	
}

