package com.school.consumer.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    private String first_name;
    private String last_name;
    private int id;
    private int grade;
    private String department;

}
