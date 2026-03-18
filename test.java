package com.ipdc.t24.apigateway;

public class test {

	public static void main(String[] args) {
		String ofsString = "IPDC.R.FIND.CUSTOMER,,OMAR02/123456/BD0010001/sfds///,,TIN*EQ*419391170680~NATIONAL.ID*EQ*2693014497335,~,*,,";
		
		String[] ofsStrArray = ofsString.split(",",-1);
		StringBuilder ofs_msg = new StringBuilder();
		for (int i =0;i<ofsStrArray.length;i++) {
			if (i < 2) ofs_msg.append(ofsStrArray[i]+",");
			else {
				if (i==2) {
					String user = ofsStrArray[i].substring(0,ofsStrArray[i].indexOf("/"));
					String rest = ofsStrArray[i].substring(ofsStrArray[i].indexOf("/"));
					ofs_msg.append(user+"/*******"+rest.substring(rest.indexOf("/",1))+",");
				} else {
					ofs_msg.append(ofsStrArray[i]);
					if (i < ofsStrArray.length -1) ofs_msg.append(",");
				}
					
			}
				
		}

		System.out.println(ofs_msg);
	}

}
