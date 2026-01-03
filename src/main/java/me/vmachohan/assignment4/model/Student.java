package me.vmachohan.assignment4.model;

import java.util.List;

public class Student extends EducationalMember {
    public Student() {
    }

    public Student(String name, int age, List<String> subjects) {
        super(name, age, subjects);
    }
}
