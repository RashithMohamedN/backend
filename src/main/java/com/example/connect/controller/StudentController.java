package com.example.connect.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.connect.model.Students;
import com.example.connect.service.StudentService;

@RestController
//@CrossOrigin (origins = "http://localhost:5500")
//@CrossOrigin (origins = "http://localhost:5173")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://silly-stardust-eb540f.netlify.app"
})
public class StudentController {
    @Autowired
    StudentService studentService;
    @GetMapping("/students")
    public List<Students> getAllStudents() {
        return studentService.getAllStudents();
    }
    @PostMapping("/students/marks")
    public String AddStdMarks(@RequestParam("rollno") int rollno,
                              @RequestParam("name") String name,
                              @RequestParam("tamil") int tamil,
                              @RequestParam("english") int english,
                              @RequestParam("maths") int maths,
                              @RequestParam("science") int science,
                              @RequestParam("s_science") int s_science){
        studentService.AddStdMarks(rollno,name,tamil,english,maths,science,s_science);
        return "Student of "+name+"'s mark will be added on database....";
    }
    @GetMapping("/students/{rollno}")
    public Optional<Students> GetStd(@PathVariable int rollno){
        return studentService.GetStd(rollno);
    }
}
