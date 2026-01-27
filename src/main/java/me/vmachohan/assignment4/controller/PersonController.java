package me.vmachohan.assignment4.controller;

import jakarta.validation.Valid;
import me.vmachohan.assignment4.dto.PersonRequest;
import me.vmachohan.assignment4.dto.PersonResponse;
import me.vmachohan.assignment4.model.Person;
import me.vmachohan.assignment4.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping
    public List<PersonResponse> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public PersonResponse getById(@PathVariable Long id){
        return service.getPerson(id);
    }

    @PostMapping
    public PersonResponse add(@Valid @RequestBody PersonRequest p) {
        return service.add(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
