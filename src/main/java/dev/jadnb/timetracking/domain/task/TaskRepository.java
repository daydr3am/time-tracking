package dev.jadnb.timetracking.domain.task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository {
    Task create(Task task);
    Task update(Task task);
    Optional<Task> findById(UUID id);
    List<Task> findAll();
    void delete(UUID id);
}
