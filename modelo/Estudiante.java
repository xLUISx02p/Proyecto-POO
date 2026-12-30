package modelo;
public class Estudiante {
    
    //atributos
    private  int carne;
    private  String nombre;

    //metodos
    public Estudiante() {
    }

    public Estudiante(int carne, String nombre) {
        this.carne = carne;
        this.nombre = nombre;
    }

    public int getCarne() {
        return carne;
    }

    public void setCarne(int pCarne) {
        carne = pCarne;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String pNombre) {
        nombre = pNombre;
    }

    @Override
    public String toString() {
        return "Estudiante [carne=" + carne + ", nombre=" + nombre + "]";
    }

}
