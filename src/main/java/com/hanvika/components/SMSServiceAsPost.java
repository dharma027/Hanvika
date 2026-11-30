package com.hanvika.components;

import java.net.URLEncoder;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.hanvika.utils.URLConnect;

@Service
@Scope("prototype")
public class SMSServiceAsPost extends Thread
{
    private static final Logger LOG = Logger.getLogger(SMSServiceAsPost.class);

    @Autowired
    private Properties appConfig;

    private String mobileNo;
    @SuppressWarnings("unused")
    private String message;
    private String encodedSMS;
    private String encodedUser;
    private String passwd;
    private String sid;

    public void setValues(String mobileNo, String message, String sid)
    {
        try
        {
        	this.encodedUser = URLEncoder.encode(appConfig.getProperty("SMS_USER_PARAM_VALUE"), "UTF-8");
        	this.passwd = appConfig.getProperty("SMS_PASSWORD_PARAM_VALUE");
            this.mobileNo = mobileNo;
            this.message = message;
            this.encodedSMS = URLEncoder.encode(message, "UTF-8");
            this.sid = sid;
            
        }
        catch (Exception e)
        {
            LOG.info(e.getMessage(), e);
        }
    }

    public void run()
    {
    	String postData = "";
    	postData += appConfig.getProperty("SMS_USER_PARAM") + encodedUser + appConfig.getProperty("SMS_PASSWORD_PARAM") + passwd + appConfig.getProperty("SMS_MOBILE_NO_PARAM") + mobileNo + appConfig.getProperty("SMS_MESSAGE_PARAM") + encodedSMS + appConfig.getProperty("SMS_SID_PARAM") + sid;
        String response = URLConnect.sendAsPost(appConfig.getProperty("SMS_POST_URL"), postData);
        LOG.info("SMS Response For Mobile No. " + mobileNo + " is: " + response);
    }
	

}
