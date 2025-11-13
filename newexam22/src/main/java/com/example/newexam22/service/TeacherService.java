package com.example.newexam22.service;

import com.example.newexam22.model.Student;
import com.example.newexam22.model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherService {

    ArrayList<Teacher> teacherslist = new ArrayList<>();

    public ArrayList<Teacher> getallteacherlist(){
        return teacherslist;
    }

    public void addteacher(Teacher teacher){
        teacherslist.add(teacher);
    }

    public ArrayList<Teacher> getTeacherslist(){
        return teacherslist;
    }

    public void addnewTeacher(Teacher teacher){
       teacherslist.add(teacher);
    }

    public boolean updateTeacher(String index , Teacher teacher){
       for(int i=0; i<teacherslist.size(); i++){
           if(teacherslist.get(i).getId().equals(index)){
               teacherslist.set(i,teacher);
               return true;
           }
       }
       return false;
    }
    public void deleteTeacher(String index){
        teacherslist.remove(index);
    }

    public Teacher findteacher(String index){
        for(Teacher t : teacherslist){
            if(t.getId().equals(index)){
                return t;
            }
        }
        return null;
    }

    public ArrayList<Teacher> teachersalaryabove(double salary){
        ArrayList<Teacher>aboveaagre = new ArrayList<>();
        for(Teacher t : teacherslist){
            if(t.getSalary() >= salary){
                aboveaagre.add(t);
            }
        }
        return aboveaagre;

    }







}
