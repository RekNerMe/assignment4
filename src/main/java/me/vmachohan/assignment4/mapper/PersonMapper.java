package me.vmachohan.assignment4.mapper;

import me.vmachohan.assignment4.dto.PersonRequest;
import me.vmachohan.assignment4.dto.PersonResponse;
import me.vmachohan.assignment4.model.Person;
import me.vmachohan.assignment4.model.Student;
import me.vmachohan.assignment4.model.Teacher;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {

    public Person toEntity(PersonRequest dto) {
        return switch (dto.type()) {
            case "student" -> new Student(dto.name(), dto.email(), dto.subjects());
            case "teacher" -> new Teacher(dto.name(), dto.email(), dto.subjects());
            default -> throw new IllegalArgumentException("unknown type of person");
        };
    }


    public PersonResponse toResponse(Person p){
        return  switch (p){
            case Student s -> new PersonResponse(
                    s.getId(),
                    "student",
                    s.getName(),
                    s.getEmail(),
                    s.getSubjects());
            case Teacher t -> new PersonResponse(
                    t.getId(),
                    "teacher",
                    t.getName(),
                    t.getEmail(),
                    t.getSubjects());
            default -> throw new IllegalArgumentException();
        };
    }


}
