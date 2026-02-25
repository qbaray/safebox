package com.safebox.repositories;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.inject.Inject;

import org.joda.time.DateTime;

import com.common.service.DateTimeService;
import com.safebox.comparator.SerieValueComparator;
import com.safebox.controllers.app.home.HomeForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;

@Stateless
public class HomeRepository implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	protected AccountRepository accountService;
	
	@Inject
	protected TransactionRepository transactionService;
	
	@Inject
	private DateTimeService dateTimeService;
	
	public List<Account> getListAccounts() throws Exception{		
		return accountService.getListAccounts();
	}
	
	public List<Transaction> getLastBalancexDay(List<Account> accounts, Date fromDate, Date toDate) throws Exception{
		return transactionService.getLastBalancexDay(accounts, fromDate, toDate);
	}
	
	public List<Transaction> findTransactionsForDateLessThan(Date transDate) throws Exception{
		return transactionService.findTransactionsForDateLessThan(transDate);
	}
	
	public List<HomeForm.SerieValue> getChartData(List<Account> lAccounts, Date fromDate, Date toDate, HomeForm homeForm) throws Exception{
		List<HomeForm.SerieValue> lSeries = new ArrayList<>();
		
		List<Transaction> lResult = getLastBalancexDay(lAccounts, fromDate, toDate);
				
		Map<String, DateTime> prevDate = new LinkedHashMap<>();
		Map<String, List<Transaction>> mTrans = new LinkedHashMap<>();
		for(Transaction trans: lResult){
			if(!mTrans.containsKey(trans.getAccount().getId())){
				mTrans.put(trans.getAccount().getId(), new ArrayList<Transaction>());
				prevDate.put(trans.getAccount().getId(), null);	
			}			
			
			if(prevDate.get(trans.getAccount().getId()) == null ||
					dateTimeService.compareToDate(prevDate.get(trans.getAccount().getId()), new DateTime(trans.getTransactionDate()))!=0){
				prevDate.put(trans.getAccount().getId(), new DateTime(trans.getTransactionDate()));
				mTrans.get(trans.getAccount().getId()).add(trans);
			}						
		}		
		
		for(Map.Entry<String, List<Transaction>> entry: mTrans.entrySet()){
			int day = 0;
			int prevDay = 0;
			double dayBalance = 0d;
			int loopCount = 0;
			for(Transaction trans: entry.getValue()){
				day = new DateTime(trans.getTransactionDate()).getDayOfMonth();
				dayBalance = trans.getRealBalance().doubleValue();
				
				if(loopCount==0 && day != 1){
					for(int h=1; h<day; h++){
						lSeries.add(homeForm .new SerieValue(entry.getKey(), h ,dayBalance, entry.getValue().get(0).getAccount().getName()));
					}
				}
				
				if(prevDay!=0){
					if(day - 1 != prevDay){
						for(int h=prevDay+1; h<day; h++){
							lSeries.add(homeForm .new SerieValue(entry.getKey(), h ,dayBalance, entry.getValue().get(0).getAccount().getName()));
						}
					}
				}
				
				prevDay = day;
				
				if(homeForm.getMaxAmount() < dayBalance){
					homeForm.setMaxAmount(dayBalance);
				}
			
				if(homeForm.getMinAmount() > dayBalance){
					homeForm.setMinAmount(dayBalance);
				}
				
				lSeries.add(homeForm .new SerieValue(entry.getKey(), day,dayBalance, entry.getValue().get(0).getAccount().getName()));
				
				loopCount++;
			}				
			
			
			int lastDay = new DateTime(toDate).getDayOfMonth();
			if(day < lastDay){
				for(int h=day+1; h<=lastDay; h++){
					lSeries.add(homeForm .new SerieValue(entry.getKey(), h ,dayBalance, entry.getValue().get(0).getAccount().getName()));
				}
			}
		}		
		
		return lSeries;
	}	
}
