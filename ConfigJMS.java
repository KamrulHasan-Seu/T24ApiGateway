package com.ipdc.t24.apigateway;


import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.naming.Context;

public class ConfigJMS {
			
	private Context initialContext;
	private ConnectionFactory jmsCF;
	private Connection connection;
	private Destination requestQueue;
	private Destination replyQueue; 
	

	public Context getInitialContext() {
		return initialContext;
	}


	public void setInitialContext(Context initialContext) {
		this.initialContext = initialContext;
	}


	public ConnectionFactory getJmsCF() {
		return jmsCF;
	}


	public void setJmsCF(ConnectionFactory jmsCF) {
		this.jmsCF = jmsCF;
	}


	public Connection getConnection() {
		return connection;
	}


	public void setConnection(Connection connection) {
		this.connection = connection;
	}


	public Destination getRequestQueue() {
		return requestQueue;
	}


	public void setRequestQueue(Destination requestQueue) {
		this.requestQueue = requestQueue;
	}


	public Destination getReplyQueue() {
		return replyQueue;
	}


	public void setReplyQueue(Destination replyQueue) {
		this.replyQueue = replyQueue;
	}


		
}
