package vista;

import control.Controlador;

public class Aplicacion {
    public static void main(String[] args) {
        Controlador acceso= new Controlador();

        acceso.agregar("IC2101", "POO", 3);
        acceso.agregar("IC2001", "ED", 4);
        acceso.agregar("MA1102", "CDI", 4);
        
        acceso.agregar("MA1102", "CDI", 4);

        System.out.println(acceso.busca("IC2001"));
        System.out.println(acceso.busca("IC2000"));

        System.out.println(acceso.listarCursosConCreditos(4));

        System.out.println(acceso.mostrarCursos());
    }
}
