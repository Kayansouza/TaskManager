package com.Kayan.taskmanager.application.input;

import java.util.Optional;

public record CreateTaskInput(
        String title,
        Optional<String> description
) {
}