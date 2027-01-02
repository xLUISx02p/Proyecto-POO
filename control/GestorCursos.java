package control;

import java.util.ArrayList;
import modelo.Curso;

public class GestorCursos {
    private ArrayList<Curso> listaCursos; 

    public GestorCursos() {
        listaCursos = new ArrayList<Curso>(); 
    }

    public boolean agregarCurso(Curso datosCurso) {
        for (int i = 0; i < listaCursos.size(); i++) {
            Curso elCurso = listaCursos.get(i);
            if (elCurso.getCodigo().equals(datosCurso.getCodigo())) {
                return false;
            }
        }
        listaCursos.add(datosCurso);
        return true;
    }
    /*metodo para buscar un curso por el codigo
    entradas: codigoCurso(String)
    salidas:curso encontrado */
    public Curso buscarCurso(String codigoCurso) {
        for (Curso curso : listaCursos) {
            if (curso.getCodigo().equals(codigoCurso)) {
                return curso;
            }
        }
        return null;
    }
    /*metodo para modificar el nombre de un curso por otro nombre por medio del codigo del curso
    entradas:nuevoNombre(String),codigoCurso(String)
    salidas:true, false ,  nombre cambiado 
    
    */
    public boolean modificarNombreCurso(String nuevoNombre, String codigoCurso) {
        Curso curso = buscarCurso(codigoCurso);
        if (curso != null) {
            curso.setNombre(nuevoNombre);
            return true;
        }
        return false;
    }
    /*
    Este metodo funciona para modificar los creditos de un curso por medio del codigo del curso, se utiliza un setter para asignarle
    el nuevo valor de los nuevos creditos
    entradas: nuevosCreditos(int), codigoCurso(String)
    salidas: true, false 
    */
    public boolean modificarCreditosCurso(int nuevosCreditos, String codigoCurso) {
        Curso curso = buscarCurso(codigoCurso);
        if (curso != null) {
            curso.setCreditos(nuevosCreditos);
            return true;
        }
        return false;
    }
    /*
    este metodo funciona para eliminar el curso por medio del codigo del curso
    entradas:codigoCurso(String)
    salidas:true o false, se remueve desde la lista de los cursos el curso elegido
    */
    public boolean eliminarCurso(String codigoCurso) {
        Curso curso = buscarCurso(codigoCurso);
        if (curso != null) {
            listaCursos.remove(curso);
            return true;
        }
        return false;
    }
    /*
    metodo para buscar curso por texto no importa si es mayuscula o minuscula
    entradas: texto(String)
    salidas: si el nombre del curso es igual getNombre() al texto entonces se retorna el curso, caso contrario
    se retorna null
    */
    public Curso buscarCursos(String texto){
        for (Curso curso : listaCursos) {
            if (curso.getNombre().equalsIgnoreCase(texto)) {
                return curso;
            }
        }
        return null; 
    }
    
    /*
    Metodo para listar cursos por creditos que sean mayor al minimo y menor al mayor 
    entradas:menor(int),mayor(int)
    salidas: getCodigo:codigo del curso, getNombre:nombre del curso 
    */
    public String listarCursosConCreditos(int menor, int mayor) {
        String respuesta = "";
        for (Curso curso : listaCursos) {
            if (curso.getCreditos() >= menor && curso.getCreditos() <= mayor) {
                respuesta += "Codigo " + curso.getCodigo() + "-" + curso.getNombre() + "\n";
            }
        }
        return respuesta;
    }

    public String listarCursosConCreditos(int cantidad) {
        String respuesta = "";
        for (Curso curso : listaCursos) {
            if (curso.getCreditos() == cantidad) {
                respuesta += "Codigo " + curso.getCodigo() + "-" + curso.getNombre() + "\n";
            }
        }
        return respuesta;
    }

    @Override
    public String toString() {
        return "GestorCursos [listaCursos=" + listaCursos + "]";
    }
}
