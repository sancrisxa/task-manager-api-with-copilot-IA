Crie uma exceção TaskNotFoundException.

Ela deve estender RuntimeException e receber
uma mensagem personalizada.

Depois crie GlobalExceptionHandler utilizando
@RestControllerAdvice.

Trate:
- TaskNotFoundException retornando HTTP 404.
- MethodArgumentNotValidException retornando HTTP 400.
- Exceções inesperadas retornando HTTP 500.

Utilize um padrão de resposta JSON consistente.
Não exponha stack traces ao cliente.