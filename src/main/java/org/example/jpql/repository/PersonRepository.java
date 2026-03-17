package org.example.jpql.repository;


import org.example.jpql.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    // Поиск по городу (регистронезависимо)
    List<Person> findByCityIgnoreCase(String city);

    // Люди младше age, отсортированные по возрасту по возрастанию
    List<Person> findByAgeLessThanOrderByAgeAsc(Integer age);

    // Поиск по имени + фамилии (один результат)
    Optional<Person> findByNameAndSurname(String name, String surname);
}
