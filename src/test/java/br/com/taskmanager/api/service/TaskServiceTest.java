package br.com.taskmanager.api.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import br.com.taskmanager.api.domain.entity.Task;
import br.com.taskmanager.api.domain.enums.TaskPriority;
import br.com.taskmanager.api.domain.enums.TaskStatus;
import br.com.taskmanager.api.dto.request.CreateTaskRequest;
import br.com.taskmanager.api.dto.request.UpdateTaskRequest;
import br.com.taskmanager.api.dto.response.TaskResponse;
import br.com.taskmanager.api.exception.TaskNotFoundException;
import br.com.taskmanager.api.repository.TaskRepository;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void createTaskShouldSaveTaskAsPendingAndReturnResponse() throws ReflectiveOperationException {
        UUID id = UUID.randomUUID();
        CreateTaskRequest request = new CreateTaskRequest(
                "Prepare report",
                "Quarterly report",
                TaskPriority.HIGH,
                LocalDate.of(2027, 1, 15)
        );
        Task savedTask = task("Prepare report", "Quarterly report", TaskStatus.PENDING,
                TaskPriority.HIGH, LocalDate.of(2027, 1, 15), id);
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        TaskResponse response = taskService.createTask(request);

        ArgumentCaptor<Task> taskCaptor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepository).save(taskCaptor.capture());
        assertThat(taskCaptor.getValue().getTitle()).isEqualTo("Prepare report");
        assertThat(taskCaptor.getValue().getDescription()).isEqualTo("Quarterly report");
        assertThat(taskCaptor.getValue().getPriority()).isEqualTo(TaskPriority.HIGH);
        assertThat(taskCaptor.getValue().getDueDate()).isEqualTo(LocalDate.of(2027, 1, 15));
        assertThat(taskCaptor.getValue().getStatus()).isEqualTo(TaskStatus.PENDING);
        assertThat(response.id()).isEqualTo(id);
        assertThat(response.status()).isEqualTo(TaskStatus.PENDING);
    }

    @Test
    void findAllShouldReturnAllTasks() throws ReflectiveOperationException {
        Task first = task("First", null, TaskStatus.PENDING, TaskPriority.LOW, null, UUID.randomUUID());
        Task second = task("Second", null, TaskStatus.IN_PROGRESS, TaskPriority.HIGH, null, UUID.randomUUID());
        when(taskRepository.findAll()).thenReturn(List.of(first, second));

        List<TaskResponse> result = taskService.findAll();

        assertThat(result).hasSize(2)
                .extracting(TaskResponse::title)
                .containsExactly("First", "Second");
        verify(taskRepository).findAll();
    }

    @Test
    void findByIdShouldReturnTask() throws ReflectiveOperationException {
        UUID id = UUID.randomUUID();
        Task task = task("Find me", null, TaskStatus.PENDING, TaskPriority.MEDIUM, null, id);
        when(taskRepository.findById(id)).thenReturn(Optional.of(task));

        TaskResponse response = taskService.findById(id);

        assertThat(response.id()).isEqualTo(id);
        assertThat(response.title()).isEqualTo("Find me");
        verify(taskRepository).findById(id);
    }

    @Test
    void findByIdShouldThrowWhenTaskDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(taskRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.findById(id))
                .isInstanceOf(TaskNotFoundException.class)
                .hasMessage("Task not found with id: " + id);
    }

    @Test
    void updateTaskShouldUpdateTaskFields() throws ReflectiveOperationException {
        UUID id = UUID.randomUUID();
        Task task = task("Old title", "Old description", TaskStatus.IN_PROGRESS,
                TaskPriority.LOW, null, id);
        UpdateTaskRequest request = new UpdateTaskRequest(
                "New title",
                "New description",
                TaskPriority.HIGH,
                LocalDate.of(2027, 2, 1)
        );
        when(taskRepository.findById(id)).thenReturn(Optional.of(task));
        when(taskRepository.saveAndFlush(task)).thenReturn(task);

        TaskResponse response = taskService.updateTask(id, request);

        assertThat(response.title()).isEqualTo("New title");
        assertThat(response.description()).isEqualTo("New description");
        assertThat(response.priority()).isEqualTo(TaskPriority.HIGH);
        assertThat(response.dueDate()).isEqualTo(LocalDate.of(2027, 2, 1));
        assertThat(response.status()).isEqualTo(TaskStatus.IN_PROGRESS);
        verify(taskRepository).saveAndFlush(task);
    }

    @Test
    void updateTaskShouldThrowWhenTaskDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(taskRepository.findById(id)).thenReturn(Optional.empty());
        UpdateTaskRequest request = new UpdateTaskRequest("Title", null, TaskPriority.LOW, null);

        assertThatThrownBy(() -> taskService.updateTask(id, request))
                .isInstanceOf(TaskNotFoundException.class);

        verify(taskRepository).findById(id);
    }

    @Test
    void completeTaskShouldMarkTaskAsCompleted() throws ReflectiveOperationException {
        UUID id = UUID.randomUUID();
        Task task = task("Complete me", null, TaskStatus.PENDING, TaskPriority.MEDIUM, null, id);
        when(taskRepository.findById(id)).thenReturn(Optional.of(task));
        when(taskRepository.saveAndFlush(task)).thenReturn(task);

        TaskResponse response = taskService.completeTask(id);

        assertThat(response.status()).isEqualTo(TaskStatus.COMPLETED);
        verify(taskRepository).saveAndFlush(task);
    }

    @Test
    void completeTaskShouldThrowWhenTaskDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(taskRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.completeTask(id))
                .isInstanceOf(TaskNotFoundException.class);

        verify(taskRepository).findById(id);
    }

    @Test
    void deleteTaskShouldDeleteExistingTask() throws ReflectiveOperationException {
        UUID id = UUID.randomUUID();
        Task task = task("Delete me", null, TaskStatus.PENDING, TaskPriority.LOW, null, id);
        when(taskRepository.findById(id)).thenReturn(Optional.of(task));

        taskService.deleteTask(id);

        verify(taskRepository).delete(task);
    }

    @Test
    void deleteTaskShouldThrowWhenTaskDoesNotExist() {
        UUID id = UUID.randomUUID();
        when(taskRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.deleteTask(id))
                .isInstanceOf(TaskNotFoundException.class);

        verify(taskRepository).findById(id);
    }

    @Test
    void findByStatusShouldReturnTasksWithRequestedStatus() throws ReflectiveOperationException {
        Task task = task("Pending task", null, TaskStatus.PENDING, TaskPriority.LOW, null, UUID.randomUUID());
        when(taskRepository.findByStatus(TaskStatus.PENDING)).thenReturn(List.of(task));

        List<TaskResponse> result = taskService.findByStatus(TaskStatus.PENDING);

        assertThat(result).singleElement()
                .satisfies(response -> {
                    assertThat(response.title()).isEqualTo("Pending task");
                    assertThat(response.status()).isEqualTo(TaskStatus.PENDING);
                });
        verify(taskRepository).findByStatus(TaskStatus.PENDING);
    }

    private static Task task(
            String title,
            String description,
            TaskStatus status,
            TaskPriority priority,
            LocalDate dueDate,
            UUID id
    ) throws ReflectiveOperationException {
        Task task = new Task(title, description, status, priority, dueDate);
        setField(task, "id", id);
        setField(task, "createdAt", LocalDateTime.of(2026, 12, 21, 12, 0));
        setField(task, "updatedAt", LocalDateTime.of(2026, 12, 21, 12, 0));
        return task;
    }

    private static void setField(Task task, String fieldName, Object value) throws ReflectiveOperationException {
        Field field = Task.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(task, value);
    }
}
