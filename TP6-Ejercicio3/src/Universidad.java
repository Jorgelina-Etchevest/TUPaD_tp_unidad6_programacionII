
import java.util.ArrayList;
import java.util.List;


public class Universidad {
    private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }
    
    public void agregarProfesor(Profesor profesor){
        profesores.add(profesor);
    }
    
    public void agregarCurso(Curso curso){
        cursos.add(curso);
    }
    
    public Profesor buscarProfesorPorId (String id){
        for(Profesor p : profesores)
            if(p.getId().equals(id)) return p;
        return null;
    }
    
    public Curso buscarCursoPorCodigo(String codigo){
        for(Curso c : cursos)
            if(c.getCodigo().equals(codigo)) return c;
        return null;
    }
    
    public void asignarProfesorACurso(String codigoCurso, String idProfesor){
        Curso curso = buscarCursoPorCodigo(codigoCurso);
        Profesor profesor = buscarProfesorPorId(idProfesor);
        
         if (curso != null && profesor != null) {
             curso.setProfesor(profesor);
             System.out.println("Profesor: " + profesor.getNombre() + "ha sido asignado/a a " + curso.getNombre());
         }
    }
    
    public void listarProfesores(){
        for (Profesor p: profesores)p.mostrarInfo();
    }
     
   public void listarCursos(){
       for(Curso c: cursos) c.mostrarInfo();
   } 
    public void eliminarCurso(String codigo){
        Curso curso = buscarCursoPorCodigo(codigo);
        if(curso !=null){
            if(curso.getProfesor()!=null) curso.getProfesor().eliminarCurso(curso);
            cursos.remove(curso);
        }
    }
            
    public void eliminarProfesor(String id){
        Profesor profesor = buscarProfesorPorId(id);
        if (profesor != null){
            for (Curso c: new ArrayList<>(profesor.getCursos())){
                c.setProfesor(null);
            }
        }
        profesores.remove(profesor);
    }        
            
            
            
}
