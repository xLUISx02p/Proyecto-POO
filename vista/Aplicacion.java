package vista;

import control.GestorEntradas;
import modelo.GradoAcademico;
import modelo.Profesor;
import control.Controlador;

public class Aplicacion {
    public static void main(String[] args) {

        GestorEntradas entrada;
        Controlador acceso;

        boolean menu;
        boolean menuGestores;
        int opcionPrincipal;
        int opcionProfesores;

        int idProfesor;
        String nombreProfesor;
        String correoProfesor;
        GradoAcademico grado;
        Profesor profesor;


        menu=true;
        acceso= new Controlador();
        entrada= new  GestorEntradas();

        acceso.agregarProfesor(1, "Luis", "Luis@gmail", GradoAcademico.Doctorado);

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
                    menuGestores=true;
                    while (menuGestores) { 
                    System.out.println("-------Estas en el gestor de profesores-------");
                    System.out.println();
                    System.out.println("1 Para agregar un profesor");
                    System.out.println("2 Para buscar un profesor");
                    System.out.println("3 Para listar los profesores por grado académico");
                    System.out.println("0 Para salir del gestor de profesores");
                    System.out.println();
                    opcionProfesores= entrada.pedirEntero("Introduce el numero de opcion que deseas usar: ");
                    System.out.println();
                    switch (opcionProfesores) {
                        case 0:
                            menuGestores=false;
                            break;

                        case 1:
                            nombreProfesor= entrada.pedirTexto("Introduce el nombre del profesor: ");
                            System.out.println();
                            idProfesor= entrada.pedirEntero("Introduce el ID del profesor: ");
                            System.out.println();
                            correoProfesor= entrada.pedirTexto("Introduce el correo del profesor: ");
                            System.out.println();
                            grado= entrada.pedirGradoAcademico("Introduce el grado academico del profesor");
                            if (acceso.agregarProfesor(idProfesor, nombreProfesor, correoProfesor, grado)){
                                System.out.println("Se añadio al profesor correctamente");
                            }
                            else {
                                System.out.println("No se pudo añadir al profesor, el ID esta repetido con otro");
                            }
                            break;
                
                        case 2:
                            idProfesor= entrada.pedirEntero("Introduce el ID del profesor para buscarlo: ");
                            profesor= acceso.buscarProfesor(idProfesor);
                            if (profesor==null){
                                System.out.println("No se encontro un profesor con ese ID");
                            }
                            else{
                                System.out.println("Nombre: "+ profesor.getNombre()+"   ID: "+ profesor.getId()+"   Correo: " +profesor.getCorreo()+"   Grado académico: " +profesor.getGrado()); 
                            }
                            break;

                        case 3:
                            grado= entrada.pedirGradoAcademico("Introduce el grado academico para listar esos profesores");
                            System.out.println(acceso.listarProfesoresPorGradoAcademico(grado)); 
                            break;
                        default:
                            System.out.println("Entrada no valida");
                            break;
                    } 
                    }
                    break;
                default:
                    System.out.println("Entrada no valida");
                    break;
            }
        }
    }
}