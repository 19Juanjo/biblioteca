import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    private ArrayList<Libro> libros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
        prestamos = new ArrayList<>();
    }

    public void registrarLibro(Libro libro) {
        libros.add(libro);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void prestarLibro(String codigoLibro, String idUsuario) {
        Libro libro = buscarLibro(codigoLibro);
        Usuario usuario = buscarUsuario(idUsuario);

        if (libro != null && usuario != null) {
            if (libro.isDisponible() && usuario.puedePrestar()) {
                libro.marcarPrestamo();
                usuario.agregarPrestamo(libro);

                Scanner sc = new Scanner(System.in);
                LocalDate inicio = LocalDate.now(); 
                System.out.println("Ingrese la fecha límite (yyyy-MM-dd): ");
                LocalDate limite = LocalDate.parse(sc.nextLine());

                Prestamo prestamo = new Prestamo(libro, usuario, inicio, limite);
                prestamos.add(prestamo);

                System.out.println("Prestamo realizado con exito, la fecha límite: " + limite);
                sc.close();

            } else {
                System.out.println(" No se puede prestar el libro no disponible y/o usuario ya tiene en prestamo 3 libros.");
            }
        } else {
            System.out.println("Libro o usuario no encontrado.");
        }
    }

    public void devolverLibro(String codigoLibro, String idUsuario) {
        Prestamo prestamo = buscarPrestamo(codigoLibro, idUsuario);

        if (prestamo != null) {
            Libro libro = prestamo.getLibro();
            Usuario usuario = prestamo.getUsuario();

            libro.marcarDisponible();
            usuario.devolverLibro(libro);

            LocalDate hoy = LocalDate.now();
            if (hoy.isAfter(prestamo.getFechaLimite())) {
                long diasRetraso = ChronoUnit.DAYS.between(prestamo.getFechaLimite(), hoy);
                long multa = diasRetraso * 500;
                System.out.println("El libro fue devuelto con " + diasRetraso + " días de retraso. Multa de: $" + multa);
            } else {
                System.out.println("Libro devuelto a tiempo.");
            }

            prestamos.remove(prestamo);
        } else {
            System.out.println(" No se encontró ese préstamo.");
        }
    }

    public void mostrarLibrosDisponibles() {
        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                libro.mostrarDatos();
            }
        }
    }

    public void mostrarUsuarios() {
        for (Usuario usuario : usuarios) {
            usuario.mostrarDatos();
        }
    }

    public void mostrarHistorialPrestamos() {
        for (Prestamo prestamo : prestamos) {
            prestamo.mostrarPrestamo();
        }
    }

    private Libro buscarLibro(String codigo) {
        for (Libro libro : libros) {
            if (libro.getCodigo().equals(codigo))
                return libro;
        }
        return null;
    }

    private Usuario buscarUsuario(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getIdUsuario().equals(id))
                return usuario;
        }
        return null;
    }

    private Prestamo buscarPrestamo(String codigoLibro, String idUsuario) {
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getLibro().getCodigo().equals(codigoLibro) &&
                    prestamo.getUsuario().getIdUsuario().equals(idUsuario)) {
                return prestamo;
            }
        }
        return null;
    }
}
