package com.example.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Student {



	@RequestMapping("/")
	public String home()
	{
		return "home";
	}

	@RequestMapping("/report")
	public String show1() {
	    System.out.println("SHOW1 called");
	    return "report";
	}

	@RequestMapping("/REPORT")
	public String show2() {
	    System.out.println("SHOW2 called");
	    return "resport2";
	}


}
