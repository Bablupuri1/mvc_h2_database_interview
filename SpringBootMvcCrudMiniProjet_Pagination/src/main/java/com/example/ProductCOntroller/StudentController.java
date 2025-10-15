package com.example.ProductCOntroller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Correct import (was wrongly imported from logback)
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.Model.Student;
import com.example.ProductServices.StudentServices;
import com.example.StudentVO.StudentVO;

@Controller
public class StudentController {

	@Autowired
	private StudentServices studentserv;

	@RequestMapping("/")
	public String Home() {
		return "Home"; // Home.jsp
	}

	@GetMapping("/displayall")
	public String DisplayAllStudent(Model model) {
		System.out.println("StudentController.DisplayAllStudent()");

		try {
			List<Student> list = studentserv.getAllStudent();
			model.addAttribute("students", list);
			model.addAttribute("ResultMes", "Fetched Successfully...");
			return "Display"; // Display.jsp

		} catch (Exception e) {
			e.printStackTrace();
			model.addAttribute("ResultMes", "Error while fetching students.");
			return "redirect:displayall";
		}
	}

	@GetMapping("/Student_edit")
	public String EditFormOpenAndSubmit(@RequestParam("sid") Long id, Model model,
			RedirectAttributes redirectAttributes) {
		System.out.println("StudentController.EditFormOpenAndSubmit()");

		try {
			StudentVO vo = studentserv.getStudentByid(id);
			model.addAttribute("studentVO", vo);
			return "edit_form";

		} catch (IllegalArgumentException e) {
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("ResultMes1", e.getMessage()); // Pass dynamic error msg
			return "redirect:displayall";

		} catch (Exception e) {
			e.printStackTrace();
			redirectAttributes.addFlashAttribute("ResultMes1", "An unexpected error occurred.");
			return "redirect:displayall";
		}
	}

	@PostMapping("/edit")
	public String updateStudent(StudentVO studentVO, RedirectAttributes att) {
		String updateAndSave = studentserv.UpdateAndSave(studentVO);
		// ID, Name, Course sab bind ho jayega
		att.addFlashAttribute("ResultMes1", updateAndSave);

		return "redirect:displayall";
	}

	
	@GetMapping("/delete")
	public String deleteStudent(@RequestParam("sid") Long id, RedirectAttributes radtt) {

		
		try {

			System.out.println("StudentController.deleteStudent()");
			String deleteById = studentserv.DeleteById(id);
			radtt.addFlashAttribute("ResultMes1", deleteById);
		} catch (Exception e) {
			radtt.addFlashAttribute("ResultMes1", e.getMessage());
			return "redirect:displayall";

		}

		return "redirect:displayall";

	}
	
	
	
	//we create one hanlder method and display with pagination concept by default 0 to 5
	
	@GetMapping("/display_pagination")
	public String getbypagination(@PageableDefault(page=0, size=5, sort="name", direction = Sort.Direction.ASC) Pageable pageable
			,Map<String, Object>map)
	{
		System.out.println("StudentController.getbypagination()");
		
		
		Page<Student> studentReportDataByPage = studentserv.getStudentReportDataByPage(pageable);
		
		//here we get the data and display the data like how many record are there and get last and get first
		
		System.out.println("_________Student content___________");
		List<Student> content = studentReportDataByPage.getContent();
		System.out.println(content);
		System.out.print("Student Size  by defualt for page 1:");
		System.out.println(studentReportDataByPage.getSize());
		System.out.print("no of element Available in Database Table:");
		System.out.println(studentReportDataByPage.getTotalElements());
		
		
		//we need to keep into the shared memory
		
		map.put("studentdatalist", content);//here list of student is available for returned page
		
		return "display_student_pagination";
		
		
		
		
	}
	
	
	
	
	
	

}
