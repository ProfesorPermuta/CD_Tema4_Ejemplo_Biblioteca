# Tema 4 · Préstamos de una biblioteca

## Enunciado

```mermaid
classDiagram
    class ServicioPrestamos {
        -repositorio: RepositorioLibros
        -notificador: Notificador
        +prestar(isbn: String, email: String): boolean
    }
    class RepositorioLibros {
        <<interface>>
        +estaDisponible(isbn: String): boolean
        +marcarPrestado(isbn: String): void
    }
    class Notificador {
        <<interface>>
        +enviar(destinatario: String, mensaje: String): void
    }
    RepositorioLibros --o ServicioPrestamos
    Notificador --o ServicioPrestamos
```

`prestar`:

- Si el email es `null` o está vacío, lanza `IllegalArgumentException` sin consultar nada.
- Si el libro no está disponible, devuelve `false`.
- Si está disponible, lo marca como prestado, envía un aviso que incluya el ISBN y devuelve `true`.
- Si el envío del aviso falla, el préstamo **se mantiene**.

No programes ninguna implementación de las interfaces: usa mocks.

## Qué se pide:

1. **Diseña** las pruebas por escrito con la plantilla: casos normales, valores límite y casos de error.
2. **Programa** la clase y sus tests con JUnit 5, siguiendo el formato AAA.
3. Pon `@DisplayName` en cada test y una **descripción** en cada assert.
4. **Ejecuta con cobertura** y revisa qué líneas y ramas quedan sin probar.

## Solución

- `diseno.md`: diseño escrito de las pruebas.
- `src/`: código y tests.

Intenta resolverlo antes de mirarla. Para ejecutar las pruebas (JDK 17 o superior):

```bash
mvn test
```
