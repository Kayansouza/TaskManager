package com.Kayan.taskmanager.infrastructure.repository;

import com.Kayan.taskmanager.domain.Task;
import com.Kayan.taskmanager.domain.TaskId;
import com.Kayan.taskmanager.domain.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class InMemoryTaskRepositoryTest {

    
    private InMemoryTaskRepository repository;
    
    @BeforeEach
    void setUp() {
        repository = new InMemoryTaskRepository();
    }
    
    @Test
    
    void should_save_and_retrieve_task_by_id() {
        // Rola um salvamento e dps um verificação para ver se os valores estão corretos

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
        assertThat(tasks).extracting(Task::getId).containsExactlyInAnyOrder(task1.getId(), task2.getId());
    }

    @Test
    void should_delete_task_by_id() {
        var task = repository.save(new Task(new TaskId(), "Lavar louça", Optional.empty()));
        var taskId = task.getId();

        repository.deleteById(taskId);
        Optional<Task> result = repository.findById(taskId);

        assertThat(result).isEmpty();
    }
}