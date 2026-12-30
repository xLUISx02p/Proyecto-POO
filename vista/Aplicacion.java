package vista;

//import control.Controlador;
import control.GestorEntradas;
import modelo.GradoAcademico;
import control.Controlador;

public class Aplicacion {
    public static void main(String[] args) {

        GestorEntradas entrada;
        Controlador acceso;

        boolean menu;
        int opcionPrincipal;
        int opcionProfesores;
        int opcionGrado;

        int idProfesor;
        String nombreProfesor;
        String correoProfesor;
        GradoAcademico grado;

        menu=true;
        acceso= new Controlador();
        entrada= new  GestorEntradas();
        grado= GradoAcademico.DOCTORADO;

        System.out.println("-------Bienvenido al gestor de la Academia Horizonte-------");
        System.out.println();
        while (menu) {
            System.out.println("-------Menu principal-------");
            System.out.println();
            System.out.println("1 Para trabajar con cursos");
            System.out.println("2 Para trabajar con estudiantes");
            System.out.println("3 Para trabajar con profesores");
            System.out.println("0 Para cerrar el programa");
            System.out.println();

            opcionPrincipal= entrada.pedirEntero("Introduce el numero de opcion que deseas usar: ");

            switch (opcionPrincipal) {

                case 0:
                    System.out.println("Adios");
                    menu=false;
                    break;

                case 1:
                    System.out.println("p");
                case 2:
                    System.out.println("Hola");
                    break;
                case 3:
                    System.out.println();
                    while (menu) { 
                    System.out.println("-------Estas en el gestor de profesores-------");
                    System.out.println();
                    System.out.println("1 Para agregar un profesor");
                    System.out.println("2 Para buscar un profesor");
                    System.out.println("3 Para listar los profesores");
                    System.out.println("0 Para salir del gestor de profesores");
                    System.out.println();
                    opcionProfesores= entrada.pedirEntero("Introduce el numero de opcion que deseas usar: ");
                    System.out.println();
                    switch (opcionProfesores) {
                        case 0:
                            menu=false;
                            break;
                        case 1:
                            nombreProfesor= entrada.pedirTexto("Introduce el nombre del profesor: ");
                            System.out.println();
                            idProfesor= entrada.pedirEntero("Introduce el ID del profesor: ");
                            System.out.println();
                            correoProfesor= entrada.pedirTexto("Introduce el correo del profesor: ");
                            System.out.println();
                            System.out.println("1 para licenciatura");
                            System.out.println("2 para maestria");
                            System.out.println("3 para doctorado");
                            System.out.println();
                            opcionGrado= entrada.pedirEntero("Introduce el numero de opcion que deseas usar: ");
                            switch (opcionGrado) {
                                case 1:
                                    grado= GradoAcademico.LICENCIATURA;
                                    break;
                                case 2:
                                    grado= GradoAcademico.MAESTRIA;
                                    break;
                                case 3:
                                    grado= GradoAcademico.DOCTORADO;
                                    break;
                                default:
                                    System.out.println("Entrada no valida");
                                    break;
                            }
                            if (acceso.agregarProfesor(idProfesor, nombreProfesor, correoProfesor, grado)){
                                System.out.println("Se añadio al profesor correctamente");
                            }
                            else {
                                System.out.println("No se pudo añadir al profesor");
                            }
                            break;
                
                        case 2:
                            System.out.println("K");
                        
                        default:
                            System.out.println("Entrada no valida");
                            break;
                    } 
                    }


                case 4:
                    System.out.println("hola");
                    break;
                default:
                    System.out.println("Entrada no valida");
                    break;
            }
        }
    }
}