package me.vmachohan.assignment4.repo;

import jakarta.annotation.PostConstruct;
import me.vmachohan.assignment4.model.Person;
import me.vmachohan.assignment4.model.Student;
import me.vmachohan.assignment4.model.Teacher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PersonRepository {
    private final Map<Long, Person> storage = new HashMap<>();
    private final AtomicLong ids = new AtomicLong();
    private static final Logger LOGGER = LoggerFactory.getLogger(PersonRepository.class);

    public PersonRepository(){
        LOGGER.info("created");
    }

    public List<Person> getAll(){
        return new ArrayList<>(storage.values());
    }

    public Person save(Person p) {
        p.setId(ids.incrementAndGet());
        storage.put(p.getId(), p);
        return p;
    }

    public void delete(Long id) {
        storage.remove(id);
    }

    @PostConstruct
    public void preloadPeople(){
        LOGGER.debug("called");
        save(new Student("Lukasz", 21, List.of("Math", "History")));
        LOGGER.info("new student saved");
        save(new Teacher("Grzegorz", 21, List.of("Math", "History")));
        LOGGER.info("new teacher saved");
    }

    public Person get(Long id) {
        return storage.getOrDefault(id, null);
    }
}
