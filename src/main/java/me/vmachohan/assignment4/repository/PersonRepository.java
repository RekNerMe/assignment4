package me.vmachohan.assignment4.repository;

import me.vmachohan.assignment4.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}