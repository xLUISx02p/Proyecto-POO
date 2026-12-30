package control;

import modelo.Curso;

public class Controlador {
    
    //atributos

    private GestorCursos cursos; //representa la relacion

    //Metodos

    public Controlador() {
        cursos= new GestorCursos(); 
    }    

    public boolean agregar(String codigo, String nombre, int creditos){
        Curso nuevo= new  Curso(codigo, nombre, creditos);
        return cursos.agregarCurso(nuevo);
    }

    public Curso busca(String codigoCurso){
        return cursos.buscarCurso(codigoCurso);
    }

    public  String listarCursosConCreditos(int cantidad){
        return cursos.listarCursosConCreditos(cantidad);
    }

    public String mostrarCursos(){
        return cursos.toString();
    }
}
