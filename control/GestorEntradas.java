package control;
import java.util.Scanner;

public class GestorEntradas {

    //Atributos
    private Scanner sc;


    //Metodos
    public GestorEntradas() {
        sc= new Scanner(System.in);
    }

    public String pedirTexto(String mensaje){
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
        /**Este metodo pide un numero entero, asta que le introduzcan uno no para.
         * El Mensaje es para que el usuario sepa que debe scribir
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
}
