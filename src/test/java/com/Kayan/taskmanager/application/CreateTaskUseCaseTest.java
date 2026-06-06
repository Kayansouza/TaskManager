package com.Kayan.taskmanager.application;

import com.Kayan.taskmanager.application.input.CreateTaskInput;
import com.Kayan.taskmanager.application.output.TaskOutput;
import com.Kayan.taskmanager.domain.Task;
import com.Kayan.taskmanager.domain.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateTaskUseCaseTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private CreateTaskUseCase useCase;

    @Test
    void should_create_task_successfully() {
        var input = new CreateTaskInput(
                "Estudar java",
                Optional.of("Finalizar o módulo de Records")
        );

        when(repository.save(any(Task.class))).thenAnswer(invocation -> {
            Task taskToSave = invocation.getArgument(0);
            // Simulate database generating an ID
            return taskToSave; 
        });

        TaskOutput output = useCase.execute(input);

        assertNotNull(output);
        assertEquals("Estudar java", output.title());
        assertEquals(Optional.of("Finalizar o módulo de Records"), output.description());

        verify(repository, times(1)).save(any(Task.class));
    }
}