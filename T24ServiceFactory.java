package com.ipdc.t24.apigateway;


import com.ipdc.t24.apigateway.t24client.T24Client;
import com.ipdc.t24.apigateway.t24client.T24ClientJMS;
import com.ipdc.t24.apigateway.t24client.T24ClientRest;

public class T24ServiceFactory {
	
	public static T24Service getT24Service(ServiceEntity se,ServiceMap serviceMap) throws Exception{		
		switch(se.getId()) {
		    case "1000":
			    return new T24ServiceCOM(getT24Client(serviceMap),se);
		    case "2000":
			    return new T24ServiceCOM(getT24Client(serviceMap),se);
			case "1001":
				return new T24ServiceLOS(getT24Client(serviceMap),se);
			case "1002":
				return new T24ServiceLOS(getT24Client(serviceMap),se);   
			default:
				return new T24ServiceCOM(getT24Client(serviceMap),se);			    	
		
		}
		
	}	
	
	public static T24Client getT24Client(ServiceMap serviceMap) throws Exception {
		T24Client tc = null;
		if (serviceMap.getT24ConnMode().equals("JMS")) {
			tc = new T24ClientJMS();
		}else if(serviceMap.getT24ConnMode().equals("TWS")) {
			tc = new T24ClientRest();
		}
		
		return tc;
	}
	
	
}
