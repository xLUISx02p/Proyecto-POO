package modelo;
public class Estudiante {
    
    //atributos
    private  int carne;
    private  String nombre;
    private String correo;

    //metodos
    public Estudiante() {
    }

    public Estudiante(int carne, String nombre, String correo) {
        this.carne = carne;
        this.nombre = nombre;
        setCorreo(correo);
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

    public String getCorreo() {
        return correo;
    }

    public boolean setCorreo(String pCorreo) {
        if (pCorreo != null && pCorreo.contains("@") && pCorreo.contains(".") && !pCorreo.contains(" ")) {
            this.correo = pCorreo;
            return true;
        }
            return false;
        
    } 


    @Override
    public String toString() {
        return "Estudiante [carne=" + carne + ", nombre=" + nombre + ", correo=" + correo + "]";
    }



}
