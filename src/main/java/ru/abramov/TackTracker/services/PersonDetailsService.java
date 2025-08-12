package ru.abramov.TackTracker.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.abramov.TackTracker.entity.Person;
import ru.abramov.TackTracker.repositories.PersonRepository;
import ru.abramov.TackTracker.security.PersonDetails;

import java.util.Optional;

@Service
public class PersonDetailsService implements UserDetailsService {
    private final PersonRepository personRepository;

    @Autowired
    public PersonDetailsService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       Optional<Person> person = personRepository.findByUsername(username);
       if(person.isEmpty()){
           throw new UsernameNotFoundException("User this name does not exist");
       }

       return new PersonDetails(person.get());
    }
}
