package ru.abramov.TackTracker.controllers;

import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import ru.abramov.TackTracker.dto.PersonDto;
import ru.abramov.TackTracker.entity.Person;
import ru.abramov.TackTracker.services.PersonService;
import ru.abramov.TackTracker.util.PersonValidator;

@Controller
@RequestMapping("")
public class UserController {
    private final PersonService personService;
    private final ModelMapper modelMapper;
    private final PersonValidator personValidator;


    public UserController(PersonService userService, ModelMapper modelMapper, PersonValidator personValidator) {
        this.personService = userService;
        this.modelMapper = modelMapper;
        this.personValidator = personValidator;
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @PostMapping("/registration")
    public String registration(@ModelAttribute("personDto") @Valid PersonDto personDto, BindingResult bindingResult){
        personValidator.validate(personDto, bindingResult);
        if (bindingResult.hasErrors()) {
            return "registration";
        }

        Person person = modelMapper.map(personDto, Person.class);

        personService.save(person);
        return "redirect:/home";
    }


    @GetMapping("/registration")
    public String registration(Model model){
        model.addAttribute("personDto", new PersonDto());
        return "registration";
    }

}
