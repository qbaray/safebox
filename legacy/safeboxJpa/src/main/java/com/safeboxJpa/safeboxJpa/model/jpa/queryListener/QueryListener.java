package com.safeboxJpa.safeboxJpa.model.jpa.queryListener;

import org.eclipse.persistence.sessions.Session;
import org.eclipse.persistence.sessions.factories.SessionCustomizer;

public class QueryListener implements SessionCustomizer {

	public void customize(Session aSession) throws Exception {
		System.out.println("log " + aSession.getLog() );
	}
	
}
