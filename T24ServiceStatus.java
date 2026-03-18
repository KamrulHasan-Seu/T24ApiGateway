package com.ipdc.t24.apigateway;

import java.util.HashMap;

public class T24ServiceStatus {
	private HashMap<String,String> statusMap;

	public T24ServiceStatus() {
		statusMap = new HashMap<String,String>();
	}
	public HashMap<String, String> getStatusMap() {
		return statusMap;
	}

	public void setStatusMap(HashMap<String, String> statusMap) {
		this.statusMap = statusMap;
	}
	
	
}
