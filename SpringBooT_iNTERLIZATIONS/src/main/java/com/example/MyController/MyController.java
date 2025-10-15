
package com.example.MyController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class MyController {

	
	
	
	@RequestMapping("/")
	public String homes()
	{
		System.out.println("MyController.homes()");
		return "home";
	}
	
	
	
	
//    @GetMapping("/")
//    public String home() {
//        return "home";
//    }
//
//    
//    @GetMapping("/display")
//    public String display() {
//        return "display";
//    }
}
