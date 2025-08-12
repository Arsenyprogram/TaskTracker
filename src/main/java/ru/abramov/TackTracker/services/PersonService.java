package ru.abramov.TackTracker.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.abramov.TackTracker.entity.Person;
import ru.abramov.TackTracker.repositories.PersonRepository;

import java.util.Optional;


@Service
@Transactional(readOnly = true)
public class PersonService {

    private final PersonRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public PersonService(PersonRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<Person> findByName(String name){
        return userRepository.findByUsername(name);
    }

    @Transactional
    public void save(Person person) {
        if(person.getUsername().equals("admin")){
            person.setRoles("ROLE_ADMIN");
        }
        else{
            person.setRoles("ROLE_USER");
        }
        person.setPassword(passwordEncoder.encode(person.getPassword()));
        userRepository.save(person);
    }
}
