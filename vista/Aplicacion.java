package vista;

import modelo.GradoAcademico;
import modelo.Profesor;
import control.Controlador;

public class Aplicacion {
    public static void main(String[] args) {

        Controlador acceso;

        boolean menu;
        boolean menuGestores;
        int opcionPrincipal;
        int opcionProfesores;
        int opcionEstudiantes;


        int idProfesor;
        String nombreProfesor;
        String correoProfesor;
        GradoAcademico grado;
        Profesor profesor;
        int carneEstudiante;
        String nombreEstudiante;
        String correoEstudiante;



        menu=true;
        acceso= new Controlador();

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

            opcionPrincipal= acceso.pedirEntero("Introduce el numero de opcion que deseas usar: ");

            switch (opcionPrincipal) {

            case 0:
                System.out.println("Adios");
                menu=false;
                break;

            case 1:
                System.out.println("p");
            case 2:
                System.out.println("Hola");
                menuGestores=true;
                while (menuGestores) {
                    System.out.println("-------Estas en el gestor de estudiantes-------");
                    System.out.println();
                    System.out.println("1 Para agregar un estudiante");
                    System.out.println("2 Para buscar un estudiante por carne");
                    System.out.println("3 Para buscar un estudiante por correo");
                    System.out.println("4. para modificar el correo de un estudiante");
                    System.out.println("5. para eliminar un estudiante");
                    System.out.println("6. para listar todos los estudiantes");
                    System.out.println("0 Para salir del gestor de estudiantes");
                    System.out.println();
                    opcionEstudiantes = acceso.pedirEntero("Introduce el numero de opcion que deseas usar: ");
                    switch (opcionEstudiantes) {
                        case 0:
                            menuGestores = false;
                            break;
                        case 1:
                            nombreEstudiante = acceso.pedirTexto("Introduce el nombre del estudiante: ");
                            System.out.println();
                            carneEstudiante = acceso.pedirEntero("Introduce el carne del estudiante: ");
                            System.out.println();
                            correoEstudiante = acceso.pedirTexto("Introduce el correo del estudiante: ");
                            if (acceso.agregarEstudiante(carneEstudiante, nombreEstudiante, correoEstudiante)) {
                                System.out.println("Se añadio al estudiante correctamente");
                            } else {
                                System.out.println("No se pudo añadir al estudiante (carné repetido o correo inválido)");
                            }
                            break;
                        case 2:
                            carneEstudiante = acceso.pedirEntero("Introduce el carne del estudiante para buscarlo: ");
                            String resultadoBusquedaCarne = acceso.buscarEstudiante(carneEstudiante);
                            System.out.println(resultadoBusquedaCarne);
                            break;
                        
                        case 3:
                            nombreEstudiante = acceso.pedirTexto("Introduce el nombre del estudiante para buscarlo: ");
                            String resultadoBusquedaNombre = acceso.buscarEstudiante(nombreEstudiante);
                            System.out.println(resultadoBusquedaNombre);
                            break;
                        case 4:
                            carneEstudiante = acceso.pedirEntero("Introduce el carne del estudiante para modificar su correo: ");
                            correoEstudiante = acceso.pedirTexto("Introduce el nuevo correo del estudiante: ");
                            if (acceso.modificarCorreo(correoEstudiante, carneEstudiante)) {
                                System.out.println("Correo modificado correctamente");
                            } else {
                                System.out.println("No se pudo modificar el correo (estudiante no encontrado)");
                            }
                            break;
                        case 5:
                            carneEstudiante = acceso.pedirEntero("Introduce el carne del estudiante para eliminarlo: ");
                            if (acceso.eliminarEstudiante(carneEstudiante)) {
                                System.out.println("Estudiante eliminado correctamente");
                            } else {
                                System.out.println("No se pudo eliminar el estudiante (estudiante no encontrado o correo invalido)");
                            }
                            break;
                        case 6:
                            String listaEstudiantes = acceso.mostrarEstudiantes();
                            System.out.println(listaEstudiantes);
                            break;
                            
                        }


                    }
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
                    opcionProfesores= acceso.pedirEntero("Introduce el numero de opcion que deseas usar: ");
                    System.out.println();
                    switch (opcionProfesores) {
                        case 0:
                            menuGestores=false;
                            break;

                        case 1:
                            nombreProfesor= acceso.pedirTexto("Introduce el nombre del profesor: ");
                            System.out.println();
                            idProfesor= acceso.pedirEntero("Introduce el ID del profesor: ");
                            System.out.println();
                            correoProfesor= acceso.pedirTexto("Introduce el correo del profesor: ");
                            System.out.println();
                            grado= acceso.pedirGradoAcademico("Introduce el grado academico del profesor");
                            if (acceso.agregarProfesor(idProfesor, nombreProfesor, correoProfesor, grado)){
                                System.out.println("Se añadio al profesor correctamente");
                            }
                            else {
                                System.out.println("No se pudo añadir al profesor, el ID esta repetido con otro");
                            }
                            break;
                
                        case 2:
                            idProfesor= acceso.pedirEntero("Introduce el ID del profesor para buscarlo: ");
                            profesor= acceso.buscarProfesor(idProfesor);
                            if (profesor==null){
                                System.out.println("No se encontro un profesor con ese ID");
                            }
                            else{
                                System.out.println("Nombre: "+ profesor.getNombre()+"\t\tID: "+ profesor.getId()+"\t\tCorreo: " +profesor.getCorreo()+"\t\tGrado académico: " +profesor.getGrado()); 
                            }
                            break;

                        case 3:
                            grado= acceso.pedirGradoAcademico("Introduce el grado academico para listar esos profesores");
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