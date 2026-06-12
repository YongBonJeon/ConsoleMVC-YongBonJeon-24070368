package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryTaskRepository implements TaskRepository {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    @Override
    public Task save(String title) {
        Task task = new Task(nextId++, title);
        tasks.add(task);
        return task;
    }

    @Override
    public List<Task> findAll() {
        return List.copyOf(tasks);
    }

    @Override
    public Optional<Task> findById(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst();
    }

    @Override
    public boolean complete(int id) {
        return findById(id).map(t -> { t.setDone(true); return true; }).orElse(false);
    }

    @Override
    public boolean delete(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }
}
