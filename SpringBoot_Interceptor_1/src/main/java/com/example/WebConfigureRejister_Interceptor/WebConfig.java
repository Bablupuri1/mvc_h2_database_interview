package com.example.WebConfigureRejister_Interceptor;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.Interceptor.BrowserChecker;
import com.example.Interceptor.Timechecker;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
	    registry.addInterceptor(new BrowserChecker()).addPathPatterns("/**"); // <- pehle ye
	    registry.addInterceptor(new Timechecker()).addPathPatterns("/");      // <- baad me
	}

}
