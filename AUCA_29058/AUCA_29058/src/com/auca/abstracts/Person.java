package com.auca.abstracts;
import java.time.LocalDate;


public abstract class Person {
    String personId;
    String firstName;
    String lastName;
    String email;
    String phoneNumber;
    LocalDate dateOfBirth;

    public abstract String getRoleDescription();
    public abstract String getAcademicCategory();

}
