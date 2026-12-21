Implemente TaskService para gerenciar as tarefas.

Utilize TaskRepository para persistência.

Implemente:
1. createTask()
2. findAll()
3. findById()
4. updateTask()
5. completeTask()
6. deleteTask()
7. findByStatus()
8. findByPriority()

Regras:
- Não permitir atualizar uma tarefa inexistente.
- Não permitir concluir uma tarefa inexistente.
- Não permitir excluir uma tarefa inexistente.
- Criar tarefas inicialmente como PENDING.
- Atualizar updatedAt nas alterações.

Utilize injeção de dependência por construtor.

Separe a lógica de negócio da camada Controller.