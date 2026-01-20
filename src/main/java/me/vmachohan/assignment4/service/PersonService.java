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
    private long nextId = 1;

    public PersonService(){
        add(new Student("Alice", "a@mail.com", List.of("Math")));
        add(new Teacher( "Bob", "b@mail.com", List.of("Physics")));
    }

    public List<Person> getAll() {
        return personRepo;
    }

    public Person add(Person p)
    {
        p.setId(nextId++);
        personRepo.add(p);
        return p;
    }

    public void delete(Long id) {
        personRepo.removeIf(p -> p.getId().equals(id));
    }

    public Person getPerson(Long id) {
        return personRepo.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found")
                );
    }
}
