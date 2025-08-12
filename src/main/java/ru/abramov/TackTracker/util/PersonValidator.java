package ru.abramov.TackTracker.util;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import ru.abramov.TackTracker.dto.PersonDto;
import ru.abramov.TackTracker.entity.Person;
import ru.abramov.TackTracker.services.PersonService;

@Component
public class PersonValidator implements Validator {
    private final PersonService personService;
    private final ModelMapper modelMapper;

    @Autowired
    public PersonValidator(PersonService personService, ModelMapper modelMapper) {
        this.personService = personService;
        this.modelMapper = modelMapper;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return PersonDto.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Person person = modelMapper.map( target, Person.class);
        if(personService.findByName(person.getUsername()).isEmpty()) {
            return;
        }

        errors.rejectValue("username", "", "Человек с таким именем уже существует");
    }
}
