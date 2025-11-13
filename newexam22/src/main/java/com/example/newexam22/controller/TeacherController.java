package com.example.newexam22.controller;

import com.example.newexam22.model.Student;
import com.example.newexam22.model.Teacher;
import com.example.newexam22.service.StudentService;
import com.example.newexam22.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

}