

public class TP6Ejercicio3 {

    public static void main(String[] args) {    


        Universidad u = new Universidad("Universidad Del Interior");

        Profesor profesor1 = new Profesor("PR001", "Ana Gomez", "Matematicas");
        Profesor profesor2 = new Profesor("PR002", "Luis Perez", "Programacion");
        Profesor profesor3 = new Profesor("PR003", "Maria Lopez", "Base de Datos");

        Curso c1 = new Curso("C001", "Algebra I");
        Curso c2 = new Curso("C002", "Programacion I");
        Curso c3 = new Curso("C003", "Programacion II");
        Curso c4 = new Curso("C004", "Estructuras de Datos");
        Curso c5 = new Curso("C005", "Calculo");


        u.agregarProfesor(profesor1);
        u.agregarProfesor(profesor2);
        u.agregarProfesor(profesor3);

        u.agregarCurso(c1);
        u.agregarCurso(c2);
        u.agregarCurso(c3);
        u.agregarCurso(c4);
        u.agregarCurso(c5);

      
        u.asignarProfesorACurso("C001", "PR001");
        u.asignarProfesorACurso("C002", "PR002"); 
        u.asignarProfesorACurso("C003", "PR002"); 
        u.asignarProfesorACurso("C004", "PR003"); 
        u.asignarProfesorACurso("C005", "PR001"); 

       
        System.out.println("\n--- LISTADO INICIAL ---");
        u.listarCursos();
        System.out.println();
        u.listarProfesores();

       
        System.out.println("\n--- CAMBIAR PROFESOR. DE MARIA A ANA ---");
        Curso cursoAMover = u.buscarCursoPorCodigo("C004");
        cursoAMover.setProfesor(profesor1); 
        u.listarCursos();
        System.out.println();
        u.listarProfesores();

        
        System.out.println("\n--- REMOVER CURSO C002 (Programacion I) ---");
        u.eliminarCurso("C002"); 
        u.listarCursos();
        System.out.println();
        u.listarProfesores();

        
        System.out.println("\n--- REMOVER PROFESOR PR003 (Maria) ---");
        u.eliminarProfesor("PR003");
        u.listarCursos();
        System.out.println();
        u.listarProfesores();

      
           }
}
        
        
        
        
        
    
    

