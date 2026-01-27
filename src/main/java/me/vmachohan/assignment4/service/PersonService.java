package me.vmachohan.assignment4.service;

import me.vmachohan.assignment4.dto.PersonRequest;
import me.vmachohan.assignment4.dto.PersonResponse;
import me.vmachohan.assignment4.mapper.PersonMapper;
import me.vmachohan.assignment4.model.Person;
import me.vmachohan.assignment4.repository.PersonRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {
    private final PersonRepository repo;
    private final PersonMapper mapper;

    public PersonService(PersonRepository repo, PersonMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public List<PersonResponse> getAll() {
        List<PersonResponse> all = new ArrayList<>();
        for(Person p : repo.findAll())
            all.add(mapper.toResponse(p));
        return all;
    }

    public PersonResponse add(PersonRequest p)
    {
        var saved = repo.save(mapper.toEntity(p));

        return mapper.toResponse(saved);
    }

    public void delete(Long id) {
       repo.deleteById(id);
    }

    public PersonResponse getPerson(Long id) {
        return mapper.toResponse(repo.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND)
                )
        );
    }
}
