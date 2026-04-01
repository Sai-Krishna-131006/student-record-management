package com.example.studentmanagement.model;

public class Student
{
    private int reg_no;
    private String name;
    private String department;
    private int age;

    public Student()
    {}
    public Student(int reg_no, String name, String department, int age)
    {
        this.reg_no = reg_no;
        this.name = name;
        this.department = department;
        this.age = age;
    }
    public Student(Student student)
    {
        reg_no = student.reg_no;
        name = student.name;
        department = student.department;
        age = student.age;

    }

    public int getReg_no()
    {
        return reg_no;
    }
    public String getName()
    {
        return name;
    }
    public String getDepartment()
    {
        return department;
    }
    public int getAge()
    {
        return age;
    }
    public void setReg_no(int reg_no)
    {
        this.reg_no = reg_no;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setDepartment(String department)
    {
        this.department = department;
    }
    public void setAge(int age)
    {
        this.age = age;
    }

}
