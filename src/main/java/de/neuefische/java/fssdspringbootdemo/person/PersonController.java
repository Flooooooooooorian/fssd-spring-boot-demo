package de.neuefische.java.fssdspringbootdemo.person;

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

    @GetMapping("/{id}")
    public Person getPersonById(@PathVariable String id) {
        return personService.findById(id);
    }

    @PostMapping
    public Person postPerson(@RequestBody PersonCreationDto personDto) {
        return personService.createPerson(personDto);
    }

//    @ExceptionHandler(NoSuchElementException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public ErrorMessage handleNoSuchElementException(NoSuchElementException exception) {
//        return new ErrorMessage(exception.getMessage(), Instant.now());
//    }
}
