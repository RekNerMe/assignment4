package me.vmachohan.assignment4.model;


import lombok.*;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class Teacher extends Person {
    private List<String> subjects = new ArrayList<>();

    public Teacher(String name, String email, List<String> subjects){
        super(null, name, email);
        this.subjects = subjects;
    }
}
