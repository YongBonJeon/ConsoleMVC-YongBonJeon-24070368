package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryTaskRepositoryTest {
    private InMemoryTaskRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryTaskRepository();
    }

    @Test
    void save_shouldCreateTaskWithIncrementingId() {
        Task t1 = repository.save("첫번째");
        Task t2 = repository.save("두번째");

        assertEquals(1, t1.getId());
        assertEquals(2, t2.getId());
        assertFalse(t1.isDone());
    }

    @Test
    void findAll_shouldReturnAllSavedTasks() {
        repository.save("A");
        repository.save("B");

        List<Task> tasks = repository.findAll();
        assertEquals(2, tasks.size());
    }

    @Test
    void complete_shouldMarkTaskDone() {
        repository.save("할일");
        boolean result = repository.complete(1);

        assertTrue(result);
        assertTrue(repository.findById(1).get().isDone());
    }

    @Test
    void complete_shouldReturnFalseForUnknownId() {
        assertFalse(repository.complete(999));
    }

    @Test
    void delete_shouldRemoveTask() {
        repository.save("지울것");
        boolean result = repository.delete(1);

        assertTrue(result);
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void delete_shouldReturnFalseForUnknownId() {
        assertFalse(repository.delete(999));
    }
}
