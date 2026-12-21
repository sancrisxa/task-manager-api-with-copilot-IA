package br.com.taskmanager.api.repository;

import br.com.taskmanager.api.domain.entity.Task;
import br.com.taskmanager.api.domain.enums.TaskPriority;
import br.com.taskmanager.api.domain.enums.TaskStatus;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);

    List<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority);
}
