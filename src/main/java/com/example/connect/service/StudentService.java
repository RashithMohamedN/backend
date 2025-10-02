package com.example.connect.service;

import java.util.List;
import java.util.Optional;

import com.example.connect.model.Students;
import com.example.connect.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    StudentRepo sr;
    public List<Students> getAllStudents() {
        return sr.findAll();
    }

    public void AddStdMarks(int rollno, String name, int tamil, int english, int maths, int science, int sScience) {
        Students s = new Students(rollno,name,tamil,english,maths,science,sScience);
        sr.save(s);
    }

    public Optional<Students> GetStd(int rollno) {
        return sr.findById(rollno);
    }
}
