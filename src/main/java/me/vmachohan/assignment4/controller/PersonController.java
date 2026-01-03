package me.vmachohan.assignment4.controller;

import me.vmachohan.assignment4.model.Person;
import me.vmachohan.assignment4.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping
    public List<Person> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Person getById(@PathVariable Long id){
        return service.getPerson(id);
    }

    @PostMapping
    public Person add(@RequestBody Person p) {
        return service.add(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
