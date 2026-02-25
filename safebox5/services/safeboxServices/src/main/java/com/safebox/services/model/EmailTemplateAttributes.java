package com.safebox.services.model;

import java.util.HashMap;
import java.util.Map;


/**
 * Possible attributes in an email
 * @author Ray
 *
 */
public enum EmailTemplateAttributes {
	FIRST_NAME, USERNAME, PASSWORD;
	
	private static final Map<String, EmailTemplateAttributes> NAME_MAPPING =  new HashMap<>();
	
	static {
		for(EmailTemplateAttributes entry: EmailTemplateAttributes.values()) {
			NAME_MAPPING.put(entry.name(), entry);
		}
	}
	
	private Object value;
	
	public static EmailTemplateAttributes fromName(final String enumName) {
		return NAME_MAPPING.get(enumName);
	}
	
	public Object getValue() {
		return value;
	}

	public EmailTemplateAttributes value(final Object value) {
		this.value = value;
		return this;
	}
}
