import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private String IdUsuario;
    private ArrayList<Libro> LibroPrestado;

    public Usuario(String nombre, String IdUsuario){
        this.nombre = nombre;
        this.IdUsuario = IdUsuario;
        this.LibroPrestado = new ArrayList<>();
    }
    public void mostrarDatos(){
        System.out.print("Nombre: " + this.nombre);
        System.out.print("Id_Usuario: " + this.IdUsuario);
        System.out.print("codigo: " + this.LibroPrestado.size());
    }
    public void agregarPrestamo(Libro libro){
        if(LibroPrestado.size() < 3){
            LibroPrestado.add(libro);
        }else{
            System.out.print("El Usuario tiene el limite de prestamos de libros");
        }
    }
    public void devolverLibro(Libro libro){
        LibroPrestado.remove(libro);
    }
    public boolean puedePrestar() {
        return LibroPrestado.size() < 3;
    }

    public String getIdUsuario() {
        return IdUsuario;
    }
}
