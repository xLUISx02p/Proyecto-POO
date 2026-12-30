package vista;
import modelo.Asitencia;
import modelo.Curso;
import modelo.TipoAsistencia;

public class DemoObjetos {
    public static void main(String[] args) {
        Curso poo;  // declaracion de una variable

        poo = new Curso(); //instanciacion del objeto

        Curso cdi= new Curso("MA1102","CDI",4);

        Asitencia lAsitencia= new Asitencia(23, 12, 2026, TipoAsistencia.PRESENTE);

        poo.setCreditos(3);

        System.out.println(poo);
        System.out.println(cdi);
        System.out.println(lAsitencia);
    }
}
