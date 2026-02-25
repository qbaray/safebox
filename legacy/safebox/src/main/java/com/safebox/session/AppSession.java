package com.safebox.session;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import javax.enterprise.context.SessionScoped;
import javax.inject.Named;

import org.joda.time.DateTime;
import org.primefaces.context.RequestContext;

@Named
@SessionScoped
public class AppSession implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String clientTime;

	/*Get the client Time*/
	public DateTime getClientDateTime() throws ParseException{
		RequestContext.getCurrentInstance().execute("setClientTime();");
		if(this.clientTime==null) {
			return DateTime.now();
		}else {
			DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
			return new DateTime(df.parse(this.clientTime));
		}
	}
	
	public String getClientTime() {
		return clientTime;
	}	

	public void setClientTime(String clientTime) {
		this.clientTime = clientTime;
	}	
}
