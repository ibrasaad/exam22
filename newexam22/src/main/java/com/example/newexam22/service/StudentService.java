package com.example.newexam22.service;

import com.example.newexam22.model.Student;
import com.example.newexam22.model.Teacher;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.sql.Struct;
import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList <Student> studentslist = new ArrayList<>();

    public ArrayList<Student> getStudentslist(){
        return studentslist;
    }

    public void addStudent(Student student){
        studentslist.add(student);
    }

    public boolean updateStudent(String index , Student student){
        for(int i=0; i<studentslist.size(); i++){
            if(studentslist.get(i).getId().equals(index)){
                studentslist.set(i,student);
                return true;
            }
        }
        return false;
    }


    public boolean deleteStudent(String id){
        for(Student s : studentslist){
            if(s.getId().equals(id)){
                studentslist.remove(id);
                return true;
            }
        }
        return false;
    }

    public Student onestudent(String name){
        for(Student t : studentslist){
            if(t.getName().equals(name)){
                return t;
            }
        }
        return null;
    }

    public ArrayList<Student> allstudentmajor(String major){
        ArrayList<Student> studentwithsamemajor = new ArrayList<>();
        for(Student t : studentslist){
            if(t.getMajor().equals(major)){
                studentwithsamemajor.add(t);
            }
        }
        return studentwithsamemajor;

    }










    }

