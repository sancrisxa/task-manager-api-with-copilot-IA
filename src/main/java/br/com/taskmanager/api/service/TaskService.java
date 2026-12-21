package br.com.taskmanager.api.service;

import br.com.taskmanager.api.dto.request.CreateTaskRequest;
import br.com.taskmanager.api.dto.request.UpdateTaskRequest;
import br.com.taskmanager.api.dto.response.TaskResponse;
import br.com.taskmanager.api.exception.TaskNotFoundException;
import br.com.taskmanager.api.domain.entity.Task;
import br.com.taskmanager.api.domain.enums.TaskPriority;
import br.com.taskmanager.api.domain.enums.TaskStatus;
import br.com.taskmanager.api.repository.TaskRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponse createTask(CreateTaskRequest request) {
        Task task = new Task(
                request.title(),
                request.description(),
                TaskStatus.PENDING,
                request.priority(),
                request.dueDate()
        );
        return toResponse(taskRepository.save(task));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findAll() {
        return taskRepository.findAll().stream()
                .map(TaskService::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse findById(UUID id) {
        return toResponse(getTask(id));
    }

    public TaskResponse updateTask(UUID id, UpdateTaskRequest request) {
        Task task = getTask(id);
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setPriority(request.priority());
        task.setDueDate(request.dueDate());
        return toResponse(taskRepository.saveAndFlush(task));
    }

    public TaskResponse completeTask(UUID id) {
        Task task = getTask(id);
        task.setStatus(TaskStatus.COMPLETED);
        return toResponse(taskRepository.saveAndFlush(task));
    }

    public void deleteTask(UUID id) {
        taskRepository.delete(getTask(id));
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status).stream()
                .map(TaskService::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findByPriority(TaskPriority priority) {
        return taskRepository.findByPriority(priority).stream()
                .map(TaskService::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> findByStatusAndPriority(TaskStatus status, TaskPriority priority) {
        return taskRepository.findByStatusAndPriority(status, priority).stream()
                .map(TaskService::toResponse)
                .toList();
    }

    private Task getTask(UUID id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    private static TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
