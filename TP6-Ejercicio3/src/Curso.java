
public class Curso {
   private String codigo;
   private String nombre;
   private Profesor profesor;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }
   
   public void setProfesor(Profesor profesor){
       if(this.profesor != null){
           this.profesor.eliminarCurso(this);
       }
       this.profesor = profesor;
       if (profesor != null && !profesor.getCursos().contains(this)) {
           profesor.agregarCurso(this);
       }
       
    }
   
   
   
   public void mostrarInfo(){
       String prof = (profesor != null )? profesor.getNombre(): "Sin asignar";
       System.out.println("Curso: " + nombre + ".Codigo: " + codigo + ". Profesor: " + prof );
   }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }
   
   
}
