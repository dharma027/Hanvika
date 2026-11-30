package com.hanvika.web.controllers;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LoginController
{
	private static final Log LOG = LogFactory.getLog(LoginController.class);
	
    @RequestMapping("/login")
    public ModelAndView getView(@RequestParam(value = "code", required = false) String code, HttpServletRequest request)
    {
    	LOG.info(" LoginController "+code);

        if ("0".equals(code))
        {
            request.setAttribute("message", " You successfully logged out");
        }
        else if ("1".equals(code))
        {
            request.setAttribute("message", " Invalid User Name or password");
        }
        else if ("2".equals(code))
        {
            request.setAttribute("message", " The User is blocked");
        }
        else if ("3".equals(code))
        {
            request.setAttribute("message", " Session Unavailable");
        }
        else if ("4".equals(code))
        {
            request.setAttribute("message", " Invalid OTP");
        }
        return new ModelAndView("login");
    
    }
}
