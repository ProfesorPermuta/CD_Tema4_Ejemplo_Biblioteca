package biblioteca;

public class ServicioPrestamos {
    private final RepositorioLibros repositorio;
    private final Notificador notificador;

    public ServicioPrestamos(RepositorioLibros repositorio, Notificador notificador) {
        this.repositorio = repositorio;
        this.notificador = notificador;
    }

    public boolean prestar(String isbn, String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("El email es obligatorio");
        }
        if (!repositorio.estaDisponible(isbn)) {
            return false;
        }
        repositorio.marcarPrestado(isbn);
        try {
            notificador.enviar(email, "Préstamo confirmado: " + isbn);
        } catch (RuntimeException e) {
            // El préstamo ya está registrado: un fallo del aviso no lo anula
            System.err.println("No se pudo avisar: " + e.getMessage());
        }
        return true;
    }
}
