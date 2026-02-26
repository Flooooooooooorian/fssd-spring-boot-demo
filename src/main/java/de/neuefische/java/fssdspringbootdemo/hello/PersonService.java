package de.neuefische.java.fssdspringbootdemo.hello;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;

    public List<Person> getAllPerson() {
        return personRepository.findAll();
    }

    public Person createPerson(PersonCreationDto personDto) {
        Person personToSave = new Person(null, personDto.name());
        return personRepository.save(personToSave);
    }
}
