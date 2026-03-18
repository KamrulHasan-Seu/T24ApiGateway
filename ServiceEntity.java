package com.ipdc.t24.apigateway;

public class ServiceEntity {
	private String id;
	private String interfaceName;
	private String serviceName;
	private String password;
	private String t24son;
	private String t24Password;
	private String servicetype;
	
	public ServiceEntity(String id, String interfaceName, String serviceName) {
		super();
		this.id = id;
		this.interfaceName = interfaceName;
		this.serviceName = serviceName;
	}
	public ServiceEntity(String id, String interfaceName) {
		super();
		this.id = id;
		this.interfaceName = interfaceName;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getInterfaceName() {
		return interfaceName;
	}
	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getT24son() {
		return t24son;
	}
	public void setT24son(String t24son) {
		this.t24son = t24son;
	}
	public String getT24Password() {
		return t24Password;
	}
	public void setT24Password(String t24Password) {
		this.t24Password = t24Password;
	}
	
	public String getServicetype() {
		return servicetype;
	}
	public void setServicetype(String servicetype) {
		this.servicetype = servicetype;
	}
	@Override
	public String toString() {
		return "ServiceEntity [id=" + id + ", interfaceName=" + interfaceName + ", serviceName=" + serviceName
				+ ", password="+password+" , t24son=" + t24son + ", t24Password="+t24Password+" ]";
	}
	
	
}
