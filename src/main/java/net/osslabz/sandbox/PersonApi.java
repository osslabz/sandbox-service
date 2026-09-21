package net.osslabz.sandbox;

import java.util.List;
import java.util.Optional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class PersonApi {

    private final PersonRepository personRepository;


    public PersonApi(PersonRepository personRepository) {

        this.personRepository = personRepository;
    }


    @GetMapping("/api/person/all")
    public List<Person> findAll() {

        return personRepository.findAll();
    }


    @GetMapping("/api/person/{id}")
    public Optional<Person> findById(@PathVariable("id") Long id) {

        return personRepository.findById(id);
    }


    @PostMapping("/api/test")
    public Payload create(@RequestBody Payload payload) {

        return payload;
    }
}