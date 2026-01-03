package me.vmachohan.assignment4.model;

import java.util.List;

public class Teacher extends EducationalMember {
    public Teacher() {
    }

    public Teacher(String name, int age, List<String> subjects) {
        super(name, age, subjects);
    }
}
