package ru.netology.hw5.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.hw5.entity.Person;
import ru.netology.hw5.repository.PRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PService {

    private final PRepository personRepository;

    public Person createPerson(Person person) {
        return personRepository.save(person);
    }

    public Person getPersonById(Long id) {
        return personRepository.findById(id).orElseThrow(() -> new RuntimeException("Person not found with id: " + id));
    }

    public Person updatePerson(Long id, Person person) {
        personRepository.findById(id).orElseThrow(() -> new RuntimeException("Person not found with id: " + id));
        person.setId(id);
        return personRepository.save(person);
    }

    public void deletePersonById(Long id) {
        personRepository.deleteById(id);
    }

    public List<Person> getPersonByCity(String city) {
        return personRepository.findByCity(city);
    }

    public List<Person> getPersonsByAgeLessThanOrderBy(int age) {
        return personRepository.findByAgeLessThanOrderByAge(age);
    }

    public Person getPersonByNameAndSurname(String name, String surname) {
        return personRepository.findByNameAndSurname(name, surname).orElseThrow(() -> new RuntimeException("Person not found with name: " + name + " and surname: " + surname));
    }
}