package com.example.lms.Controller;

import com.example.lms.Api.Api;
import com.example.lms.Model.Student;
import com.example.lms.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getStudents() {
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors){
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new Api("Student Added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean update = studentService.updateStudent(id, student);
        if (update) {
            return ResponseEntity.status(200).body(new Api("Update it successfully"));
        }
        return ResponseEntity.status(400).body(new Api("not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletedStudent(@PathVariable String id){
        boolean isDeleted = studentService.deletedStudent(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new Api("deleted successful"));
        }
        return ResponseEntity.status(400).body(new Api("not found"));
    }

    @GetMapping("/byAge/{age}")
public ResponseEntity<?> byAge(@PathVariable  int age){
    ArrayList<Student>  byAge = studentService.byAge(age);
    if(byAge.isEmpty()){
        return ResponseEntity.status(400).body(new Api("not found"));
    }
    return ResponseEntity.status(200).body(byAge);
}

@GetMapping("/byHours/{hours}")
public ResponseEntity<?> byHours(@PathVariable int hours){
    ArrayList<Student>  byHours = studentService.byHours(hours);
if(byHours.isEmpty()){
    return ResponseEntity.status(400).body(new Api("not found"));
}
return ResponseEntity.status(200).body(byHours);
}



}