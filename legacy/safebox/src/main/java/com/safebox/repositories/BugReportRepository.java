package com.safebox.repositories;

import java.sql.CallableStatement;

import javax.ejb.Stateless;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.BugReport;

@Stateless
public class BugReportRepository extends AbstractService<BugReport, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	@Override
	public void save(BugReport element) throws Exception {
		element.setId(generateEntityId(BugReport.TABLE));
		
		try(CallableStatement callableStatement = prepareCall(BugReport.SAVE_BUG_REPORT, 5)){
			
			callableStatement.setString(1, element.getId() + "-SAFEBOX");
			callableStatement.setString(2, element.getSubject());
			callableStatement.setString(3, "SBX-" + element.getId());
			callableStatement.setString(4, element.getSubject() + "\n\r\n\r" + element.getDescription() + "\n\r\n\r(Reported by: " + element.getReportedBy() + ")");
			callableStatement.setString(5, element.getType().toString());
			
			callableStatement.executeQuery();
		}		
	}
}
