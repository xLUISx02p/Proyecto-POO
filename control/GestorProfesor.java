package control;

import java.util.ArrayList;

import modelo.GradoAcademico;
import modelo.Profesor;

public class GestorProfesor {

    // Atributos

    private ArrayList<Profesor> listaProfesores;

    //Metodos

    public GestorProfesor() {
        listaProfesores = new ArrayList<Profesor>();
    }

    public boolean agregarProfesor(Profesor datosProfesor){
        for (int i = 0; i < listaProfesores.size(); i++) {
            Profesor elProfesor = listaProfesores.get(i);
            if (elProfesor.getId() == datosProfesor.getId()){
                return false;
            }        
        }
        listaProfesores.add(datosProfesor);
        return true;
    }

    public Profesor buscarProfesor(int id){
        for (Profesor profesor: listaProfesores){
            if (profesor.getId()==id){
                return profesor;
            }
        }
        return null;
    }

    public String listarProfesoresPorGradoAcademico(GradoAcademico grado){
        String respuesta= "";
        for (Profesor profesor: listaProfesores){
            if (profesor.getGrado()==grado){
                respuesta+= "Nombre: "+ profesor.getNombre()+"\t\tID: "+ profesor.getId()+"\t\tCorreo: " +profesor.getCorreo()+"\t\tGrado académico: " +profesor.getGrado()+"\n";
            }
        }
        if (respuesta==""){
            return "No se encontraron profesores con ese grado academico";
        }
        return respuesta;
    }
}
