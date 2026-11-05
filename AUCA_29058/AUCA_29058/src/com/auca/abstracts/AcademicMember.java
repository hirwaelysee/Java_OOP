package com.auca.abstracts;
import com.auca.department.Department;
import java.time.LocalDate;
import com.auca.abstracts.Person;

public abstract class AcademicMember extends Person{
    String memberNumber;
    Department department;
    LocalDate joinDate;
    String academicStatus;
    String institutional;
    String advisorName;
}
