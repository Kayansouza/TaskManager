package com.Kayan.taskmanager.infrastructure.repository;

import com.Kayan.taskmanager.domain.*;

class InMemoryTaskRepositoryTest extends TaskRepositoryTest {
    private InMemoryTaskRepository repository;

    @Override
    protected TaskRepository createRepository() {
        return new InMemoryTaskRepository();
    }

    }