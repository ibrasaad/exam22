package com.example.newexam22.controller;

import com.example.newexam22.model.Student;
import com.example.newexam22.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Array;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    public ResponseEntity<?> getallstudent(){
        return ResponseEntity.status(200).body(studentService.getStudentslist());
    }
    @PostMapping("/add/{student}")
    public ResponseEntity<?> addstudent(@RequestBody @Valid Student student , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return  ResponseEntity.status(400).body(message);
        }
        return ResponseEntity.status(200).body(studentService.getStudentslist());
    }

    @PutMapping("/update/{student}")
    public ResponseEntity<?> addstudent(String index , Student student , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return  ResponseEntity.status(400).body(message);
        }
        return ResponseEntity.status(200).body(studentService.getStudentslist());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id ){

        return ResponseEntity.status(200).body(("delete"));
    }
    @GetMapping("/getstudent/{student}")
    public ResponseEntity<?> getstudent(@PathVariable String id ){
        return ResponseEntity.status(200).body(studentService.getStudentslist());
    }






}
