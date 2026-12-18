package biblioteca;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServicioPrestamosTest {


    @Mock
    private RepositorioLibros repositorio;

    @Mock
    private Notificador notificador;

    @InjectMocks
    private ServicioPrestamos servicio;

    @Test
    @DisplayName("P01: prestar - Caso normal - Prestar un libro disponible")
    void p01_libroDisponible() {
        // Arrange
        when(repositorio.estaDisponible("978-1")).thenReturn(true);

        // Act
        boolean resultado = servicio.prestar("978-1", "ana@ejemplo.com");

        // Assert
        assertTrue(resultado, "El préstamo debe aceptarse");
        verify(repositorio, description("Debe marcar el libro como prestado")).marcarPrestado("978-1");
        verify(notificador, description("Debe avisar a quien lo pide")).enviar(eq("ana@ejemplo.com"), contains("978-1"));
    }

    @Test
    @DisplayName("P02: prestar - Caso de error - Rechazar un libro ya prestado")
    void p02_libroPrestado() {
        // Arrange
        when(repositorio.estaDisponible("978-1")).thenReturn(false);

        // Act
        boolean resultado = servicio.prestar("978-1", "ana@ejemplo.com");

        // Assert
        assertFalse(resultado, "El préstamo debe rechazarse");
        verify(repositorio, never().description("No debe marcar el libro")).marcarPrestado(anyString());
        verifyNoInteractions(notificador);
    }

    @Test
    @DisplayName("P03: prestar - Caso de error - Rechazar un email vacío sin consultar nada")
    void p03_emailVacio() {
        // Arrange
        String email = "";

        // Act
        Executable accion = () -> servicio.prestar("978-1", email);

        // Assert
        assertThrows(IllegalArgumentException.class, accion, "Un email vacío debe rechazarse");
        verifyNoInteractions(repositorio, notificador);
    }

    @Test
    @DisplayName("P04: prestar - Caso de error - Mantener el préstamo aunque falle el aviso")
    void p04_fallaElAviso() {
        // Arrange
        when(repositorio.estaDisponible("978-1")).thenReturn(true);
        doThrow(new RuntimeException("Servidor caído"))
                .when(notificador).enviar(anyString(), anyString());

        // Act
        boolean resultado = servicio.prestar("978-1", "ana@ejemplo.com");

        // Assert
        assertTrue(resultado, "El préstamo debe mantenerse");
        verify(repositorio, description("El libro debe quedar prestado")).marcarPrestado("978-1");
    }
}
