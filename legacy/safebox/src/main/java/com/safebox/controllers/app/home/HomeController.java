package com.safebox.controllers.app.home;

import java.math.BigDecimal;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.joda.time.DateTime;
import org.primefaces.model.chart.Axis;
import org.primefaces.model.chart.AxisType;
import org.primefaces.model.chart.CategoryAxis;
import org.primefaces.model.chart.LineChartModel;
import org.primefaces.model.chart.LineChartSeries;

import com.common.service.DateTimeService;
import com.common.standard.OptionSelection;
import com.safebox.conf.ui.FieldColor;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.controllers.common.PageController;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.HomeRepository;
import com.safebox.repositories.PlanningRepository;
import com.safebox.repositories.UserRepository;
import com.safebox.session.AppSession;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningSetup;

@Named
@RequestScoped
public class HomeController extends PageController{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	protected HomeForm homeForm;
	
	@Inject
	protected HomeRepository homeService;
	
	@Inject
	private MainPageForm mainPageForm;		
	
	@Inject
	private DateTimeService dateTimeService;
	
	@Inject
	private BugReportController bugReportController;
	
	@Inject	
	protected SessionProducer sessionProducer;	
	
	@Inject
	private UserRepository userService;
	
	@Inject
	private PlanningRepository planningService;		
	
	@Inject
	private AppSession appSession;
		
	@Override
	public void initializeForm() throws Exception {										
		if(homeForm.isInitialized()){
			return;
		}														
		
		homeForm.setAllAccounts(false);
		setHomeControls();
		checkDisplayRegDeviceWarn();
		refresh();			
		homeForm.setInitialized(true);
	}			
	
	private void setHomeControls() throws Exception{				
		DateTime dt = appSession.getClientDateTime();
		
		homeForm.setChartAccounts(new OptionSelection<Account, String>());
		
		homeForm.getChartAccounts().addList(homeService.getListAccounts(), "name");
		
		if(!homeForm.getChartAccounts().isEmpty()){
			if(sessionProducer.getUser().getDefaultTransAccount()!=null){
				homeForm.getChartAccounts().setSelectedValue(sessionProducer.getUser().getDefaultTransAccount());
			}else{
				homeForm.getChartAccounts().setSelectedElementAt(0);
			}
		}
		
		homeForm.setListPaneAccounts(new LinkedHashMap<String, GroupedAccount>());
		
		/*Build group mad for accounts panel*/		
		if(!homeForm.getChartAccounts().isEmpty()){
			for(Map.Entry<Account, String> entry: homeForm.getChartAccounts().getOptions().entrySet()){
				boolean hasGroup;			
				String groupName;
				if(entry.getKey().getAccountGroup()!=null){
					groupName = entry.getKey().getAccountGroup().getGroupName();
					hasGroup = true;
				}else{
					groupName = "Accounts <No Group Assigned>";
					hasGroup = false;
				}
				
				if(!homeForm.getListPaneAccounts().containsKey(groupName)){				
					homeForm.getListPaneAccounts().put(groupName, new GroupedAccount(new ArrayList<AccountBox>(), (hasGroup?BigDecimal.ZERO:null)));
				}
				
				String color = homeForm.getAccountBoxColor()[0];
				
				if(entry.getKey().getRealBalance().doubleValue()<0){
					color = homeForm.getAccountBoxColor()[2];
				}else{
					if(entry.getKey().getRealBalance().doubleValue() < entry.getKey().getFloorBalance().doubleValue()){
						color = homeForm.getAccountBoxColor()[1];
					}
				}
				
				homeForm.getListPaneAccounts().get(groupName).getListAccountBoxes().add(new AccountBox(entry.getKey(), color));
				if(hasGroup){				
					BigDecimal total = homeForm.getListPaneAccounts().get(groupName).getTotal().add(entry.getKey().getRealBalance());
					homeForm.getListPaneAccounts().get(groupName).setTotal(total);				
				}
			}	
		}
		
		homeForm.setChartMonths(new OptionSelection<Integer, String>());		
		
		int currMonth = dt.getMonthOfYear();		
		
		int i = 0;
		for (String month : dateTimeService.getMonths()) {
			homeForm.getChartMonths().addOption(i+1, month);
			if((i+1) == currMonth){
				homeForm.getChartMonths().setSelectedValue(i+1);
			}
			
			i++;
		}
		
		
		homeForm.setChartYears(new OptionSelection<Integer, Integer>());
		int currY = dt.getYear();
		for(i=currY-10; i<=currY+10;i++){						
			homeForm.getChartYears().addOption(i,i);
			if(i==currY){
				homeForm.getChartYears().setSelectedValue(i);
			}
    	}
	}
	
	/**
	 * Determine whether to display an account information
	 * @param listKey
	 * @param account
	 * @return
	 */
	public boolean displayAccountBox(String listKey, Account account){
		return homeForm.getListPaneAccounts().get(listKey).isShowAll() || !account.isHideFromHome();
	}
	
	/**
	 * Determine whether there is at least one hidden account
	 * @return
	 */
	public boolean resolveLeastOneHiddenAccount(String groupKey){
		for(AccountBox accountBox: homeForm.getListPaneAccounts().get(groupKey).getListAccountBoxes()){
			if(accountBox.getAccount().isHideFromHome()){
				return true;
			}
		}
		return false;
	}
	
	public void refresh() throws Exception{
		boolean okcontinue = true;
    	
		List<Account> lAccounts = new ArrayList<>();
    	
		homeForm.setMaxAmount(0);
		homeForm.setMinAmount(999999999);
		
		if(homeForm.isAllAccounts()){
			if(!homeForm.getChartAccounts().isEmpty()){
				for(Account a: homeForm.getChartAccounts().listKeys()){
					lAccounts.add(a);
				}
			}
		}else{
			lAccounts.add(homeForm.getChartAccounts().getSelectedValue());
		}
		
		okcontinue = (lAccounts!=null && !lAccounts.isEmpty());
		
		if(okcontinue){				
			try{
				
				homeForm.setlSerieValues(homeService.getChartData(lAccounts, 
										 dateTimeService.createDate(homeForm.getChartMonths().getSelectedValue().intValue(),1,
										 homeForm.getChartYears().getSelectedValue().intValue()).toLocalDate().toDate(), 
										 DateTime.now().toLocalDate().toDate(), 
										 homeForm));					
			}catch(Exception e){
				okcontinue = false;
				throw e;
			}
		}
		
		if(okcontinue){
			homeForm.setLinemodel(new LineChartModel());						
			sortSerieValues(); 
    		
    		homeForm.setmSeries(new LinkedHashMap<String,LineChartSeries>());
    		
    		for(int i=0;i<homeForm.getlSerieValues().size();i++){
    			if(!homeForm.getmSeries().containsKey(homeForm.getlSerieValues().get(i).getAccountId())){    			
    				homeForm.getmSeries().put(homeForm.getlSerieValues().get(i).getAccountId(), new LineChartSeries());    				
    				homeForm.getmSeries().get(homeForm.getlSerieValues().get(i).getAccountId()).setLabel(homeForm.getlSerieValues().get(i).getAccountName());    				
    				homeForm.getmSeries().get(homeForm.getlSerieValues().get(i).getAccountId()).setShowMarker(true);    	    		
    			}    			
    			homeForm.getmSeries().get(homeForm.getlSerieValues().get(i).getAccountId()).set(String.valueOf(homeForm.getlSerieValues().get(i).getDay()), homeForm.getlSerieValues().get(i).getAmount()); 
    		}
    		
    		homeForm.setLinemodel(new LineChartModel());    		
    		String[] months = new DateFormatSymbols().getMonths();    		
    		Axis xAxis = new CategoryAxis(months[homeForm.getChartMonths().getSelectedValue()-1] + "/" + homeForm.getChartYears().getSelectedValue().toString());
    		xAxis.setTickAngle(-30);
    		homeForm.getLinemodel().getAxes().put(AxisType.X, xAxis);		 
    		Axis yAxis = homeForm.getLinemodel().getAxis(AxisType.Y);
    		yAxis.setLabel("Balance");    		
    		yAxis.setMin(homeForm.getMinAmount() - 100);
    		yAxis.setMax(homeForm.getMaxAmount() + 100);
    		 
    		homeForm.getLinemodel().setLegendPosition("e");		
    		homeForm.getLinemodel().setExtender("lineChartExtender");
    		 
    		 for(Map.Entry<String, LineChartSeries> entry: homeForm.getmSeries().entrySet()){
    			 homeForm.getLinemodel().addSeries(entry.getValue());
    		 }
		}
		
		PlanningSetup planSeetup = planningService.findOpen();
		if(planSeetup!=null){
			homeForm.setListPlanningValues(planningService.getCalculatedPlanning(planSeetup));		
		}
	}
	
	private void sortSerieValues(){
    	for(int i=0;i<homeForm.getlSerieValues().size()-1;i++){
    		for(int j=i+1;j<homeForm.getlSerieValues().size();j++){
    			if(homeForm.getlSerieValues().get(i).getDay()>homeForm.getlSerieValues().get(j).getDay()){
    				HomeForm.SerieValue aux = homeForm.getlSerieValues().get(i);
    				homeForm.getlSerieValues().set(i, homeForm.getlSerieValues().get(j));
    				homeForm.getlSerieValues().set(j, aux);
    			}
    		}
    	}
    }
	
	public boolean areThereSeries(){
		return (homeForm.getlSerieValues() !=null && homeForm.getlSerieValues().size()>0);
	}
	
	public void maximizeChart(){
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setHeader("Balance Chart");
		mainPageForm.getPageDialog().setResizable(true);
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setWidth("90%");
		mainPageForm.getPageDialog().setSrc("../../pages/app/home/dlgchart.xhtml");	
		mainPageForm.getPageDialog().open();		
	}
	
	public String resolveTotalForeColor(BigDecimal total){
		return (total.doubleValue()<0?FieldColor.RED.getValue():FieldColor.BLUE.getValue());
	}
	
	public void onBugReport() throws Exception{		
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setWidth("45%");
		mainPageForm.getPageDialog().setHeader("Report a Bug");
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc("../../pages/app/home/report-bug.xhtml");
		
		bugReportController.initializeForm(this, null);
		mainPageForm.getPageDialog().open();
	}
	
	/**
	 * Resolve whether to display the warning to register a device for
	 * pattern login based on if user has setup a pattern login
	 * and if the current device is not registered
	 * @return
	 */
	public void checkDisplayRegDeviceWarn(){
		if(sessionProducer.getUser().getPatternLogin()!=null && 
		   !sessionProducer.getUser().getPatternLogin().isEmpty()){
			if(sessionProducer.isDeviceRegistered()){
				homeForm.setDisplayRegWarnPanel(false);
			}else{
				homeForm.setDisplayRegWarnPanel(true);
			}
		}else{
			homeForm.setDisplayRegWarnPanel(false);
		}		
	}
	
	/**
	 * Register this device for pattern login
	 * @throws Exception 
	 */
	public void registerDevice() throws Exception{
		userService.registerDevice();
		homeForm.setDisplayRegWarnPanel(false);		
	}		
	
	/**
	 * Set Flag variable to false
	 */
	public void hideDisplayWarnRegDevice(){
		homeForm.setDisplayRegWarnPanel(false);
	}
}