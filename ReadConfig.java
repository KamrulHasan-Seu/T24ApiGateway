package com.ipdc.t24.apigateway;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import org.w3c.dom.Node;
import org.w3c.dom.Element;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadConfig {
	private File file;
	private DocumentBuilder dBuilder;
	private Document doc;
     
	public ReadConfig(String fileName) throws ParserConfigurationException, SAXException, IOException {
		file = new File(fileName);

		dBuilder = DocumentBuilderFactory.newInstance()
	                             .newDocumentBuilder();
		doc = dBuilder.parse(file);
		//System.out.println("Root element :" + doc.getDocumentElement().getNodeName());
		

	}
	
	public List<ServiceEntity> populateServiceEntity() {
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
		               
		        
		               serviceEntities.add(se);
		               
		           }
	        	}
        	}
        }
        return serviceEntities;
	}
     
	
    public String getElementText(String elementTagName) {
    	return doc.getElementsByTagName(elementTagName).item(0).getTextContent().trim();
    }
	
}
