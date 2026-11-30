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
public class SMSServiceForOTP extends Thread 
{
    private static final Logger LOG = Logger.getLogger(SMSServiceForOTP.class);

    @Autowired
    private Properties appConfig;

    private String mobileNo;
    @SuppressWarnings("unused")
    private String message;
    private String encodedSMS;
    private String sid;
    private String mtype;

    public void setValues(String mobileNo, String message, String... sid)
    {
        try
        {
            this.mobileNo = mobileNo;
            this.message = message;
            this.encodedSMS = URLEncoder.encode(message, "UTF-8");
            if(sid.length > 0)
            {
                if(sid[0] != null && !sid[0].equals(""))
                {
                	this.sid = sid[0];
                }
                else
                {
                	this.sid = appConfig.getProperty("SID_VALUE_FOR_PVP");
                }
            }
            else
            {
            	this.sid = appConfig.getProperty("SID_VALUE_FOR_PVP");
            }
            if(sid.length > 1)
            {
                if(sid[1] != null && !sid[1].equals(""))
                {
                	this.mtype = sid[1];
                }
                else
                {
                	this.mtype = appConfig.getProperty("MESSAGE_TYPE_VALUE_DEFAULT");
                }
            }
            else
            {
            	this.mtype = appConfig.getProperty("MESSAGE_TYPE_VALUE_DEFAULT");
            }
        }
        catch (Exception e)
        {
            LOG.info(e.getMessage(), e);
        }
    }

    public void run()
    {
        String response = URLConnect.send(appConfig.getProperty("SMS_URL_FOR_OTP") + appConfig.getProperty("SMS_MOBILE_NO_PARAM") + mobileNo + appConfig.getProperty("SMS_MESSAGE_PARAM") + encodedSMS + appConfig.getProperty("SMS_SID_PARAM") + sid + appConfig.getProperty("SMS_MTYPE_PARAM") + mtype);
        LOG.info("SMS Response For Mobile No. " + mobileNo + " is: " + response);
    }
}
