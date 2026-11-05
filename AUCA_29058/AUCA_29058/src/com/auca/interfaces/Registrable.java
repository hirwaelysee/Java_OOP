package com.auca.interfaces;

public interface Registrable {
    int min_name_length = 0;
    int max_name_length = 0;
    int max_email_length = 0;
    int min_phone_length = 0;
    int max_phone_length = 0;
    String date_pattern = "";

    void validate();
    void printDetails();
    String getRegistrationSummary();

}
