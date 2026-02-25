package com.safeboxJpa.safeboxJpa.model.jpa;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;

import com.safeboxJpa.safeboxJpa.model.enums.BugReportOption;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Entity
@Table(name=BugReport.TABLE)
public class BugReport extends AbstractModel<BugReport>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="bug_report";
	
	public static final String SAVE_BUG_REPORT="save_bug_report";
	
	@Enumerated(EnumType.STRING)
	@Column(name = "report_type", length=30, nullable=false)	
	private BugReportOption type;
	
	@Column(name = "report_subject", length=199, nullable=false)	
	private String subject;
	
	@Column(name = "report_desc", length=399, nullable=false)	
	private String description;
	
	@Column(name = "reported_by", length=60, nullable=false)	
	private String reportedBy;
	
	public static BugReport createInstance(String subject, 
			String description, 
			String reportedBy,
			BugReportOption type){
		BugReport bugReport = new BugReport();
		
		bugReport.setSubject(subject);
		bugReport.setDescription(description);
		bugReport.setReportedBy(reportedBy);
		bugReport.setType(type);
		
		return bugReport;
	}	

	public BugReportOption getType() {
		return type;
	}

	public void setType(BugReportOption type) {
		this.type = type;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getReportedBy() {
		return reportedBy;
	}

	public void setReportedBy(String reportedBy) {
		this.reportedBy = reportedBy;
	}	
}
