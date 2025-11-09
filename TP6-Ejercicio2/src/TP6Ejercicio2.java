
import java.util.List;


public class TP6Ejercicio2 {

  
    public static void main(String[] args) {
       Biblioteca biblioteca = new Biblioteca("Biblioteca Cordoba");
       
       Autor autor1 = new Autor("A001", "Pedro Gomez", "Argentino");
       Autor autor2 = new Autor("A002", "Maria Castana", "Chilena");
       Autor autor3 = new Autor("A003", "Sofia Garcia", "Paraguaya");
       
       biblioteca.agregarLibro("L001", "El tren de las 100 millas", 1980, autor3);
       biblioteca.agregarLibro("L002", "El cielo y tu nombre", 1986, autor3);
       biblioteca.agregarLibro("L003", "La llave de la fortuna", 1990, autor2);
       biblioteca.agregarLibro("L004", "Tus ojos", 2000, autor1);
       biblioteca.agregarLibro("L005", "El mejor amigo del hombre", 1986, autor2);
       
        System.out.println("----------LISTAR TODOS LOS LIBROS-----------");
        biblioteca.listarLibros();
        
        System.out.println("-------------BUSCAR LIBRO POR ISBN-------------");
        Libro buscado = biblioteca.buscarLibroporIsbn("L004");
        if (buscado != null) buscado.mostrarInfo();    
        
        System.out.println("---------LIBROS DE UN ANIO ESPECIFICO-------");
        List<Libro> filtrados = biblioteca.filtrarLibrosporAnio(1986);
        for(Libro l: filtrados) l.mostrarInfo();
        
        System.out.println("-------ELIMINAR UN LIBRO--------");
        biblioteca.eliminarLibro("L005");
        biblioteca.listarLibros();
        
        System.out.println("Cantidad total de libros: " + biblioteca.obtenerCantidadLibros());
        
        System.out.println("-----------AUTORES DISPONIBLES-----------");
        biblioteca.mostrarAutoresDisponibles();
    }
    
    
    
}
