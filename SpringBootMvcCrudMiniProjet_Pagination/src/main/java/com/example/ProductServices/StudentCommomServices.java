package com.example.ProductServices;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.Model.Student;
import com.example.StudentVO.StudentVO;

public interface StudentCommomServices {
    List<Student> getAllStudent();
    StudentVO getStudentByid(Long id); //  Yeh method yahan hona chahiye
    String UpdateAndSave(StudentVO studentvo);
    String DeleteById(Long id);
    Page<Student> getStudentReportDataByPage(Pageable pageable);
    
    
}
