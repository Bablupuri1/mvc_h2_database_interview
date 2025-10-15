package com.example.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class BrowserChecker implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        String userAgent = request.getHeader("User-Agent");
        System.out.println("User-Agent: " + userAgent);

        // Allow only if Chrome is detected (and not Edge or Opera)
        if (userAgent != null && userAgent.contains("Chrome") && 
            !userAgent.contains("Edg") && !userAgent.contains("OPR")) {
            return true; // Continue to controller
        } else {
            // You can redirect to an error page or a view
        	
        	request.getRequestDispatcher("/WEB-INF/views/browsernotallow.jsp").forward(request, response);
        	
           
            return false;
        }
    }
}
