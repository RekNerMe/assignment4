package me.vmachohan.assignment4.service;

import me.vmachohan.assignment4.model.Person;
import me.vmachohan.assignment4.model.Student;
import me.vmachohan.assignment4.model.Teacher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {
    private final List<Person> personRepo = new ArrayList<>();


    public PersonService(){

        personRepo.add(new Student(1L, "Alice", "a@mail.com", List.of("Math")));
        personRepo.add(new Teacher(2L, "Bob", "b@mail.com", List.of("Physics")));
    }

    public List<Person> getAll() {
        return personRepo;
    }

    public Person add(Person p)
    {
        if (p.getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "ID is required"
            );
        }

        if (isExist(p.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Person already exists"
            );
        }

        personRepo.add(p);
        return p;
    }

    private boolean isExist(Long id) {
        return personRepo.stream()
                .anyMatch(p -> p.getId().equals(id));
    }

    public void delete(Long id) {
        personRepo.removeIf(p -> p.getId().equals(id));
    }

    public Person getPerson(Long id) {
        return personRepo.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
