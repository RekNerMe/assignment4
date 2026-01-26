package me.vmachohan.assignment4.model;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@DiscriminatorValue("STUDENT")
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Student extends Person {
    @ElementCollection
    private List<String> subjects = new ArrayList<>();


    public Student(String name, String email, List<String> subjects){
        super(name, email);
        this.subjects = subjects;
    }}
