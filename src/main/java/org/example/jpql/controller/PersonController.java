package org.example.jpql.controller;


import org.example.jpql.entity.Person;
import org.example.jpql.repository.PersonRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    // ==================== CRUD ====================

    @GetMapping
    public List<Person> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Person create(@RequestBody Person person) {
        return repository.save(person);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> update(@PathVariable Long id, @RequestBody Person updated) {
        return repository.findById(id)
                .map(person -> {
                    person.setName(updated.getName());
                    person.setSurname(updated.getSurname());
                    person.setAge(updated.getAge());
                    person.setPhoneNumber(updated.getPhoneNumber());
                    person.setCity(updated.getCity());
                    return ResponseEntity.ok(repository.save(person));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // ==================== Новые методы из задания ====================

    @GetMapping("/city/{city}")
    public List<Person> getByCity(@PathVariable String city) {
        return repository.findByCityIgnoreCase(city);
    }

    @GetMapping("/younger-than/{age}")
    public List<Person> getYoungerThan(@PathVariable Integer age) {
        return repository.findByAgeLessThanOrderByAgeAsc(age);
    }

    @GetMapping("/by-name")
    public ResponseEntity<Person> getByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname) {

        return repository.findByNameAndSurname(name, surname)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
