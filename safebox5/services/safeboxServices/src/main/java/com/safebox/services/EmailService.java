package com.safebox.services;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.jcomm.context.util.svc.ContextUtilService;
import com.jcomm.enc.util.svc.EncryptUtilService;
import com.jcomm.io.util.svc.IOUtilService;
import com.safebox.model.common.AppProperties;
import com.safebox.model.common.AppSettings;
import com.safebox.services.model.EmailTemplate;
import com.safebox.services.model.EmailTemplateAttributes;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;

/**
 * Service class to send emails
 * @author Ray
 *
 */
public class EmailService {

	private final EncryptUtilService encryptUtilService = EncryptUtilService.getInstance();
	private final ContextUtilService contextUtilService = ContextUtilService.getInstance();
	private final IOUtilService ioUtilService = IOUtilService.getInstance();
	
	private String sendGridKey = null;
	
	/**
	 * Send and email
	 * @param emailTo
	 * @param attributes
	 * @param template
	 * @throws Exception 
	 */
	public void sendEmail(final String emailTo, final Map<String, String> attributes, final EmailTemplate emailTemplate) throws Exception {				
		emailTemplate.addEmailTo(emailTo);
		final List<EmailTemplateAttributes> listAttrs = new ArrayList<>();
		for(Map.Entry<String, String> entry: attributes.entrySet()) {
			EmailTemplateAttributes attr = EmailTemplateAttributes.fromName(entry.getKey());
			attr.value(entry.getValue());
			listAttrs.add(attr);
		}
		emailTemplate.addAttributes(listAttrs.toArray(new EmailTemplateAttributes[listAttrs.size()]));
		final String templateFileContent = loadTemplateContent(emailTemplate.getTemplateName());
		final String  populatedTemplate = emailTemplate.populateTemplate(templateFileContent);
		processEmail(emailTemplate, populatedTemplate);
	}
	
	/**
	 * Prepare email to be sent out
	 * @throws Exception 
	 */
	private void processEmail(final EmailTemplate emailTemplate, final String emailContent) throws Exception {
		final String HTML_FORMAT = "text/html";
		final String TEXT_FORMAT = "text/plain";	
		
		Email from = new Email(emailTemplate.getEmailFrom());
	    String subject = emailTemplate.getSubject();
	    Email to = new Email(emailTemplate.getEmailTo());
	    Content content = new Content((emailTemplate.isPlainTextFormat() ? TEXT_FORMAT : HTML_FORMAT), emailContent);
	    Mail mail = new Mail(from, subject, to, content);
	    
	    SendGrid sg = new SendGrid(getSendGridKey());
	    Request request = new Request();
	    request.setMethod(Method.POST);
	    request.setEndpoint("mail/send");
	    request.setBody(mail.build());
	    Response response = sg.api(request);
	    if(response.getStatusCode() != 202) {
	    	System.err.println("Error sending email: " + response.getBody());
	    	throw new Exception("Error sending email: " + response.getBody());
	    }
	}
	
	/**
	 * Get Send Grid key from properties files
	 * @return
	 */
	private String getSendGridKey() {		
		if(sendGridKey == null) {
			sendGridKey = encryptUtilService.decrypt(contextUtilService.readAppProperty(AppSettings.APP_PROPERTIES_PATH, AppProperties.SENDGRID_KEY.value()));
		}
		return sendGridKey;
	}
	
	/**
	 * Load template content
	 * @param templateName
	 * @return
	 * @throws Exception 
	 */
	private String loadTemplateContent(final String templateName) throws Exception {
		ClassLoader classLoader = this.getClass().getClassLoader();
		String templatePath = 
				ioUtilService.sanitizeDirectoryPath(new File(classLoader.getResource("emailtemplates/" + templateName).getFile()).getAbsolutePath());
		return ioUtilService.readTextFileContent(templatePath, true);
	}
}
