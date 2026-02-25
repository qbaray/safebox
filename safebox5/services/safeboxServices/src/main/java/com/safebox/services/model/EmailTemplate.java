package com.safebox.services.model;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * Email templates
 * @author Ray
 *
 */
public enum EmailTemplate {

	RECOVER_CREDENTIALS("SafeBox - Recover Credentials", "recover-credentials.html", false) {
		{
			addEmailFrom("qbaray@gmail.com");				
		}
		
		@Override
		public String populateTemplate(final String templateContent) {			
			final String preTemplateCont = super.populateTemplate(templateContent);
			return preTemplateCont;
		}
	};
	
	private static final Map<String, EmailTemplate> NAME_MAPPING = new HashMap<>();
	
	static {
		for(EmailTemplate entry: EmailTemplate.values()) {
			NAME_MAPPING.put(entry.name(), entry);
		}
	}
	
	public String populateTemplate(final String templateContent) {
		final StringBuffer sbTemplateContent = new StringBuffer(templateContent);
		for(Map.Entry<String, String> attr: attributes.entrySet()) {
			Pattern patternAttr = Pattern.compile("(?)\\{\\{" + attr.getKey() + "}}(?)");
			Matcher matcherAttr = patternAttr.matcher(sbTemplateContent);
			int startFind = 0;
			while(matcherAttr.find(startFind)) {	
				sbTemplateContent.replace(
						matcherAttr.start(), matcherAttr.end(), attr.getValue());
				startFind = matcherAttr.start() + attr.getValue().length();
			}
		}
		return sbTemplateContent.toString();
	}
	
	private final String subject;
	
	private final String templateName;
	
	private String emailFrom;
	
	private String emailTo;
	
	private Map<String, String> attributes;
	
	private Map<String, Object> customAttributes;
	
	private final boolean plainTextFormat;
	
	EmailTemplate(final String subject, final String templateName, final boolean plainTextFormat) {
		this.subject = subject;
		this.templateName = templateName;
		this.plainTextFormat = plainTextFormat;
	}
	
	/**
	 * Get enumeration instance by its name
	 * @param enumName
	 * @return
	 */
	public static EmailTemplate fromName(final String enumName) {
		return NAME_MAPPING.get(enumName);
	}
	
	public EmailTemplate addEmailFrom(final String emailFrom) {
		this.emailFrom = emailFrom;
		return this;
	}
	
	public EmailTemplate addEmailTo(final String emailTo) {
		this.emailTo = emailTo;
		return this;
	}
	
	public EmailTemplate addAttributes(final EmailTemplateAttributes ... emailAttrs) {
		attributes = new HashMap<>();
		if(emailAttrs != null && emailAttrs.length > 0) {
			for(EmailTemplateAttributes attr: emailAttrs) {
				attributes.put(attr.name(), attr.getValue().toString());
			}
		}
		return this;
	}
	
	public EmailTemplate addCustomAttributes(final EmailTemplateAttributes ... emailAttrs) {
		customAttributes = new HashMap<>();
		if(emailAttrs != null && emailAttrs.length > 0) {
			for(EmailTemplateAttributes attr: emailAttrs) {
				customAttributes.put(attr.name(), attr.getValue());
			}
		}
		return this;
	}

	public String getSubject() {
		return subject;
	}

	public String getTemplateName() {
		return templateName;
	}

	public String getEmailFrom() {
		return emailFrom;
	}

	public String getEmailTo() {
		return emailTo;
	}

	public Map<String, String> getAttributes() {
		return attributes;
	}

	public boolean isPlainTextFormat() {
		return plainTextFormat;
	}

	public Map<String, Object> getCustomAttributes() {
		return customAttributes;
	}	
}
