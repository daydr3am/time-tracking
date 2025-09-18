package dev.jadnb.timetracking.web.implementation;

import dev.jadnb.timetracking.domain.task.TaskService;
import dev.jadnb.timetracking.web.api.TaskApi;
import dev.jadnb.timetracking.web.model.Status;
import dev.jadnb.timetracking.web.model.Task;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
@Controller
public class TaskApiImpl implements TaskApi {

    private final TaskService taskService;

    @Override
    public ResponseEntity<Task> taskIdGet(UUID id) {
        return ResponseEntity.ok(mapToDTO(taskService.getTask(id)));
    }

    @Override
    public ResponseEntity<Task> taskPost(Task task) {
        if (Objects.isNull(task)) {
            throw new IllegalArgumentException("Please provide a request body!");
        }
        return ResponseEntity.ok(mapToDTO(taskService.startNewTask(task.getName())));
    }

    @Override
    public ResponseEntity<List<Task>> taskGet() {
        return ResponseEntity.ok(
                taskService.getAllTasks().stream()
                        .map(TaskApiImpl::mapToDTO)
                        .toList()
        );
    }

    @Override
    public ResponseEntity<Task> taskIdPut(UUID uuid, Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Please provide a request body!");
        }
        if (task.getId() == null) {
            throw new IllegalArgumentException("path id and task id do not match!");
        }

        task.setId(uuid);
        return ResponseEntity.ok(mapToDTO(taskService.update(mapToDomain(task))));
    }

    @Override
    public ResponseEntity<Task> taskIdStatusPut(UUID id, Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Please provide a request body!");
        }

        if (Boolean.FALSE.equals(status.getRunning())) {
            return ResponseEntity.ok(mapToDTO(taskService.stopTask(id)));
        }

        throw new IllegalArgumentException("Can only stop the current timer.");
    }

    @Override
    public ResponseEntity<Void> taskIdDelete(UUID id) {
        taskService.delete(id);
        return ResponseEntity.ok().build();
    }

    private static Task mapToDTO(dev.jadnb.timetracking.domain.task.Task task) {
        return Task.builder()
                .id(task.getId())
                .name(task.getName())
                .running(task.isRunning())
                .startedAt(task.getStartedAt())
                .stoppedAt(task.getStoppedAt())
                .build();
    }

    private static dev.jadnb.timetracking.domain.task.Task mapToDomain(Task task) {
        return dev.jadnb.timetracking.domain.task.Task.builder()
                .id(task.getId())
                .name(task.getName())
                .running(task.getRunning() != null && task.getRunning())
                .startedAt(task.getStartedAt())
                .stoppedAt(task.getStoppedAt())
                .build();
    }
}
