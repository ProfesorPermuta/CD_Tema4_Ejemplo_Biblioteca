# Diseño de las pruebas: 04-biblioteca

**P01**: prestar - Caso normal - Prestar un libro disponible

**Valores Entrada:**
- Parametros entrada: `isbn = "978-1"`, `email = "ana@ejemplo.com"`
- Estado inicial: el libro está disponible

**Valores salida**
- Retorno esperado: `true`
- Estado final: libro marcado como prestado y aviso enviado
- Excepción lanzada: ninguna

---

**P02**: prestar - Caso de error - Rechazar un libro ya prestado

**Valores Entrada:**
- Parametros entrada: `isbn = "978-1"`, `email = "ana@ejemplo.com"`
- Estado inicial: el libro no está disponible

**Valores salida**
- Retorno esperado: `false`
- Estado final: sin cambios y sin aviso
- Excepción lanzada: ninguna

---

**P03**: prestar - Caso de error - Rechazar un email vacío sin consultar nada

**Valores Entrada:**
- Parametros entrada: `isbn = "978-1"`, `email = ""`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: sin cambios
- Excepción lanzada: `IllegalArgumentException`

---

**P04**: prestar - Caso de error - Mantener el préstamo aunque falle el aviso

**Valores Entrada:**
- Parametros entrada: `isbn = "978-1"`, `email = "ana@ejemplo.com"`
- Estado inicial: el libro está disponible y el notificador falla

**Valores salida**
- Retorno esperado: `true`
- Estado final: libro marcado como prestado
- Excepción lanzada: ninguna
