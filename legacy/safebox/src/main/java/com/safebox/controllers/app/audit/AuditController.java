package com.safebox.controllers.app.audit;

import javax.ejb.Stateless;
import javax.inject.Inject;

import com.common.service.UtilService;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.repositories.AuditInsertRepository;
import com.safebox.repositories.AuditRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.AuditInsert;

@Stateless
public class AuditController extends AbstractAuditContoller {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private AuditForm auditForm;
	
	@Inject
	private MainPageForm mainPageForm;
	
	@Inject
	private AuditRepository auditService;
	
	@Inject
	private AuditInsertRepository auditInsertService;
	
	@Inject
	private UtilService utilService;
	

	@Override
	public void refresh() {
		
	}

	@Override
	public void initializeForm(String fieldId, Class<?> clazz) throws Exception {
		auditForm.setFieldId(fieldId);
		auditForm.setTableName(utilService.getTableNameFromEntityClass(clazz));
		auditForm.setAuditPageUrl("../../pages/app/audit/audit.xhtml");
	}
	
	private void getAuditInfo() throws Exception{		
		auditForm.setAuditInsert(auditInsertService.findAuditInsert(auditForm.getFieldId(), auditForm.getTableName()));
		
		if(auditForm.getAuditInsert() ==null){
			auditForm.setAuditInsert(new AuditInsert());
			auditForm.getAuditInsert().setInsertedBy("<No Data Found>");			
		}				
		
		
		auditForm.setListAudit(auditService.findAuditByRecordId(auditForm.getFieldId(), auditForm.getTableName()));
	}
	
	public void open() throws Exception{
		getAuditInfo();
		
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setHeader("Audit");
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc(auditForm.getAuditPageUrl());
		mainPageForm.getPageDialog().setWidth("50%");
		mainPageForm.getPageDialog().open();
	}

}
