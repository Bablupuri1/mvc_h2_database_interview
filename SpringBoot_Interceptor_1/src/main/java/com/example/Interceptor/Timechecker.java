package com.example.Interceptor;

import java.time.LocalDateTime;

import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@Component  used jab ap chah rhe ho ki  mai is bean ki tarah use karo manual object na banaan pare 
public class Timechecker implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        System.out.println("Timechecker.preHandle()");
        int hour = LocalDateTime.now().getHour(); // current hour
        System.out.println("Time: " + hour);

//        // Show home only between 15:00 and 16:00 (3 PM to 4 PM)
      if (hour >= 15 && hour < 16) {
          return true;
      } else {
          RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/website_notVailable.jsp");
           rd.forward(request, response);
           return false;
       }
       
        
//        if (hour >= 15 && hour < 16) {
//            return true;
//        } else {
//            response.sendRedirect(request.getServletPath()+"/notAvailable"); // Redirects to Controller
//            return false;
//        }

    }
}
