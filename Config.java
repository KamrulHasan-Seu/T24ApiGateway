package com.ipdc.t24.apigateway;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.naming.Context;
import javax.naming.InitialContext;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

@Configuration
public class Config {

	@Value("${initial_context_factory}")
	String init_cntxt_factory;
	
	@Value("${provider_url}")
	String provider_url;
	
	@Value("${security_principal}")	
	String security_principal;

	@Value("${security_credential}")
	String security_credential;

	@Value("${msg_timout_in_millisecs}")
	public static long msgTimeoutInmillsecs;
	
	private static final Logger logger = LoggerFactory.getLogger(Config.class);
	
	@Bean @Lazy		
	public ConfigJMS getConfigJMS() throws FileNotFoundException, IOException, Exception {
        Properties env = new Properties();
	       
        ConfigJMS c = new ConfigJMS();
        env.put(Context.INITIAL_CONTEXT_FACTORY, init_cntxt_factory);
        env.put(Context.PROVIDER_URL, provider_url);
        env.put(Context.SECURITY_PRINCIPAL, security_principal);
        env.put(Context.SECURITY_CREDENTIALS,security_credential);
        
		c.setInitialContext(new InitialContext(env));
		c.setJmsCF((ConnectionFactory) c.getInitialContext().lookup("jms/RemoteConnectionFactory"));
		c.setConnection(c.getJmsCF().createConnection()); 
		c.setRequestQueue((Destination) c.getInitialContext().lookup("jms/queue/t24OFSQueue"));
		c.setReplyQueue((Destination) c.getInitialContext().lookup("jms/queue/t24OFSReplyQueue"));
		return c;
	}

	@Bean
	public ServiceMap getServicMap() throws ParserConfigurationException, SAXException, IOException {
		ServiceMap serviceMap = new ServiceMap();
//		Resource resource = new ClassPathResource("config.xml");

		//File file = resource.getFile();
		//InputStream is = resource.getInputStream();
		InputStream is = new FileInputStream("config.xml");
		DocumentBuilder dBuilder = DocumentBuilderFactory.newInstance()
	                             .newDocumentBuilder();
		//Document doc = dBuilder.parse(file);
		Document doc = dBuilder.parse(is);
	
		List<ServiceEntity> serviceEntities = new ArrayList<ServiceEntity>();
		ServiceEntity se;
		NodeList infList = doc.getElementsByTagName("interfaces").item(0).getChildNodes();
        
        for (int infCnt = 0; infCnt < infList.getLength(); infCnt++) {
           Node inf = infList.item(infCnt);
           if (inf.getNodeType() == Node.ELEMENT_NODE) {
               Element infElement = (Element) inf;
               String infName = infElement.getElementsByTagName("interface-name").item(0).getTextContent();
               NodeList srvList = infElement.getElementsByTagName("service");
	           for(int srvCnt = 0;srvCnt<srvList.getLength();srvCnt++)  { 
	        	   Node srv = srvList.item(srvCnt);
		           if (srv.getNodeType() == Node.ELEMENT_NODE) {
		               Element srvElement = (Element) srv;
		               se = new ServiceEntity(srvElement.getAttribute("id"),infName
		            		               ,srvElement.getElementsByTagName("servicename").item(0).getTextContent());
		              // se.setPassword(srvElement.getElementsByTagName("password").item(0).getTextContent());
		             //  se.setT24son(srvElement.getElementsByTagName("t24son").item(0).getTextContent());
		              // se.setT24Password(srvElement.getElementsByTagName("t24password").item(0).getTextContent());
		               if(srvElement.getElementsByTagName("password").item(0) != null)
		            	   se.setPassword(srvElement.getElementsByTagName("password").item(0).getTextContent());
		               else
		            	   se.setPassword(infElement.getElementsByTagName("interface-default-password").item(0).getTextContent());
		               
		               if(srvElement.getElementsByTagName("t24son").item(0) != null)
		            	   se.setT24son(srvElement.getElementsByTagName("t24son").item(0).getTextContent());
		               else
		            	   se.setT24son(infElement.getElementsByTagName("interface-default-t24son").item(0).getTextContent());
		               
		               if(srvElement.getElementsByTagName("t24password").item(0) != null)
		            	   se.setT24Password(srvElement.getElementsByTagName("t24password").item(0).getTextContent());
		               else
		            	   se.setT24Password(infElement.getElementsByTagName("interface-default-t24password").item(0).getTextContent());
		               
		               
		               
		               se.setServicetype(srvElement.getElementsByTagName("servicetype").item(0).getTextContent());
		               serviceEntities.add(se);
		           }
	        	}
        	}
        }
        if (serviceEntities != null) {
			
			Map<String,ServiceEntity> serviceEntityMap = new HashMap<String,ServiceEntity>();
			for(int temp =0;temp<serviceEntities.size();temp++) {
				serviceEntityMap.put(serviceEntities.get(temp).getId(),serviceEntities.get(temp));
			}
			//arg0.getServletContext().setAttribute("serviceEntityMap", serviceEntityMap); 	
			
			serviceMap.setServiceEntityMap(serviceEntityMap);
			serviceMap.setEncryptionEnabled(true);
			serviceMap.setT24ConnMode(doc.getElementsByTagName("connection-mode").item(0).getTextContent().trim());
			
			logger.info("Service Entity Map:"+serviceEntityMap);
		}
		return serviceMap;
	}
	
		
	
}
