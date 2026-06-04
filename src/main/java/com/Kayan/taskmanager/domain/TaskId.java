package com.Kayan.taskmanager.domain;

import org.springframework.util.Assert;

import java.util.UUID;

public record TaskId( UUID id) {
    public TaskId {
        Assert.notNull(id, " Id imutavel");
    }

    public TaskId() {
        this(UUID.randomUUID());
    }
}
