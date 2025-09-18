package dev.jadnb.timetracking.domain.task;

import dev.jadnb.timetracking.domain.task.exceptions.NoTaskFoundException;
import dev.jadnb.timetracking.domain.time.TimeProvider;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TimeProvider timeProvider;

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TimeProvider timeProvider, TaskRepository taskRepository) {
        this.timeProvider = timeProvider;
        this.taskRepository = taskRepository;
    }

    @Override
    public Task startNewTask(final String taskName) {
        final Task newTask = new Task();
        newTask.setName(taskName);
        newTask.setRunning(true);
        newTask.setStartedAt(timeProvider.getCurrentTimestamp());
        return taskRepository.create(newTask);
    }

    @Override
    public Task stopTask(UUID id) {
        final Optional<Task> currentTaskOptional = taskRepository.findById(id);

        if (currentTaskOptional.isEmpty()) {
            throw new NoTaskFoundException(id);
        }

        final Task currentTask = currentTaskOptional.get();

        currentTask.setRunning(false);
        currentTask.setStoppedAt(timeProvider.getCurrentTimestamp());
        return taskRepository.update(currentTask);
    }

    @Override
    public Task getTask(UUID id) {
        return taskRepository.findById(id).orElseThrow(() -> new NoTaskFoundException(id));
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task update(Task task) {
        Optional<Task> byId = taskRepository.findById(task.getId());
        if (byId.isEmpty()) {
            throw new NoTaskFoundException(task.getId());
        }

        Task savedTask = byId.get();
        savedTask.setName(task.getName());
        savedTask.setStoppedAt(task.getStoppedAt());
        savedTask.setStartedAt(task.getStartedAt());

        return taskRepository.update(task);
    }

    @Override
    public void delete(UUID id) {
        taskRepository.delete(id);
    }
}
