package com.example.MyController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Monitor {

	public Monitor() {
		// TODO Auto-generated constructor stub
		System.out.println("Monitor.Monitor()");
	}

	@RequestMapping("/")
	public String Home() {
		System.out.println("Monitor.Home()");
		return "home";
	}

//	@RequestMapping("/notAvailable")
//	public String notAvailable() {
//		System.out.println("Monitor.notAvailable()");
//		return "website_notVailable";
//
//	}

}
