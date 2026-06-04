package com.Kayan.taskmanager.infrastructure.repository;

import com.Kayan.taskmanager.domain.Task;
import com.Kayan.taskmanager.domain.TaskId;
import com.Kayan.taskmanager.domain.TaskRepository;

import java.util.*;

public class InMemoryTaskRepository implements TaskRepository {
    private final Map<TaskId, Task> storege = new HashMap<>();


    @Override
    public Task save(Task task) {
        storege.put(task.getId(), task);
        return task;
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(storege.values());
    }

    @Override
    public Optional<Task> findById(TaskId id) {

        return Optional.ofNullable(storege.get(id));
    }

    @Override
    public void deleteById(TaskId id) {
        storege.remove(id);
    }
}
