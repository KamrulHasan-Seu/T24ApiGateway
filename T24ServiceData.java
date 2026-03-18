package com.ipdc.t24.apigateway;

import java.util.HashMap;

public class T24ServiceData {

	private HashMap<String,String> dataMap;

	public T24ServiceData() {
		dataMap = new HashMap<String,String>();
	}

	public HashMap<String, String> getDataMap() {
		return dataMap;
	}

	public void setDataMap(HashMap<String, String> dataMap) {
		this.dataMap = dataMap;
	}
		
	
}
