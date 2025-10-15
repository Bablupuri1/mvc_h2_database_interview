package com.example.ProductServices;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.Model.Student;
import com.example.ProductRepo.StudentRepo;
import com.example.StudentVO.StudentVO;

@Service
public class StudentServices implements StudentCommomServices {

	@Autowired
	StudentRepo studentrepo;

	@Override
	public List<Student> getAllStudent() {
		List<Student> all = studentrepo.findAll();

		return all;
	}

	@Override
	public StudentVO getStudentByid(Long id) {
		Student studententity = studentrepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student ID not found: " + id));

		StudentVO studentvao = new StudentVO();
		BeanUtils.copyProperties(studententity, studentvao);

		return studentvao;
	}

	
	
	
	
	@Override
	public String UpdateAndSave(StudentVO studentvo) {

		// first of all check exit or not this student
		Student studententity = studentrepo.findById(studentvo.id)
				.orElseThrow(() -> new IllegalArgumentException("Student ID not found: " + studentvo.getId()));


		BeanUtils.copyProperties(studentvo, studententity);
		studentrepo.save(studententity);
		
		
		return studentvo.getId() + "Student Updated Successfully....";
	}
	
	
	@Override
	public String DeleteById(Long id) {
		
		
		System.out.println("StudentServices.DeleteById()");
		//beffore deletion we need to check first of all its available or not
		
		Student studententity = studentrepo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student ID not found: " + id));

		studentrepo.delete(studententity);
		
		
		
		return "Student iD:"+studententity.getId()+"Deleted Successfully...";
	}
	
	
	
	
@Override
	public Page<Student> getStudentReportDataByPage(Pageable pageable)
   {
	
	System.out.println("StudentServices.getStudentReportDataByPage()");
	
	Page<Student> all = studentrepo.findAll(pageable);
	
	
	//here return list of student entity
	
	
	
	
	
		return all;
	}
	
	

}
