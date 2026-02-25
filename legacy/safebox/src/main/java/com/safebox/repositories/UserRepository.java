package com.safebox.repositories;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import com.common.formatteddata.Passwordx;
import com.common.service.UtilService;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.exception.AppException;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.enums.InOut;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;
import com.safeboxJpa.safeboxJpa.model.jpa.CategoryAccountType;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;
import com.safeboxJpa.safeboxJpa.model.jpa.User;

/**
 * 
 * @author Ray
 *
 */
@Stateless
public class UserRepository extends AbstractService<User, String>{
		
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Inject	
	protected SessionProducer sessionProducer;
	
	@Inject
	private UtilService utilService;	
	
	@Inject
	private MainPageForm mainPageForm;

	@Inject
	private TransactionDescriptionRepository transactionDescriptionRepository;
	
	@Inject
	private AccountTypeRepository accountTypeRepository;
	
	@Inject
	private TransactionCategoryRepository transactionCategoryRepository;
	
	@Inject
	private AccountRepository accountRepository;
	
	@Inject
	private CategoryAccountTypeRepository categoryAccountTypeRepository;
	
	/**
	 * Validate user name and password
	 * @param username
	 * @param password
	 * @throws Exception
	 */
	public void validateUser(String username, String password) throws Exception{
		String encPassword =  new Passwordx(password).getPasswordEncrypted();						
		
		try{			
			sessionProducer.setUser(findByUsernamePassword(username, encPassword));
			if(sessionProducer.getUser()!=null){
				sessionProducer.getUser().setLoggedIn(true);
			}else{
				throw new AppException("Invalid username or password");
			}
		}catch(Exception e){
			throw e;
		}
	}
	
	/**
	 * Get all users with passed in pattern
	 * @param pattern
	 * @throws Exception
	 */
	public void validateUserPattern(String pattern) throws Exception{
		try{		
			List<User> patterUsers = findUsersByPattern(pattern);
				
			if(patterUsers!=null && !patterUsers.isEmpty()){
				User user = checkDeviceRegistered(patterUsers);
				if(user!=null){
					sessionProducer.setUser(user);
					sessionProducer.getUser().setLoggedIn(true);
				}else{
					throw new Exception("Device not allowed");
				}				
			}else{
				throw new Exception("Invalid Entry. Please try again!");
			}
		}catch(Exception e){
			throw e;
		}
	}
	
	/**
	 * Check for registered device based on login pattern
	 * @param patterUsers
	 * @return
	 */
	public User checkDeviceRegistered(List<User> patterUsers){
		User regUser = null;
		
		List<String> listCookies = getAllLogInCookies();
		
		for(String cookie: listCookies){
			for(User u: patterUsers){
				if(cookie.equals(mainPageForm.getCookiePrefix() + "-" + u.getUserName())){
					String cookieValue = utilService.getCookieValue(cookie);
					if(cookieValue.equals(u.getPatternLogin())){
						regUser = u;
						break;
					}
					
					if(regUser!=null){
						break;
					}
				}
			}
		}
		
		return regUser;
	}
		
	/**
	 * Insert new user
	 * @param adduser
	 * @param password2
	 * @throws Exception
	 */
	public void addUser(User adduser, String password2) throws Exception{		
		if(!adduser.getPassword().equals(password2)){
			throw new AppException("Passwords must match");
		}else{		
			adduser.setPassword(new Passwordx(adduser.getPassword()).getPasswordEncrypted());
			
			try{
				save(adduser);
				postUserRegister(adduser);
			}catch(Exception e){
				String errMesg = e.getMessage()!=null?e.getMessage():e.toString();
				if(errMesg.toLowerCase().contains("unique_user")){
					errMesg = "User name already exists";
				}
				throw new AppException(errMesg);
			}
		}
	}	
	
	private void postUserRegister(final User user) throws Exception {		
		final TransactionDescription transactionDescription = TransactionDescription.getAdjustCreditBalanceDescription(user);
		transactionDescriptionRepository.persistDescCategoryOnUserRegistration(transactionDescription);
		
		final AccountType accountTypeChecking = new AccountType();
		accountTypeChecking.setType("Checking");
		accountTypeChecking.setUser(user);
		accountTypeChecking.setDeleted(false);
		accountTypeChecking.setHasLimit(false);
		accountTypeRepository.save(accountTypeChecking);
		
		final Account accountCheking = new Account();
		accountCheking.setName("Checking");
		accountCheking.setAccountType(accountTypeChecking);
		accountRepository.save(accountCheking);
		
		final AccountType accountTypeSaving = new AccountType();
		accountTypeSaving.setType("Saving");
		accountTypeSaving.setUser(user);
		accountTypeSaving.setDeleted(false);
		accountTypeSaving.setHasLimit(false);
		accountTypeRepository.save(accountTypeSaving);
		
		final AccountType accountTypeCredit = new AccountType();
		accountTypeCredit.setType("Credit");
		accountTypeCredit.setUser(user);
		accountTypeCredit.setDeleted(false);
		accountTypeCredit.setHasLimit(true);	
		accountTypeRepository.save(accountTypeCredit);
		
		final TransactionCategory transactionCategorySendMoney = new TransactionCategory();
		transactionCategorySendMoney.setCategory("Send Money");
		transactionCategorySendMoney.setUser(user);
		transactionCategorySendMoney.setInOut(InOut.BOTH);
		transactionCategoryRepository.save(transactionCategorySendMoney);
		
		final TransactionDescription transactionDescriptionBankToBank = new TransactionDescription();
		transactionDescriptionBankToBank.setDescription("Bank to Bank");
		transactionDescriptionBankToBank.setCategory(transactionCategorySendMoney);
		transactionDescriptionBankToBank.setInOut(InOut.BOTH);
		transactionDescriptionRepository.save(transactionDescriptionBankToBank);
		
		final CategoryAccountType categoryAccountType = new CategoryAccountType();
		categoryAccountType.setAccountType(accountTypeChecking);
		categoryAccountType.setCategory(transactionCategorySendMoney);
		categoryAccountTypeRepository.save(categoryAccountType);
	}
	
	/**
	 * Get user by user name and password
	 * @param username
	 * @param password
	 * @return
	 * @throws Exception
	 */
	public User findByUsernamePassword(String username, String password) throws Exception{
		TypedQuery<User> query = entityManager.createNamedQuery(User.QUERY_FIND_BY_USERNAME_PASSWORD, User.class);
		query.setParameter(User.PARAM_USERNAME, username);
		query.setParameter(User.PARAM_PASSWORD, password);
		
		return getSingleResult(query);		
	}
	
	/**
	 * Get users by pattern entered
	 * @param pattern
	 * @return
	 * @throws Exception
	 */
	public List<User> findUsersByPattern(String pattern) throws Exception{
		TypedQuery<User> query = entityManager.createNamedQuery(User.QUERY_FIND_BY_PATTERN, User.class);
		query.setParameter(User.PARAM_PATTERN, pattern);
		
		return getResultList(query);	
	}
	
	public void update(User user) throws Exception{
		super.update(user);
	}	
	
	/**
	 * Find all cookies related to pattern login
	 * @return
	 */
	public List<String> getAllLogInCookies(){
		List<String> listAllCookies = utilService.getAllCookiesNames();
		List<String> listCookies = new ArrayList<>();
		for(String cookie: listAllCookies){
			if(cookie.startsWith(mainPageForm.getCookiePrefix())){
				listCookies.add(cookie);
			}
		}
		
		return listCookies;
	}
	
	/**
	 * Check if the user's pattern has already been registered
	 * @param userPattern
	 * @throws Exception 
	 */
	public void checkIfPatterALreadyRegistered(String userPattern) throws Exception{
		List<String> cookies = getAllLogInCookies();
		
		for(String cookie: cookies){
			String cookieValue = utilService.getCookieValue(cookie);
			if(cookieValue.equals(userPattern)){
				throw new Exception("Login Pattern has already been registered on this device");
			}
		}
	}
	
	/**
	 * Register a device for pattern login
	 * @throws Exception 
	 */
	public void registerDevice() throws Exception{
		String cookieName = mainPageForm.getCookiePrefix() + "-" + sessionProducer.getUser().getUserName();		
		checkIfPatterALreadyRegistered(sessionProducer.getUser().getPatternLogin());
		utilService.saveCookie(cookieName, sessionProducer.getUser().getPatternLogin());		
	}
}
