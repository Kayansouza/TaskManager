package com.Kayan.taskmanager.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public abstract class TaskRepositoryTest {

    private TaskRepository repository;

    protected abstract TaskRepository createRepository();

    @BeforeEach
    void setUp() {
        repository = createRepository();
    }

    @Test
    void should_save_and_retrieve_task_by_id() {
        var task = new Task(new TaskId(), "Passar na padaria", Optional.empty());

        var saved = repository.save(task);
        Optional<Task> result = repository.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Passar na padaria");
        assertThat(result.get().getDescription()).isEqualTo(task.getDescription());
        assertThat(result.get().getStatus()).isEqualTo(task.getStatus());
    }

    @Test
    void should_find_all_tasks() {
        var task1 = new Task(new TaskId(), "Arrumar a cama", Optional.of("Dobrar lençol"));
        var task2 = new Task(new TaskId(), "Lavar louça", Optional.empty());

        repository.save(task1);
        repository.save(task2);

        List<Task> tasks = repository.findAll();

        assertThat(tasks).hasSize(2);
        assertThat(tasks)
                .extracting(Task::getId)
                .containsExactlyInAnyOrder(task1.getId(), task2.getId());
    }

    @Test
    void should_delete_task_by_id() {
        var task = repository.save(new Task(new TaskId(), "Lavar louça", Optional.empty()));
        var taskId = task.getId();

        repository.deleteById(taskId);

        Optional<Task> result = repository.findById(taskId);

        assertThat(result).isEmpty();
    }

    @Test
    void should_return_empty_when_searching_non_existent_task() {
        var nonExistentId = new TaskId();

        Optional<Task> result = repository.findById(nonExistentId);

        assertThat(result).isEmpty();
    }

    @Test
    void should_update_task_status_successfully() {
        var task = repository.save(new Task(new TaskId(), "Fazer exercícios", Optional.empty()));

        task.setDescription(Optional.of("30 minutos de corrida"));
        task.setStatus(TaskStatus.IN_PROGRESS);

        repository.save(task);

        Optional<Task> result = repository.findById(task.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getDescription()).isEqualTo(Optional.of("30 minutos de corrida"));
        assertThat(result.get().getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);
    }
}