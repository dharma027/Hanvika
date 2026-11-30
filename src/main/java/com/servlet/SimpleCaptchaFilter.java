package com.servlet;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import nl.captcha.Captcha;
import nl.captcha.backgrounds.GradiatedBackgroundProducer;
import nl.captcha.servlet.CaptchaServletUtil;

/**
 * Servlet Filter implementation class RequestLoggingFilter
 */
@WebFilter("/SimpleCaptchaFilter")
public class SimpleCaptchaFilter implements Filter
{

    private ServletContext context;
    protected int _width = 250;
    protected int _height = 40;

    public void init(FilterConfig fConfig) throws ServletException
    {
        this.context = fConfig.getServletContext();
        this.context.log("SimpleCaptchaFilter initialized");
    }

    @SuppressWarnings("static-access")
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException
    {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        Captcha captcha = new Captcha.Builder(_width, _height).addText().addBackground(new GradiatedBackgroundProducer()).gimp().addNoise().addBorder().build();

        req.getSession(true).setAttribute(captcha.NAME, captcha);
        CaptchaServletUtil.writeImage(resp, captcha.getImage());
    }

    public void destroy()
    {
        // we can close resources here
    }

}
