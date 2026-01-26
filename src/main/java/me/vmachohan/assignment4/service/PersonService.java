package me.vmachohan.assignment4.service;

import me.vmachohan.assignment4.model.Person;
import me.vmachohan.assignment4.model.Student;
import me.vmachohan.assignment4.model.Teacher;
import me.vmachohan.assignment4.repository.PersonRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {
    private final PersonRepository repo;

    public PersonService(PersonRepository repo) {
        this.repo = repo;
    }

    public List<Person> getAll() {
        return repo.findAll();
    }

    public Person add(Person p)
    {
        return repo.save(p);
    }

    public void delete(Long id) {
       repo.deleteById(id);
    }

    public Person getPerson(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND)
                );
    }
}
