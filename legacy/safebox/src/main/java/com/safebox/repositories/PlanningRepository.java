package com.safebox.repositories;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import org.joda.time.DateTime;

import com.common.service.DateTimeService;
import com.safebox.controllers.app.planning.PlanningValue;
import com.safebox.repositories.comm.AbstractService;
import com.safebox.session.AppSession;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningAccount;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningSetup;

@Stateless
public class PlanningRepository extends AbstractService<PlanningSetup, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private DateTimeService dateTimeService;
	
	@Inject
	private PlanningAccountRepository planningAccountService;
	
	@Inject
	private AppSession appSession;
	
	/**
	 * Find open planning
	 * @return
	 * @throws Exception
	 */
	public PlanningSetup findOpen() throws Exception{
		TypedQuery<PlanningSetup> query = entityManager.createNamedQuery(PlanningSetup.QUERY_FIND_OPEN, PlanningSetup.class);
		query.setParameter(PlanningSetup.PARAM_USER, sessionProducer.getUser());
		
		PlanningSetup planningSetup = getSingleResult(query);
		
		if(planningSetup!=null){
			planningSetup.setListAccounts(planningAccountService.findAllForPlanning(planningSetup));
		}
		
		return planningSetup;
	}
	
	/**
	 * Determine whether the passed in accounts
	 * is part of the open planning
	 * @param account
	 * @return
	 * @throws Exception 
	 */
	public boolean isAccountInOpenPlanning(Account account) throws Exception{
		PlanningSetup planningSetup = findOpen();
		
		if(planningSetup!=null){
			for(PlanningAccount planAcc: planningSetup.getListAccounts()){
				if(planAcc.getAccount().equals(account)){
					return true;
				}
			}
		}		
		return false;
	}
	
	
	/***
	 * Find all planning
	 * @return
	 * @throws Exception
	 */
	public List<PlanningSetup> findAll() throws Exception{
		TypedQuery<PlanningSetup> query = entityManager.createNamedQuery(PlanningSetup.QUERY_FIND_ALL, PlanningSetup.class);
		query.setParameter(PlanningSetup.PARAM_USER, sessionProducer.getUser());
		
		List<PlanningSetup> planningSetups = getResultList(query);
		
		for(PlanningSetup planningSetup: planningSetups){
			planningSetup.setListAccounts(planningAccountService.findAllForPlanning(planningSetup));
		}
				
		
		return planningSetups;
	}
	
	/**
	 * Get a list of calculated planning for Open Planning
	 * @return
	 * @throws Exception 
	 */
	public List<PlanningValue> getCalculatedPlanning() throws Exception{				
		
		return getCalculatedPlanning(findOpen());
	}	
	
	/**
	 * Get a list of calculated planning for the passed in Planning
	 * @return
	 * @throws Exception 
	 */
	@SuppressWarnings("unchecked")
	public List<PlanningValue> getCalculatedPlanning(PlanningSetup planningSetup) throws Exception{
		
		List<PlanningValue> listPlanValues = null;	
		
		DateTime dFrom = new DateTime(planningSetup.getFromDate());
		DateTime dTo = new DateTime(planningSetup.getToDate());
		
		String sAccounts = "";
		for(int i=0; i<planningSetup.getListAccounts().size(); i++){
			sAccounts += "'" + planningSetup.getListAccounts().get(i).getAccount().getId() + "'";
			if(i<planningSetup.getListAccounts().size()-1){
				sAccounts += ",";
			}
		}
		
		Query query1 = entityManager.createNativeQuery("select date(transaction_date), "
												+ "sum(amount) from balance b, accounts a, acctypes atp "
												+ "where b.account_id = a.id "
												+ "and a.acctype = atp.id "
												+ "and atp.user_id = '" + sessionProducer.getUser().getId() + "' "
												+ "and transaction_date >= '" + dFrom.getYear() + "-" + dFrom.getMonthOfYear() + "-" + dFrom.getDayOfMonth() + " " + dFrom.getHourOfDay() + ":" + dFrom.getMinuteOfHour() + ":" + dFrom.getSecondOfMinute() + "' "
												+ "and transaction_date <= '" + dTo.getYear() + "-" + dTo.getMonthOfYear() + "-" + dTo.getDayOfMonth() + " " + dTo.getHourOfDay() + ":" + dTo.getMinuteOfHour() + ":" + dTo.getSecondOfMinute() + "' "
												+ "and a.id in (" + sAccounts + ")"
												+ "and b.amount < 0 "
												+ "and b.report_planning = 'Y' "
												+ "group by date(transaction_date) "
												+ "order by date(transaction_date)");
		
		Query query2 = entityManager.createNativeQuery("select date(transaction_date), "
												+ "sum(amount) from balance b, accounts a, acctypes atp "
												+ "where b.account_id = a.id "
												+ "and a.acctype = atp.id "
												+ "and atp.user_id = '" + sessionProducer.getUser().getId() + "' "
												+ "and transaction_date >= '" + dFrom.getYear() + "-" + dFrom.getMonthOfYear() + "-" + dFrom.getDayOfMonth() + " " + dFrom.getHourOfDay() + ":" + dFrom.getMinuteOfHour() + ":" + dFrom.getSecondOfMinute() + "' "
												+ "and transaction_date <= '" + dTo.getYear() + "-" + dTo.getMonthOfYear() + "-" + dTo.getDayOfMonth() + " " + dTo.getHourOfDay() + ":" + dTo.getMinuteOfHour() + ":" + dTo.getSecondOfMinute() + "' "
												+ "and a.id in (" + sAccounts + ")"
												+ "and b.amount > 0 "
												+ "and b.report_planning = 'Y' "
												+ "group by date(transaction_date) "
												+ "order by date(transaction_date)");
		
		
		List<Object[]> rst1 = query1.getResultList();
		
		List<Object[]> rst2 = query2.getResultList();
				
		
		if(planningSetup!=null){
			listPlanValues = new ArrayList<>();
			DateTime startDate = new DateTime(planningSetup.getFromDate());
			int qtyDays = dateTimeService.daysBetweenDates(planningSetup.getFromDate(), planningSetup.getToDate());
			qtyDays ++;
			BigDecimal amtxDay = new BigDecimal(planningSetup.getAmount().doubleValue() /  qtyDays);
			DateTime dToday = appSession.getClientDateTime();
			for(int i=0; i<qtyDays; i++){
				DateTime planningDate = startDate.plusDays(i);
				BigDecimal amntSpent = findAmountSpentForDate(rst1, planningDate.toDate());
				BigDecimal amntDeposited = findAmountDepositedForDate(rst2, planningDate.toDate());
				listPlanValues.add(new PlanningValue(planningDate.toDate(), amtxDay, amntSpent, amntDeposited, planningDate.toLocalDate().toDate().compareTo(dToday.toLocalDate().toDate())));
			}
							
			for(int i=0; i<listPlanValues.size(); i++){
				listPlanValues.get(i).setBalance(listPlanValues.get(i).getAvailableAmount().add(listPlanValues.get(i).getSpentAmount()).add(listPlanValues.get(i).getDeposit()));				
				
				//if(listPlanValues.get(i).getTransactionInTime()<=0){
					int remDays = qtyDays - (i+1);
					BigDecimal remBalance;
					if(listPlanValues.get(i).getBalance().doubleValue()<0){
						System.out.println("less than 0");
					}
					if(remDays > 0){
						remBalance = new BigDecimal(listPlanValues.get(i).getBalance().doubleValue()/remDays);
					}else{
						remBalance = BigDecimal.ZERO;
					}
					for(int j=i+1; j<listPlanValues.size(); j++){						
						listPlanValues.get(j).setAvailableAmount(listPlanValues.get(j).getAvailableAmount().abs().add(remBalance));
					}
				//}
			}
		}
		
		return listPlanValues;
	}		
	
	/**
	 * Find amount spent for a date
	 * @param rst
	 * @param date
	 * @return
	 */
	private BigDecimal findAmountSpentForDate(List<Object[]> rst, Date date){
		for(Object[] obj: rst){
			if(dateTimeService.compareToDate(new DateTime(String.valueOf(obj[0])), new DateTime(date))==0){
				return new BigDecimal(String.valueOf(obj[1]));
			}
		}
		
		return BigDecimal.ZERO;				
	}
	
	/**
	 * Find amount deposited for a date
	 * @param rst
	 * @param date
	 * @return
	 */
	private BigDecimal findAmountDepositedForDate(List<Object[]> rst, Date date){
		for(Object[] obj: rst){
			if(dateTimeService.compareToDate(new DateTime(String.valueOf(obj[0])), new DateTime(date))==0){
				return new BigDecimal(String.valueOf(obj[1]));
			}
		}
		
		return BigDecimal.ZERO;				
	}
}
