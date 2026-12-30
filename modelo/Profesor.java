package modelo;

public class Profesor {
    
    //Atributos
    private int id;
    private String nombre;
    private String correo;
    private GradoAcademico grado;
    
    //Metodos

    public Profesor() {
    }

    public Profesor(int id, String nombre, String correo, GradoAcademico grado) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.grado = grado;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setGrado(GradoAcademico grado) {
        this.grado = grado;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public GradoAcademico getGrado() {
        return grado;
    }

    @Override
    public String toString() {
        return "Profesor [id=" + id + ", nombre=" + nombre + ", correo=" + correo + ", grado=" + grado + "]";
    }
}
