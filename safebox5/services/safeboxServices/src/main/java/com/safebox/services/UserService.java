package com.safebox.services;

import java.util.HashMap;
import java.util.Map;
import com.jcomm.enc.util.svc.EncryptUtilService;
import com.safebox.model.schema.User;
import com.safebox.repositories.UserRepository;
import com.safebox.services.model.EmailTemplate;
import com.safebox.services.model.EmailTemplateAttributes;

/**
 * Service class for operations on repositories
 * @author Ray
 *
 */
public class UserService {

	final private UserRepository userRepository = new UserRepository();
	
	final private EmailService emailService = new EmailService();
	private final EncryptUtilService encryptUtilService = EncryptUtilService.getInstance();	
	
	public void validateToken(final String token) throws Exception {
		final boolean isValid =  userRepository.isValidToken(token);
		if(!isValid) {
			throw new Exception("Token Expired");
		}
	}
	
	public void registerUser(final User user) throws Exception {
		userRepository.save(user);
	}
	
	/**
	 * Validate User's credentials
	 * @param userName
	 * @param password
	 * @return
	 * @throws Exception 
	 */
	public User validateLogIn(final String userName, final String password) throws Exception {
		final User user = userRepository.validateLogin(userName, password);
		if(user == null) {
			throw new Exception("Invalid Username or Password");
		}
		return user;
	}
		
	/**
	 * Send email to recover user credentials
	 * @param emial
	 * @throws Exception 
	 */
	public void recoverCredentials(final String email) throws Exception {
		final User user = userRepository.findByEmail(email);
		if(user == null) {
			throw new Exception("User not found!");
		}
		final Map<String, String> attrs = new HashMap<>();
		attrs.put(EmailTemplateAttributes.FIRST_NAME.name(), user.getFirstName());
		attrs.put(EmailTemplateAttributes.USERNAME.name(), user.getUserName());
		attrs.put(EmailTemplateAttributes.PASSWORD.name(), encryptUtilService.decrypt(user.getPassword()));
		emailService.sendEmail(email, attrs, EmailTemplate.RECOVER_CREDENTIALS);
	}
}
