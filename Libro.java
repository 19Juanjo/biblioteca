public class Libro {
    private String titulo;
    private String autor;
    private String codigo;
    private Boolean disponible;

    public Libro(String titulo, String autor, String codigo){
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponible = true;
    }
    public void mostrarDatos(){
        System.out.print("Titulo: " + this.titulo);
        System.out.print("Autor: " + this.autor);
        System.out.print("codigo: " + this.codigo);
        System.out.print("disponible: " + this.disponible);
    }
    public void marcarDisponible(){
        if(disponible){
            this.disponible = false;
            System.out.print("el libro No esta disponible");
        }else{
            System.out.print("el libro se encuentra en disponible");
        }
    }
    public void marcarPrestamo(){
        if(disponible){
            disponible = false;
            System.out.print("se encuentra en prestamo");
        }
    }
    public boolean isDisponible(){ 
        return disponible; 
    }
    public String getCodigo(){ 
        return codigo; 
    }
}
