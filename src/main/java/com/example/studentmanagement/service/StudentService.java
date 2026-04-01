package com.example.studentmanagement.service;
import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService
{
    private final List<Student> StudentList = new ArrayList<>();

    public List<Student> getStudentList()
    {
        return StudentList;
    }

    public Student addStudent(Student student)
    {
        StudentList.add(student);
        return student;
    }

    public Student searchStudentByRegNo(int reg_no)
    {
        for(Student student : StudentList)
        {
            if(student.getReg_no() == reg_no)
            {
                return student;
            }
        }
        return null;
    }

    public Student deleteStudentByRegNo(int reg_no)
    {
        Iterator<Student> iterator = StudentList.iterator();
        while(iterator.hasNext())
        {
            Student student = iterator.next();
            if(student.getReg_no() == reg_no)
            {
                iterator.remove();
                return student;
            }
        }
        return null;
    }

    public Student updateStudent(int reg_no, Student newstudent)
    {
        for(Student student : StudentList)
        {
            if(student.getReg_no() == reg_no)
            {
                student.setName(newstudent.getName());
                student.setDepartment(newstudent.getDepartment());
                student.setAge(newstudent.getAge());
                return student;
            }
        }
        return null;
    }
}
