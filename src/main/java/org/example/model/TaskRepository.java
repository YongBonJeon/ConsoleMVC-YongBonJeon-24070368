package org.example.model;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Task save(String title);
    List<Task> findAll();
    Optional<Task> findById(int id);
    boolean complete(int id);
    boolean delete(int id);
}
