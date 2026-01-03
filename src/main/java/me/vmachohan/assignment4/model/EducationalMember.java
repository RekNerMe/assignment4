package me.vmachohan.assignment4.model;

import java.util.ArrayList;
import java.util.List;

public abstract class EducationalMember extends Person{
    private List<String> subjects = new ArrayList<>();

    EducationalMember() {
    }

    EducationalMember(String name, int age, List<String> subjects) {
        super(name, age);
        this.subjects = subjects;
    }

    public List<String> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<String> subjects) {
        this.subjects = subjects;
    }
}
