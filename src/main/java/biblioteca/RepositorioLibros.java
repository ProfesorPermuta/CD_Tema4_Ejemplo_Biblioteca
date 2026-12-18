package biblioteca;

public interface RepositorioLibros {
    boolean estaDisponible(String isbn);

    void marcarPrestado(String isbn);
}
