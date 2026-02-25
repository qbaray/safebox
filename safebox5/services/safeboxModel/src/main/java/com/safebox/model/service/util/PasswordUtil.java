package com.safebox.model.service.util;

import org.apache.commons.lang3.StringUtils;

/**
 * Compare
 * @author Ray
 *
 */
public class PasswordUtil {

	/**
	 * Validate registration password
	 * @param pass1
	 * @param pass2
	 * @return
	 */
	public static String validatePasswords(String pass1, String pass2){
        String okval=null;
        
        if( StringUtils.isBlank(pass1) || StringUtils.isBlank(pass2)){
            okval = "Password is required";
        }else{
            if(!pass1.equals(pass2)){
                okval = "Passwords must match";
            }
        }        
        return okval;
    }
}
