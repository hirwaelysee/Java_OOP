package com.auca.abstracts;
import java.time.LocalDate;

import com.auca.interfaces.Identifiable;
import com.auca.interfaces.Registrable;

public abstract class Person implements Identifiable, Registrable {
    String personId;
    String firstName;
    String lastName;
    String email;
    String phoneNumber;
    LocalDate dateOfBirth;

    public abstract String getRoleDescription();
    public abstract String getAcademicCategory();

}
