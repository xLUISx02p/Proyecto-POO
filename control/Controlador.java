package control;

import modelo.Curso;
import modelo.GradoAcademico;
import modelo.Profesor;

public class Controlador {
    
    //atributos

    private GestorCursos cursos; 
    private GestorProfesor profesores;
    private GestorEntradas entrada;
    private GestorEstudiante estudiantes;

    //Metodos

    public Controlador() {
        cursos= new GestorCursos(); 
        profesores= new GestorProfesor();
        entrada= new GestorEntradas();
        estudiantes= new GestorEstudiante();
    }    

    //metodos de entradas
    
    public String pedirTexto(String mensaje){
        return entrada.pedirTexto(mensaje);
    }

    public int pedirEntero(String mensaje){
        return entrada.pedirEntero(mensaje);
    }

    public GradoAcademico pedirGradoAcademico(String mensaje){
        return entrada.pedirGradoAcademico(mensaje);
    }

    // Metodos de Cursos

    public boolean agregar(String codigo, String nombre, int creditos){
        Curso nuevo= new  Curso(codigo, nombre, creditos);
        return cursos.agregarCurso(nuevo);
    }

    public Curso buscar(String codigoCurso){
        return cursos.buscarCurso(codigoCurso);
    }

    public  String listarCursosConCreditos(int cantidad){
        return cursos.listarCursosConCreditos(cantidad);
    }
    public boolean modificarNombreCurso(String nuevoNombre, String codigoCurso){
        return cursos.modificarNombreCurso(nuevoNombre,codigoCurso);
    }
    public boolean eliminarCurso(String codigoCurso) {
        return cursos.eliminarCurso(codigoCurso);
    }
    public Curso buscar(String texto){
        return cursos.buscarCursos(texto);
    }
    public String listarCursosConCreditos(int menor, int mayor) {
        return cursos.listarCursosConCreditos(menor,mayor);
    }
    public String mostrarCursos(){
        return cursos.toString();
    }

    //Metodos Profesores

    public boolean agregarProfesor(int id, String nombre, String correo, GradoAcademico grado){
        Profesor nuevoProfesor= new Profesor(id,nombre,correo,grado);
        return profesores.agregarProfesor(nuevoProfesor);
    }

    public Profesor buscarProfesor(int id){
        return profesores.buscarProfesor(id);
    }

    public String listarProfesoresPorGradoAcademico(GradoAcademico grado){
        return profesores.listarProfesoresPorGradoAcademico(grado);
    }

    // metodos de estudiantes

    public boolean agregarEstudiante(int carne, String nombre, String correo) {
        return estudiantes.agregarEstudiante(carne, nombre, correo);
    }

    public String buscarEstudiante(int carne) {
        return estudiantes.buscarEstudiante(carne);
    }

    public String buscarEstudiante(String nombre) {
        return estudiantes.buscarEstudiante(nombre);
    }

    public boolean modificarCorreo(String correo, int carne) {
        return estudiantes.modificarCorreo(correo, carne);
    }

    public boolean eliminarEstudiante(int carne) {
        return estudiantes.eliminarEstudiante(carne);
    }

    public String listarEstudiantes() {
        return estudiantes.listarEstudiantes();
    }

}
