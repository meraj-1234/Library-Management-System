package com.Meraj.Library_Management_System.Service;

import com.Meraj.Library_Management_System.DTO.StudentRequestDto;
import com.Meraj.Library_Management_System.DTO.StudentResponseDto;
import com.Meraj.Library_Management_System.DTO.StudentUpdateEmailRequestDto;
import com.Meraj.Library_Management_System.Entity.LibraryCard;
import com.Meraj.Library_Management_System.Entity.Student;
import com.Meraj.Library_Management_System.Enum.CardStatus;
import com.Meraj.Library_Management_System.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class StudentService {
    @Autowired
    StudentRepository studentRepository;

    public void addStudent( StudentRequestDto studentRequestDto){

        //object of student
      Student student=new Student();
      student.setEmail(studentRequestDto.getEmail());
      student.setAge(studentRequestDto.getAge());
      student.setName(studentRequestDto.getName());
      student.setDepartment(studentRequestDto.getDepartment());

      //object of card
        LibraryCard card=new LibraryCard();
        card.setStatus(CardStatus.ACTIVETED);
        card.setStudent(student);
       // set card in student
        student.setCard(card);
        studentRepository.save(student);

    }
    public String findByEmail(String email){
        Student student=studentRepository.findByEmail(email);
        return student.getName();
    }

    public StudentResponseDto updateEmail(StudentUpdateEmailRequestDto studentUpdateEmailRequestDto){
        Student student=studentRepository.findById(studentUpdateEmailRequestDto.getId()).get();
        student.setEmail(studentUpdateEmailRequestDto.getEmail());
    // update step
        Student updateStudent=studentRepository.save(student);
      // convert student to response
         StudentResponseDto studentResponseDto=new StudentResponseDto();
         studentResponseDto.setEmail(updateStudent.getEmail());
         studentResponseDto.setId(updateStudent.getId());
         studentResponseDto.setName(updateStudent.getName());
         return studentResponseDto;
    }
}
