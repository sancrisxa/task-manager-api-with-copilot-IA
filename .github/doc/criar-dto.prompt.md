Crie os DTOs para a API de gerenciamento de tarefas.

CreateTaskRequest:
- title obrigatório.
- description opcional.
- priority obrigatória.
- dueDate opcional.

UpdateTaskRequest:
- title.
- description.
- priority.
- dueDate.

TaskResponse:
- id.
- title.
- description.
- status.
- priority.
- dueDate.
- createdAt.
- updatedAt.

Utilize Java Records quando apropriado.

Adicione validações Jakarta Bean Validation
nos DTOs de entrada.