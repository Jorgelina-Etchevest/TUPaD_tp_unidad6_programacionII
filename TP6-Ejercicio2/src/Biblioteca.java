
import java.util.ArrayList;
import java.util.List;


public class Biblioteca {
    
    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }
    
    public void agregarLibro(String isbn , String titulo, int anioPublicacion, Autor autor){
        Libro nuevo = new Libro(isbn, titulo, anioPublicacion, autor);
        libros.add(nuevo);
    }
    
    public void listarLibros(){
        if (libros.isEmpty()){
            System.out.println("No hay libros en este momento.");
            return;
        }
        for (Libro l : libros){
            l.mostrarInfo();
        }
    }        
        
    public Libro buscarLibroporIsbn(String isbn){
        for (Libro l : libros){
            if(l.getIsbn().equals(isbn)) 
                return l;
        }
        return null;        
    }    
        
    public boolean eliminarLibro(String isbn){
        Libro l = buscarLibroporIsbn(isbn);
        if(l != null){
            libros.remove(l);
            return true;
        }
        return false;
    }    
    
    public int obtenerCantidadLibros(){
        return libros.size();
    }
    
    public List<Libro> filtrarLibrosporAnio(int anio){
        List<Libro> resultado= new ArrayList<>();
        for (Libro l : libros){
            if(l.getAnioPublicacion()== anio) resultado.add(l);
        }
        return resultado;
    }
        
    public void mostrarAutoresDisponibles(){
        System.out.println("Autores en la Biblioteca: ");
        for (Libro l : libros){
            System.out.println(l.getAutor());
        }
    }
    
    }
    
    
    
    

