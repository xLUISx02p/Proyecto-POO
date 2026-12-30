package control;

import java.util.ArrayList;
import modelo.Curso;

public class GestorCursos {

    //Atributos
    public  ArrayList<Curso> listaCursos; //declaracion del objeto

    //Metodos
    public GestorCursos() {
        listaCursos= new ArrayList<Curso>(); //Instancia y habilita la lista curso
    }

    public  boolean agregarCurso(Curso datosCurso){
        for (int i=0; i< listaCursos.size();i++){
            Curso elCurso = listaCursos.get(i);
            if (elCurso.getCodigo().equals(datosCurso.getCodigo())){
                return false;
            }
        }
        listaCursos.add(datosCurso);
        return true;
    }

    public Curso buscarCurso(String codigoCurso){
        for (Curso curso : listaCursos) {
            if (curso.getCodigo().equals(codigoCurso)){
                return curso;
            }
        }
        return null; //no encontrado
    }

    public String listarCursosConCreditos(int cantidad){
        String respuesta= "";
        for (Curso curso : listaCursos) {
            if (curso.getCreditos()==cantidad){
                respuesta+= "Codigo "+ curso.getCodigo() + "-"+curso.getNombre()+"\n";
            }
        }
        return respuesta;
    }

    @Override
    public String toString() {
        return "GestorCursos [listaCursos=" + listaCursos + "]";
    }
}
