package com.ipdc.t24.apigateway;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
{
    "t24ServiceInfo": {
        "infName": "crm-los",
        "serviceId": "1002",
        "password": "123"
    },
    "t24ServiceData": {
        "dataMap": {
            "MNEMONIC": "M19590", 
            "SHORT.NAME": "CRM-LOS customer", 
            "NAME.1": "CRM-LOS customer", 
            "SECTOR": "1001", 
            "LANGUAGE": "1", 
            "CO.CODE": "BD0010002"
        }
    }
}
/////////////////
{
    "t24ServiceInfo": {
        "infName": "crm-los",
        "serviceId": "1003",
        "password": "123"
    },
    "t24ServiceData": {
        "dataMap": {
            "ARRANGEMENT": "NEW", 
            "ACTIVITY": "DEPOSITS-NEW-ARRANGEMENT", 
            "CUSTOMER": "19537", 
            "EFFECTIVE.DATE": "20200729", 
            "PRODUCT": "IPDC.APS.IND.DP", 
            "CO.CODE": "BD0010002"
        }
    }
}
///////////////////
 * {
    "t24ServiceInfo": {
        "infName": "crm-los",
        "serviceId": "1001",
        "password": "123"
    },
    "t24ServiceData": {
        "dataMap": {
            "enq_selection": "TIN*EQ*419391170680~NATIONAL.ID*EQ*2693014497335", 
        }
    }
}


//////////open OFS format
 * {
    "t24ServiceInfo": {
        "infName": "crm-los"

    },
    "t24ServiceData": {
        "dataMap": {
            "ofs_msg": "IPDC.R.FIND.CUSTOMER,,//BD0010001,,TIN*EQ*419391170680~NATIONAL.ID*EQ*2693014497335,~,*,,"
        }
    }
    
    "t24ServiceInfo": {
        "infName": "crm-los"

    },
    "t24ServiceData": {
        "dataMap": {
            "ofs_msg": "CUSTOMER,INP,//BD0010001,,TIN*EQ*419391170680~NATIONAL.ID*EQ*2693014497335,~,*,,"
        }
    }
}
 */
@RestController
public class IpdcRestWsT24 { 
	//@Context
	private ServletContext context;
	private static String secretKeyAlias= "ExVbk0zidm1jZ5aY7mcW1pIJnI9npxSwvSTKFU6saC8="; 
	public static SecurityCheck sc = new SecurityCheck();
	public static Properties prop;
	private T24Service t24Service;
	private static final Logger logger = LoggerFactory.getLogger(IpdcRestWsT24.class);
	  
	@Autowired
	private ServiceMap serviceMap; 
	
	public IpdcRestWsT24() throws FileNotFoundException, IOException {
		//secretKeyAlias = "ExVbk0zidm1jZ5aY7mcW1pIJnI9npxSwvSTKFU6saC8=";
		//prop = new Properties();
		//prop.load(new FileReader (this.getClass().getClassLoader().getResource("").getPath()+"\\conf.properties"));
		//System.out.println("web service call ok");
		logger.info("Rest Controller servlet IpdcRestWsT24 initialized ");
	}

    
	@GetMapping(path="/t24serviceGet",consumes="application/json",produces="application/json")
	public T24ServiceResponse t24serviceGet(@RequestBody T24ServiceRequest t24ServiceRequest,@RequestHeader Map<String, String> headers) throws Exception {
		T24ServiceResponse t24ServiceResponse;
		t24ServiceRequest.getT24ServiceInfo().setServiceId(headers.get("serviceid"));
		t24ServiceRequest.getT24ServiceInfo().setPassword(headers.get("password"));
		
		t24ServiceResponse = t24service(t24ServiceRequest);
		return t24ServiceResponse;
	}
	
	@PostMapping(path="/t24servicePost",consumes="application/json",produces="application/json")
	public T24ServiceResponse t24servicePost(@RequestBody T24ServiceRequest t24ServiceRequest,@RequestHeader Map<String, String> headers) throws Exception {
		T24ServiceResponse t24ServiceResponse;
		t24ServiceRequest.getT24ServiceInfo().setServiceId(headers.get("serviceid"));
		t24ServiceRequest.getT24ServiceInfo().setPassword(headers.get("password"));
		t24ServiceResponse = t24service(t24ServiceRequest);
		return t24ServiceResponse;
	}
	 
	public T24ServiceResponse t24service(T24ServiceRequest t24ServiceRequest)  {
		logger.info("context parameter:"+serviceMap.getServiceEntityMap());
		ServiceEntity se = new ServiceEntity(t24ServiceRequest.getT24ServiceInfo().getServiceId(),t24ServiceRequest.getT24ServiceInfo().getInfName());
		se.setPassword(t24ServiceRequest.getT24ServiceInfo().getPassword());
		try {
			se = authenticate(se);
		} catch (Exception e1) {
			e1.printStackTrace();
			T24ServiceResponse t24ServiceResponse = new T24ServiceResponse();
			t24ServiceResponse.getT24ServiceStatus().getStatusMap().put("status", "failure");
			t24ServiceResponse.getT24ServiceStatus().getStatusMap().put("err_msg", "Service authentication failed");
			
			return t24ServiceResponse;
		}
		T24ServiceResponse t24ServiceResponse;
		if(se != null) {
			//logger.info("T24 password in map:"+se.getT24Password());
			try {
				t24Service = T24ServiceFactory.getT24Service(se,serviceMap);
				t24ServiceResponse = t24Service.callT24Service(t24ServiceRequest);
			} catch (Exception e) {
				e.printStackTrace();
				t24ServiceResponse = new T24ServiceResponse();
				t24ServiceResponse.setT24ServiceInfo(t24ServiceRequest.getT24ServiceInfo());
				t24ServiceResponse.setT24ServiceData(t24ServiceRequest.getT24ServiceData());
				t24ServiceResponse.setT24ServiceStatus(new T24ServiceStatus());
				t24ServiceResponse.getT24ServiceStatus().getStatusMap().put("status", "failure");
				t24ServiceResponse.getT24ServiceStatus().getStatusMap().put("err_msg", "Calling T24 Service failed");
			}
			
		}else {
			t24ServiceResponse = new T24ServiceResponse();
			t24ServiceResponse.setT24ServiceInfo(t24ServiceRequest.getT24ServiceInfo());
			t24ServiceResponse.setT24ServiceData(t24ServiceRequest.getT24ServiceData());
			t24ServiceResponse.setT24ServiceStatus(new T24ServiceStatus());
			t24ServiceResponse.getT24ServiceStatus().getStatusMap().put("status", "failure");
			t24ServiceResponse.getT24ServiceStatus().getStatusMap().put("err_msg", "Service authentication failed");
		}
		
		t24ServiceResponse.getT24ServiceInfo().setServiceId("");  //clear service id in response object
		t24ServiceResponse.getT24ServiceInfo().setPassword("");  //clear password in response object
		return t24ServiceResponse;
	}
	
	@PostMapping(path="/t24serviceOFS",consumes="application/json",produces="application/json")
	public T24ServiceResponse t24OFSservice(@RequestBody T24ServiceRequest t24ServiceRequest,@RequestHeader Map<String, String> headers) {
		String responseStr = "";
		T24ServiceResponse t24ServiceResponse;
		t24ServiceRequest.getT24ServiceInfo().setServiceId(headers.get("serviceid"));
		t24ServiceRequest.getT24ServiceInfo().setPassword(headers.get("password"));
		t24ServiceResponse = t24service(t24ServiceRequest);
		
		return t24ServiceResponse;
		

	}
	
	public ServiceEntity authenticate(ServiceEntity se) throws Exception {
		
		ServiceEntity result = null;
		//@SuppressWarnings("unchecked")
		//Map<String,ServiceEntity> serviceEntityMap = (Map<String,ServiceEntity>)context.getAttribute("serviceEntityMap");
		
		//System.out.println("Encrypted password Generated:"+sc.generateSecurePassword(secretKeyAlias, se.getPassword()));
		//System.out.println("Encrypted password in map:"+serviceEntityMap.get(se.getId()).getPassword());
		//result = serviceEntityMap.get(se.getId());
		//System.out.println("Encrypted password in map:"+serviceMap.getServiceEntityMap().get(se.getId()).getPassword());
		result = serviceMap.getServiceEntityMap().get(se.getId());
				
		if (result != null) {
			logger.info("Service "+result+" found.");
			if(serviceMap.isEncryptionEnabled()) {  //encryption enabled
				//if(!sc.generateSecurePassword(secretKeyAlias, se.getPassword()).equals(result.getPassword())) {  //if password doesn't match return null
				//logger.info("decrupted password:"+EncryptorAesGcmPassword.decrypt(result.getPassword()));
				if(!EncryptorAesGcmPassword.decrypt(result.getPassword()).equals(se.getPassword())){
					result = null;
				}
			}else {
				logger.info("encryption not enabled");
				if(!se.getPassword().equals(result.getPassword())) {  //if password doesn't match return null
					result = null;
				}
			}
		}
		return result;
		
	}
		
}
