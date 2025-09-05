package com.Meraj.Library_Management_System.Controller;

import com.Meraj.Library_Management_System.DTO.StudentRequestDto;
import com.Meraj.Library_Management_System.DTO.StudentResponseDto;
import com.Meraj.Library_Management_System.DTO.StudentUpdateEmailRequestDto;
import com.Meraj.Library_Management_System.Entity.Student;
import com.Meraj.Library_Management_System.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Student")
public class StudentController {
    @Autowired
    StudentService studentService;
    @PostMapping("/add")
    public String addStudent(@RequestBody StudentRequestDto studentRequestDto){
        studentService.addStudent(studentRequestDto);
        return "Student has been added";

    }
    @GetMapping("/find_by_email")
    public String findStudentByEmail(@RequestParam("email") String email){
        return studentService.findByEmail(email);
    }

    @PutMapping("/update_email")
    public StudentResponseDto updateEmail(@RequestBody StudentUpdateEmailRequestDto studentUpdateEmailRequestDto){
        return studentService.updateEmail(studentUpdateEmailRequestDto);
    }
}
