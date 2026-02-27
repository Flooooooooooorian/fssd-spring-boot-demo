package de.neuefische.java.fssdspringbootdemo.hello;

import de.neuefische.java.fssdspringbootdemo.person.Person;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String getHello() {
        return "Hello";
    }

    @GetMapping("/hello/{id}")
    public Person getById(@PathVariable String id, @RequestParam String search) {
        System.out.println(search);
        return new Person(id, "name");
    }

    @PostMapping("/hello")
    public boolean createObject(@RequestBody List<Person> body) {
        System.out.println(body);
        return true;
    }
}
