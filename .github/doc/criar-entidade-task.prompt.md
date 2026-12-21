Crie uma entidade JPA chamada Task para representar
uma tarefa no sistema.

Requisitos:
- UUID como identificador.
- title obrigatório, máximo 120 caracteres.
- description opcional.
- status utilizando enum TaskStatus.
- priority utilizando enum TaskPriority.
- dueDate opcional.
- createdAt.
- updatedAt.

Utilize Jakarta Persistence.
Configure as colunas corretamente.
Implemente construtores e métodos necessários.

Não utilize lógica de negócio dentro da entidade
que pertença ao Service.

crie no seguinte pacote: br.com.taskmanager.domain.entity