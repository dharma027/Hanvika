package com.hanvika.web.controllers;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.hanvika.hibernate.models.UserInfo;
import com.hanvika.web.services.UserInfoService;

@RestController
@RequestMapping("/login")
public class LoginRestController
{
	private static final Log LOG = LogFactory.getLog(LoginRestController.class);
	
	 @Autowired private UserInfoService userInfoService;
	@RequestMapping(value = "/loginUser", method = RequestMethod.POST)
    public String validateLoginId(@RequestBody String jsonData)
    {
		try
		{
			LOG.info("IN LOGIN REST CONTROLLER--->"+jsonData);
			JSONObject requestData = new JSONObject(jsonData);
			String userName = requestData.getString("uname");
			String password = requestData.getString("psw");
			UserInfo userInfo = userInfoService.getUserByLoginIdAndPwd(userName, password);
			if (userInfo == null)
                return "User Not Exist";
            else
            	return "Success";
		}
		catch(Exception e)
		{
			LOG.info(""+e.getStackTrace(),e);
			return "";
		}
    }
}
