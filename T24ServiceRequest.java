package com.ipdc.t24.apigateway;
 
public class T24ServiceRequest {
	private T24ServiceInfo t24ServiceInfo;
	private T24ServiceData t24ServiceData;
	
	
	public T24ServiceRequest(T24ServiceInfo t24ServiceInfo, T24ServiceData t24ServiceData) {
		super();
		this.t24ServiceInfo = t24ServiceInfo;
		this.t24ServiceData = t24ServiceData;
	}
	public T24ServiceRequest() {
		super();
		this.t24ServiceInfo = new T24ServiceInfo();
		this.t24ServiceData = new T24ServiceData();
	}
	public T24ServiceInfo getT24ServiceInfo() {
		return t24ServiceInfo;
	}
	public void setT24ServiceInfo(T24ServiceInfo t24ServiceInfo) {
		this.t24ServiceInfo = t24ServiceInfo;
	}
	public T24ServiceData getT24ServiceData() {
		return t24ServiceData;
	}
	public void setT24ServiceData(T24ServiceData t24ServiceData) {
		this.t24ServiceData = t24ServiceData;
	}
	
	
	
}
