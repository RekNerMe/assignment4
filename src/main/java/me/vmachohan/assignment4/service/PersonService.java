package me.vmachohan.assignment4.service;

import me.vmachohan.assignment4.model.Person;
import me.vmachohan.assignment4.repo.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {
    private final PersonRepository repo;


    public PersonService(PersonRepository repo){
        this.repo = repo;
    }

    public List<Person> getAll() {
        return repo.getAll();
    }

    public Person add(Person p) {
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.delete(id);
    }

    public Person getPerson(Long id) {
        return repo.get(id);
    }
}
