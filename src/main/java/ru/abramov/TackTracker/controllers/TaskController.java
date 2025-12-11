package ru.abramov.TackTracker.controllers;

import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.converter.json.GsonBuilderUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.abramov.TackTracker.dto.Task.TaskDto;
import ru.abramov.TackTracker.entity.Person;
import ru.abramov.TackTracker.entity.Task;
import ru.abramov.TackTracker.services.PersonService;
import ru.abramov.TackTracker.services.TaskService;


@Controller
@RequestMapping("/home")
public class TaskController {

    private final TaskService taskService;
    private final PersonService personService;
    private final ModelMapper modelMapper;

    public TaskController(TaskService taskService, PersonService personService, ModelMapper modelMapper) {
        this.taskService = taskService;
        this.personService = personService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("")
    public String getTasks(Model model) {
        model.addAttribute("tasks", taskService.getTasksForCurrentPerson());
        return "home";
    }

    @PostMapping("/createTask")
    public String createTask(@ModelAttribute TaskDto taskDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "task/createTask";
        }
        Task task = modelMapper.map(taskDto, Task.class);
        taskService.createTask(task);
        return "redirect:/home";
    }

    @GetMapping("/createTask")
    public String showCreateTaskForm(Model model) {
        model.addAttribute("taskDto", new TaskDto()); // Добавляем пустой DTO
        return "task/createTask";
    }


    @DeleteMapping("/{id}")
    @ResponseBody
    public void deleteTask(@PathVariable int id) {
        Task task = taskService.getTaskById(id);
        taskService.deleteTask(task);
    }


    @PatchMapping("/{id}")
    public String updateTask(@PathVariable int id, @ModelAttribute @Valid TaskDto taskDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "task/editTask";
        }
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        Person person = personService.findByName(auth.getName()).get();
        Task task = modelMapper.map(taskDto, Task.class);
        task.setId(id);
        task.setOwner(person);
        taskService.updateTask(task);
        return "redirect:/home";
    }

    @GetMapping("/editTask/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Task task = taskService.getTaskById(id);
        TaskDto taskDto = modelMapper.map(task, TaskDto.class);
        model.addAttribute("taskDto", taskDto);
        System.out.println("Hello");
        return "task/editTask";
    }




}
