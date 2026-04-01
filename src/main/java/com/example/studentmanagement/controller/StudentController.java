package com.example.studentmanagement.controller;
import com.example.studentmanagement.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.studentmanagement.service.StudentService;
import java.util.List;

@RestController
public class StudentController
{
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService stuService)
    {
        this.studentService = stuService;
    }

    @GetMapping("/students")
    public List<Student> getStudents()
    {
        return studentService.getStudentList();
    }

    @GetMapping("/students/{reg_no}")
    public Student getStudentByRegNo(@PathVariable int reg_no)
    {
        return studentService.searchStudentByRegNo(reg_no);
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student)
    {
        return studentService.addStudent(student);
    }

    @PutMapping("/students/{reg_no}")
    public Student updateStudent(@PathVariable int reg_no, @RequestBody Student student)
    {
        return studentService.updateStudent(reg_no, student);
    }

    @DeleteMapping("/students/{reg_no}")
    public Student deleteStudentByRegNo(@PathVariable int reg_no)
    {
        return studentService.deleteStudentByRegNo(reg_no);
    }
}
