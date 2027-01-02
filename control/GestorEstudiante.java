package control;
import java.util.ArrayList;

import modelo.Estudiante;


public class GestorEstudiante {

    private ArrayList<Estudiante> listaEstudiantes;

    public GestorEstudiante() {
        listaEstudiantes = new ArrayList<Estudiante>();
    }

    public boolean agregarEstudiante(int carne, String nombre, String correo) {
        for ( int i = 0; i < listaEstudiantes.size() ; i++) {
            Estudiante elEstudiante = listaEstudiantes.get(i); 
            if (elEstudiante.getCarne() == carne)
                return false;
        } 
        Estudiante nuevo = new Estudiante(carne, nombre, correo);
        listaEstudiantes.add(nuevo);

        if (nuevo.getCorreo() == null) {
            listaEstudiantes.remove(nuevo);
            return false;
        }
        return true;


    }

    public String buscarEstudiante(int carne) {
        for (int i = 0; i < listaEstudiantes.size(); i++) {
            Estudiante elEstudiante = listaEstudiantes.get(i);
            if (elEstudiante.getCarne() == carne)
                return elEstudiante.toString();
        }
        return "Estudiante no encontrado";


    }

    public String buscarEstudiante(String nombre) {
        String resultado = "";
        String textoBuscado = nombre.toLowerCase();

        for (int i = 0; i < listaEstudiantes.size(); i++) {
            Estudiante elEstudiante = listaEstudiantes.get(i);
            if (elEstudiante.getNombre().toLowerCase().contains(textoBuscado)) {
                resultado += elEstudiante.toString() + "\n";
            }
        }
        
        if (resultado.isEmpty()) {
            return "No se encontraron estudiantes con ese nombre";
        }
        return resultado;
        }

    

    public boolean modificarCorreo(String correo, int carne) {
        for (  int i = 0; i < listaEstudiantes.size(); i++) {
            Estudiante elCorreo = listaEstudiantes.get(i);
            if (elCorreo.getCarne() == carne) {
                elCorreo.setCorreo(correo);
                return true;
            }

    }
    return false;
}

    public boolean eliminarEstudiante(int carne) {
        for (int i = 0; i < listaEstudiantes.size(); i++) {
            Estudiante elEstudiante = listaEstudiantes.get(i); 
                if (elEstudiante.getCarne() == carne) {
                    listaEstudiantes.remove(i);
                    return true;
                }
            
        }
        return false;
    }    


    public String listarEstudiantes() {
        if (listaEstudiantes.isEmpty()) {
            return "No hay estudiantes registrados";
        } 

        String alumnos = "";
        for (int i = 0; i < listaEstudiantes.size(); i++) {
            alumnos += listaEstudiantes.get(i).toString() + "\n";
        }
        
        return alumnos;

    }

}
