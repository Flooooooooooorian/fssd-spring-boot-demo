package de.neuefische.java.fssdspringbootdemo.person;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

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

    public Person findById(String id) {
//        boolean b = personRepository.existsById(id);
        return personRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Person mit id: " + id + " nicht gefunden!"));
    }
}
