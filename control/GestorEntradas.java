package control;
import java.util.Scanner;

import modelo.GradoAcademico;

public class GestorEntradas {

    //Atributos
    private Scanner sc;


    //Metodos
    public GestorEntradas() {
        sc= new Scanner(System.in);
    }

    public String pedirTexto(String mensaje){
        /** Este metodo pide un String cualquiera que tenga al menos un caracater que
         * no sean los espacios.
         * El Mensaje es para que el usuario sepa que debe escribir.
         */
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine();
            if (texto.trim() !="") {
                return texto;
            }
            System.out.println("El texto no puede estar vacio.");
        }
    }


    public int pedirEntero(String mensaje){
        /**Este metodo pide un numero entero, asta que le introduzcan un entero no para.
         * El Mensaje es para que el usuario sepa que debe escribir.
         */ 
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } 
            catch (NumberFormatException e) {
                System.out.println("Entrada no valida: escribe un numero entero.");
            }
        }
    }

    public GradoAcademico pedirGradoAcademico(String mensaje){
        /** Esta funcion pide mediante opciones que el usuario le introdusca
         * un numero para escoger el grado academico
         * El mensaje es para saber para que se va utilizar el dato
         */
        int opcionGrado;
        while (true) {
            System.out.println(mensaje);
            System.out.println();
            System.out.println("1 para licenciatura");
            System.out.println("2 para maestria");
            System.out.println("3 para doctorado");
            System.out.println();
            opcionGrado= pedirEntero("Introduce el numero de opcion que deseas usar: ");
            switch (opcionGrado) {
                case 1:
                    return GradoAcademico.Licenciatura;
                case 2:
                    return GradoAcademico.Maestria;
                case 3:
                    return GradoAcademico.Doctorado;
                default:
                    System.out.println("Entrada no valida");
                    System.out.println();
                    break;
            }
        }
    }
}
