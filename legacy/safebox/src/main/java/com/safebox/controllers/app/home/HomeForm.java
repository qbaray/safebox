package com.safebox.controllers.app.home;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;
import org.primefaces.model.chart.LineChartModel;
import org.primefaces.model.chart.LineChartSeries;

import com.common.standard.OptionSelection;
import com.safebox.controllers.app.planning.PlanningValue;
import com.safebox.controllers.common.PageForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;

@Named
@ViewScoped
public class HomeForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		
	/**
	 * Flag for displaying all accounts in chart or not
	 */
	private boolean allAccounts;
	
	/**
	 * Flag to determine whether to display or not
	 * the warning to register a device for pattern login
	 */
	private boolean displayRegWarnPanel;
	
	/**
	 * List of Accounts to display chart
	 */
	private OptionSelection<Account, String> chartAccounts;
	
	/**
	 * List of accounts displayed in pane grouped by Account Groups
	 */
	private Map<String, GroupedAccount> listPaneAccounts;	
	
	/**
	 * List of Months
	 */
	private OptionSelection<Integer, String> chartMonths;
		
	/**
	 * List of years
	 */
	private OptionSelection<Integer, Integer> chartYears;
	
	/**
	 * Account Box color
	 */
	final private String[] accountBoxColor = {"#428acb", "#f0ad4e", "#f66e55"};	
	
	/**
	 * Line Model for chart
	 */
	private LineChartModel linemodel;
	
	/**
	 * Chart Serie
	 */
	private List<SerieValue> lSerieValues;
	
	/**
	 * Chart series
	 */
	private Map<String, LineChartSeries>  mSeries;
	
	/**
	 * Min Amount in chart data
	 * @author Ray
	 *
	 */
	private double minAmount;
	
	/**
	 * Max Amount in chart data
	 */
	private double maxAmount;
	
	/**
	 * List of calculated planning values
	 */
	private List<PlanningValue> listPlanningValues;
	
	/*Inner Class*/
	public class SerieValue implements Serializable{
		/**
		 * 
		 */
		private static final long serialVersionUID = 1L;
		public SerieValue(String accountId, int day, double amount, String accountName){
			this.accountId = accountId;
			this.day = day;
			this.amount = amount;
			this.accountName = accountName;
		}
		
		/**
		 * @return the accountId
		 */
		public String getAccountId() {
			return accountId;
		}
		/**
		 * @param accountId the accountId to set
		 */
		public void setAccountId(String accountId) {
			this.accountId = accountId;
		}
		/**
		 * @return the day
		 */
		public int getDay() {
			return day;
		}
		/**
		 * @param day the day to set
		 */
		public void setDay(int day) {
			this.day = day;
		}
		/**
		 * @return the amount
		 */
		public double getAmount() {
			return amount;
		}
		/**
		 * @param amount the amount to set
		 */
		public void setAmount(double amount) {
			this.amount = amount;
		}
		/**
		 * @return the accountName
		 */
		public String getAccountName() {
			return accountName;
		}
		/**
		 * @param accountName the accountName to set
		 */
		public void setAccountName(String accountName) {
			this.accountName = accountName;
		}



		private String accountId;
		private int day;
		private double amount;
		private String accountName;
	}
		
	/* ******************************************************* */

	/**
	 * @return the allAccounts
	 */
	public boolean isAllAccounts() {
		return allAccounts;
	}

	/**
	 * @param allAccounts the allAccounts to set
	 */
	public void setAllAccounts(boolean allAccounts) {
		this.allAccounts = allAccounts;
	}

	

	public OptionSelection<Account, String> getChartAccounts() {
		return chartAccounts;
	}

	public void setChartAccounts(OptionSelection<Account, String> chartAccounts) {
		this.chartAccounts = chartAccounts;
	}
	
	/**
	 * @return the chartMonths
	 */
	public OptionSelection<Integer, String> getChartMonths() {
		return chartMonths;
	}

	/**
	 * @param chartMonths the chartMonths to set
	 */
	public void setChartMonths(OptionSelection<Integer, String> chartMonths) {
		this.chartMonths = chartMonths;
	}

	/**
	 * @return the chartYears
	 */
	public OptionSelection<Integer, Integer> getChartYears() {
		return chartYears;
	}

	/**
	 * @param chartYears the chartYears to set
	 */
	public void setChartYears(OptionSelection<Integer, Integer> chartYears) {
		this.chartYears = chartYears;
	}

	/**
	 * @return the accountBoxColor
	 */
	public String[] getAccountBoxColor() {
		return accountBoxColor;
	}		

	public LineChartModel getLinemodel() {
		return linemodel;
	}

	public void setLinemodel(LineChartModel linemodel) {
		this.linemodel = linemodel;
	}

	public List<SerieValue> getlSerieValues() {
		return lSerieValues;
	}

	public void setlSerieValues(List<SerieValue> lSerieValues) {
		this.lSerieValues = lSerieValues;
	}

	/**
	 * @return the mSeries
	 */
	public Map<String, LineChartSeries> getmSeries() {
		return mSeries;
	}

	/**
	 * @param mSeries the mSeries to set
	 */
	public void setmSeries(Map<String, LineChartSeries> mSeries) {
		this.mSeries = mSeries;
	}

	/**
	 * @return the minAmount
	 */
	public double getMinAmount() {
		return minAmount;
	}

	/**
	 * @param minAmount the minAmount to set
	 */
	public void setMinAmount(double minAmount) {
		this.minAmount = minAmount;
	}

	/**
	 * @return the maxAmount
	 */
	public double getMaxAmount() {
		return maxAmount;
	}

	/**
	 * @param maxAmount the maxAmount to set
	 */
	public void setMaxAmount(double maxAmount) {
		this.maxAmount = maxAmount;
	}

	public Map<String, GroupedAccount> getListPaneAccounts() {
		return listPaneAccounts;
	}

	public void setListPaneAccounts(Map<String, GroupedAccount> listPaneAccounts) {
		this.listPaneAccounts = listPaneAccounts;
	}

	public boolean isDisplayRegWarnPanel() {
		return displayRegWarnPanel;
	}

	public void setDisplayRegWarnPanel(boolean displayRegWarnPanel) {
		this.displayRegWarnPanel = displayRegWarnPanel;
	}

	public List<PlanningValue> getListPlanningValues() {
		return listPlanningValues;
	}

	public void setListPlanningValues(List<PlanningValue> listPlanningValues) {
		this.listPlanningValues = listPlanningValues;
	}		
}
