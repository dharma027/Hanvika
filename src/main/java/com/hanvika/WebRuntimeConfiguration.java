package com.hanvika;

import java.util.Arrays;
import java.util.Collections;
import java.nio.file.Files;
import java.nio.file.Path;

import javax.servlet.DispatcherType;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.filter.CorsFilter;
import org.springframework.orm.hibernate5.support.OpenSessionInViewFilter;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.ckfinder.connector.ConnectorServlet;
import com.hanvika.web.filters.GZIPFilter;
import com.hanvika.web.interceptors.LoginInterceptor;

/** Recreates the servlet filters and CKFinder mapping from the legacy web.xml. */
@Configuration
public class WebRuntimeConfiguration implements WebMvcConfigurer {

    private final LoginInterceptor loginInterceptor;

    public WebRuntimeConfiguration(LoginInterceptor loginInterceptor) {
        this.loginInterceptor = loginInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/login", "/login/**", "/validateUserLogin/**", "/admin/**",
                        "/images/**", "/css/**", "/js/**", "/mobile/**", "/rest/**", "/master/**",
                        "/theme/**", "/includes/**", "/ProductInfoGlobal/**", "/01/**",
                        "/resources/**", "/csvFiles/**", "/sspl/**", "/hnvk/**", "/sacpl/**",
                        "/reports/**", "/ProductLeafLetPdfs/**", "/ProductImages/**",
                        "/ProductImage/**", "/hanvika-files/**", "/WEB-INF/jsps/login.jsp");
    }

    /**
     * The legacy JSPs live in src/main/web (the Maven WAR web root), rather than
     * src/main/webapp. When Spring Boot is launched directly from STS, that
     * folder is not part of target/classes, so InternalResourceViewResolver
     * forwards to a JSP that the embedded Tomcat cannot find. Use the project
     * web root for IDE/local launches when it is present; packaged/deployed WARs
     * continue using their normal web application root.
     */
    @Bean
    WebServerFactoryCustomizer<TomcatServletWebServerFactory> localWebRootCustomizer() {
        return factory -> {
            Path webRoot = Path.of(System.getProperty("user.dir"), "src", "main", "web")
                    .toAbsolutePath().normalize();
            if (Files.isDirectory(webRoot.resolve("WEB-INF").resolve("jsps"))) {
                factory.addContextCustomizers(context -> context.setDocBase(webRoot.toString()));
            }
        };
    }

    @Bean
    FilterRegistrationBean<CharacterEncodingFilter> encodingFilter() {
        CharacterEncodingFilter filter = new CharacterEncodingFilter("UTF-8", true);
        FilterRegistrationBean<CharacterEncodingFilter> registration = new FilterRegistrationBean<>(filter);
        registration.setName("encodingFilter");
        registration.addUrlPatterns("/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return registration;
    }

    @Bean
    FilterRegistrationBean<javax.servlet.Filter> protectedPageCacheControlFilter() {
        javax.servlet.Filter filter = (request, response, chain) -> {
            javax.servlet.http.HttpServletResponse httpResponse = (javax.servlet.http.HttpServletResponse) response;
            httpResponse.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
            httpResponse.setHeader("Pragma", "no-cache");
            httpResponse.setDateHeader("Expires", 0);
            chain.doFilter(request, response);
        };
        FilterRegistrationBean<javax.servlet.Filter> registration = new FilterRegistrationBean<>(filter);
        registration.setName("protectedPageCacheControlFilter");
        registration.addUrlPatterns("/Pages/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 1);
        return registration;
    }

    @Bean
    FilterRegistrationBean<CorsFilter> corsFilter() {
        CorsConfiguration cors = new CorsConfiguration();
        cors.setAllowedOriginPatterns(Collections.singletonList("*"));
        cors.setAllowedMethods(Arrays.asList("GET", "POST", "HEAD", "PUT", "DELETE"));
        cors.setAllowedHeaders(Arrays.asList("Accept", "Origin", "X-Requested-With", "Content-Type", "Last-Modified"));
        cors.setExposedHeaders(Collections.singletonList("Set-Cookie"));
        cors.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cors);
        FilterRegistrationBean<CorsFilter> registration = new FilterRegistrationBean<>(new CorsFilter(source));
        registration.setName("CORS");
        registration.addUrlPatterns("/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 1);
        return registration;
    }

    @Bean
    FilterRegistrationBean<OpenSessionInViewFilter> hibernateSessionFilter() {
        OpenSessionInViewFilter filter = new OpenSessionInViewFilter();
        FilterRegistrationBean<OpenSessionInViewFilter> registration = new FilterRegistrationBean<>(filter);
        registration.setName("hibernateFilter");
        registration.addUrlPatterns("/*");
        registration.setDispatcherTypes(DispatcherType.REQUEST, DispatcherType.FORWARD, DispatcherType.INCLUDE);
        registration.addInitParameter("sessionFactoryBeanName", "sessionFactory");
        registration.addInitParameter("singleSession", "true");
        registration.addInitParameter("flushMode", "MANUAL");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 2);
        return registration;
    }

    @Bean
    FilterRegistrationBean<com.hanvika.web.filters.CentralApiLoggingFilter> centralApiLoggingFilter(
            com.hanvika.web.services.RequestResponseLogService requestResponseLogService) {
        com.hanvika.web.filters.CentralApiLoggingFilter filter =
                new com.hanvika.web.filters.CentralApiLoggingFilter(requestResponseLogService);
        FilterRegistrationBean<com.hanvika.web.filters.CentralApiLoggingFilter> registration =
                new FilterRegistrationBean<>(filter);
        registration.setName("centralApiLoggingFilter");
        registration.addUrlPatterns("/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 3);
        return registration;
    }

    @Bean
    FilterRegistrationBean<GZIPFilter> gzipFilter() {
        FilterRegistrationBean<GZIPFilter> registration = new FilterRegistrationBean<>(new GZIPFilter());
        registration.setName("gZip");
        registration.addUrlPatterns("*.htm", "*.css", "*.js", "*.jsp", "*.png", "*.jpg", "*.gif");
        registration.setOrder(Ordered.LOWEST_PRECEDENCE);
        return registration;
    }

    @Bean
    ServletRegistrationBean<ConnectorServlet> ckFinderServlet() {
        ServletRegistrationBean<ConnectorServlet> registration =
                new ServletRegistrationBean<>(new ConnectorServlet(),
                        "/ProductInfoGlobal/ckfinder/core/connector/java/connector.java");
        registration.setName("ConnectorServlet");
        registration.setLoadOnStartup(1);
        registration.addInitParameter("XMLConfig", "/WEB-INF/config.xml");
        registration.addInitParameter("debug", "false");
        return registration;
    }
}
