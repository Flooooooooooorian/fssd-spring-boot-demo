package de.neuefische.java.fssdspringbootdemo.hello;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/person")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

//    public PersonController(PersonService personService) {
//        this.personService = personService;
//    }

    @GetMapping
    public List<Person> getAllPersons() {
        return personService.getAllPerson();
    }

    @PostMapping
    public Person postPerson(@RequestBody PersonCreationDto personDto) {
        return personService.createPerson(personDto);
    }
}
