package dev.jadnb.timetracking.persitence.tasks;

import dev.jadnb.timetracking.domain.UUIDGenerator;
import dev.jadnb.timetracking.domain.task.Task;
import dev.jadnb.timetracking.domain.task.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@RequiredArgsConstructor
public class InMemoryTaskRepository implements TaskRepository {

    private final Map<UUID, Task> tasks = new HashMap<>();

    private final UUIDGenerator uuidGenerator;

    @Override
    public synchronized Task create(Task task) {
        if (task.getId() != null) {
            throw new IllegalArgumentException("Task already has id");
        }

        task.setId(uuidGenerator.getUUID());
        tasks.put(task.getId(), task);
        return task;
    }

    @Override
    public synchronized Task update(Task task) {
        if (task.getId() == null) {
            throw new IllegalArgumentException("Task has no id");
        }

        if (!tasks.containsKey(task.getId())) {
            throw new IllegalArgumentException("Task with id %s does not exist".formatted(task.getId()));
        }

        tasks.put(task.getId(), task);
        return task;
    }

    @Override
    public synchronized Optional<Task> findById(UUID id) {
        if (tasks.containsKey(id)) {
            return Optional.of(tasks.get(id));
        } else {
            return Optional.empty();
        }
    }

    @Override
    public synchronized List<Task> findAll() {
        return tasks.values().stream().toList();
    }

    @Override
    public synchronized void delete(UUID uuid) {
        if (uuid == null || !tasks.containsKey(uuid)) {
            throw new IllegalArgumentException("Invalid task " + uuid);
        }

        tasks.remove(uuid);
    }
}
