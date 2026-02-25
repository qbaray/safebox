package com.safebox.controllers.app.home;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.BugReportRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.enums.BugReportOption;
import com.safeboxJpa.safeboxJpa.model.jpa.BugReport;

@Named
@RequestScoped
public class BugReportController extends EditDialogController<BugReport, HomeController>{	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Inject
	private BugReportForm bugReportForm;
	
	@Inject
	private BugReportRepository bugReportService;
	
	@Inject
	private SessionProducer sessionProducer;	
	
	@Inject
	private MessageService messageService;
	
	@Override
	public void save() throws Exception {
		
		BugReport bugReport = createModel();
		
		bugReportService.save(bugReport);
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
		messageService.displayApplicationInfoMessage("Bug/Feature report has been sent");		
	}	

	@Override
	public void initializeForm(HomeController parentController, BugReport editModel) {
		bugReportForm.setParentController(parentController);
		
		bugReportForm.setBugReportOptions(new OptionSelection<BugReportOption, String>());
		
		populateEditField();
	}

	@Override
	public void populateEditField() {
		for(BugReportOption option: BugReportOption.values()){
			bugReportForm.getBugReportOptions().addOption(option, option.getOption());
		}
		
		bugReportForm.getBugReportOptions().setSelectedValue(BugReportOption.BUG);
		
		bugReportForm.setSubject("");
		bugReportForm.setMessage("");
	}

	@Override
	public BugReport createModel() {
		BugReport bugReport = BugReport.createInstance(bugReportForm.getSubject(), 
				bugReportForm.getMessage(),
				sessionProducer.getUser().getFullName(),
				bugReportForm.getBugReportOptions().getSelectedValue());
		
		return bugReport;
	}
}
