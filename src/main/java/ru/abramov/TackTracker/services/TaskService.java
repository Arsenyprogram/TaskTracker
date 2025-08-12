package ru.abramov.TackTracker.services;

import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.Transient;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.abramov.TackTracker.dto.Task.TaskDto;
import ru.abramov.TackTracker.entity.Person;
import ru.abramov.TackTracker.entity.Task;
import ru.abramov.TackTracker.repositories.PersonRepository;
import ru.abramov.TackTracker.repositories.TaskRepository;

import java.util.Collections;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class TaskService {

    private final PersonRepository personRepository;
    private final TaskRepository taskRepository;
    private final ModelMapper modelMapper;

    public TaskService(PersonRepository personRepository, TaskRepository taskRepository, ModelMapper modelMapper) {
        this.personRepository = personRepository;
        this.taskRepository = taskRepository;
        this.modelMapper = modelMapper;
    }

    public List<Task> getTasksForCurrentPerson() {
        Person person = getCurrentPerson();
        List<Task> tasks = taskRepository.findByOwner(person);
        if (tasks == null) {
            return Collections.emptyList();
        }
        return tasks;
    }
    @Transactional
    public void createTask(Task task) {
        Person person = getCurrentPerson();
        task.setOwner(person);
        taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Task task) {
        taskRepository.delete(task);
    }

    public Task getTaskById(int id) {
        return taskRepository.findById(id).orElseThrow(() -> new UsernameNotFoundException("такой задачи нет"));
    }

    @Transactional
    public void updateTask(Task task) {
        taskRepository.save(task);
    }


    private Person getCurrentPerson(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return personRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
