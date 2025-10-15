package bablu;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class Mycontroller {




	@RequestMapping("/hellopage")
	public ModelAndView opeanHelloPage()
	{
		System.out.println("Mycontroller.opeanHelloPage()");
		ModelAndView mav= new ModelAndView();
		mav.setViewName("hello");

		return mav;
	}

@RequestMapping("/about")
	public String opeanabout()
	{
		System.out.println("Mycontroller.opeanabout()");
		return "about";
	}
}
