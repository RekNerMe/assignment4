package me.vmachohan.assignment4.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Student extends Person {
    private List<String> subjects = new ArrayList<>();


    public Student(Long id, String name, String email, List<String> subjects){
        super(id, name, email);
        this.subjects = subjects;
    }}
