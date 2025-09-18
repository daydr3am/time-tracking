package dev.jadnb.timetracking.domain.task;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    Task startNewTask(String taskName);
    Task stopTask(UUID id);
    Task getTask(UUID id);
    List<Task> getAllTasks();
    Task update(Task task);
    void delete(UUID id);
}
