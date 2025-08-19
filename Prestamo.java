import java.time.LocalDate;

public class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private LocalDate fechaInicio;
    private LocalDate fechaLimite;

    public Prestamo(Libro libro, Usuario usuario, LocalDate fechaInicio, LocalDate fechaLimite) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaInicio = fechaInicio;
        this.fechaLimite = fechaLimite;
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public void mostrarPrestamo() {
        System.out.print("Libro: " + libro.getCodigo());
        System.out.print("Usuario: " + usuario.getIdUsuario());
        System.out.print("Fecha inicio: " + fechaInicio);
        System.out.print("Fecha límite: " + fechaLimite); 
    }
}
