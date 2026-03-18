package com.ipdc.t24.apigateway;

import java.util.ArrayList;
import java.util.List;

public class T24ServiceResponse {
	private T24ServiceInfo t24ServiceInfo;
	private List<T24ServiceData> t24ServiceDataList = new ArrayList<T24ServiceData>();
	private T24ServiceStatus t24ServiceStatus;
	
	
	public T24ServiceResponse() {
		this.t24ServiceInfo = new T24ServiceInfo();
		this.t24ServiceDataList = new ArrayList<T24ServiceData>();
		this.t24ServiceStatus = new T24ServiceStatus();;
	}
	public T24ServiceInfo getT24ServiceInfo() {
		return t24ServiceInfo;
	}
	public void setT24ServiceInfo(T24ServiceInfo t24ServiceInfo) {
		this.t24ServiceInfo = t24ServiceInfo;
	}
	public List<T24ServiceData> getT24ServiceDataList() {
		return t24ServiceDataList;
	}
	public void setT24ServiceData(T24ServiceData t24ServiceData) {
		this.t24ServiceDataList.add(t24ServiceData);
	}
	public T24ServiceStatus getT24ServiceStatus() {
		return t24ServiceStatus;
	}
	public void setT24ServiceStatus(T24ServiceStatus t24ServiceStatus) {
		this.t24ServiceStatus = t24ServiceStatus;
	}
	
	public void clearT24ServiceData () {
		this.t24ServiceDataList.clear();
	}
	
}
