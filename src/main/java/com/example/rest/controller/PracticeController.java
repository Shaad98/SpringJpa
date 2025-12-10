package com.example.rest.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.rest.model.Patient;
import com.example.rest.model.Student;
import com.example.rest.repository.PatientRepository;
import com.example.rest.service.StudentService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;




@RestController

public class PracticeController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private PatientRepository patientRepository;

    @GetMapping("/data")
    // @Transactional
    public List<Student> getMethodName() {
        List<Student> students = studentService.getAllStudents();
        // Dirty Read
        // It get automatic update for id 1 also save in db
        // Full function follows ACID or say Session
        // students.get(0).setName("Shaad");
        return students;
    }


    // your saved obj get updated after saving it get id also if you do customization while saving it will reflect

    // @PostMapping("/add")
    // public Student postMethodName(@RequestBody Student student) {
        
    //     Student s = new Student();
    //     s.setName(student.getName());
    //     studentService.saveStudent(s);
    //     System.out.println(s);
    //     return student;
    // }


    // Simply return null

    // @GetMapping("/getSpecificPatient")
    // public Patient getPatient() {
    //     Patient p = patientRepository.findByName("Ravi");
    //     System.out.println(p);
    //     return p;
    // }
    


    
    
}
