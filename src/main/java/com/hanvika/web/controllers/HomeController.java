package com.hanvika.web.controllers;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.hanvika.ThreadLocalData;
import com.hanvika.hibernate.models.UserInfo;


@Controller
@RequestMapping("/home")
public class HomeController
{
    private static final Log LOG = LogFactory.getLog(HomeController.class);
    
    @SuppressWarnings("unused")
	@RequestMapping
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception
    {
    	LOG.info(" In HomeController ");
        ModelAndView modelAndView = null;
        UserInfo user = ThreadLocalData.get();
        /*if (user.getRole() != null)
        {
        	long roleId = user.getRole().getId();
            if (request.getHeader("User-Agent").indexOf("Mobile") != -1 && Constants.Roles.TBL == roleId)
            {
                modelAndView = new ModelAndView("homeTBLMobile");
                return modelAndView;
            }
        }
        else
        {
        	 modelAndView = new ModelAndView("errorPage");
             return modelAndView;
        }*/
        
        
        
        modelAndView = new ModelAndView("home");
        LOG.info(" GGGG--------->"+modelAndView);
        return modelAndView;
    }
   
}
