package com.Kayan.taskmanager.application;

import com.Kayan.taskmanager.application.input.CreateTaskInput;
import com.Kayan.taskmanager.application.output.TaskOutput;
import com.Kayan.taskmanager.domain.Task;
import com.Kayan.taskmanager.domain.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateTaskUseCase {

    TaskRepository repository;

   public CreateTaskUseCase(TaskRepository repository) {
       this.repository = repository;}

    public TaskOutput execute(CreateTaskInput input) {
        var task = new Task(input.title(), input.description());
        var savedTask = repository.save(task);

        return TaskOutput.from(savedTask);
    }
}