Implemente TaskController utilizando Spring Web.

Utilize TaskService para executar as operações.

Crie os endpoints:

POST   /api/tasks
GET    /api/tasks
GET    /api/tasks/{id}
PUT    /api/tasks/{id}
PATCH  /api/tasks/{id}/complete
DELETE /api/tasks/{id}

Adicione também filtros opcionais:
- status
- priority

Utilize ResponseEntity quando apropriado.

Aplique @Valid nos DTOs de entrada.

Respeite os códigos HTTP:
- 201 para criação.
- 200 para consultas e atualizações.
- 204 para exclusão.
- 400 para dados inválidos.
- 404 para tarefa inexistente.

Não implemente regras de negócio no Controller.

No seguinte pacote br.com.taskmanager.api.controller, crie a classe TaskController com os endpoints mencionados. Utilize o TaskService para delegar as operações de criação, leitura, atualização, conclusão e exclusão de tarefas. Certifique-se de aplicar validação nos DTOs de entrada e retornar os códigos HTTP apropriados conforme especificado.