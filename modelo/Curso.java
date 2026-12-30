package modelo;
public  class Curso {


    //zona de atributos
    private String codigo;
    private String nombre;
    private int creditos;

    //zona de metodos

    public Curso() {
    }

    public Curso(String codigo,String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public Curso(String codigo, String nombre, int creditos) {
        this.codigo = codigo;
        this.nombre = nombre;              //Pueden existir 2 metodos iguales siempre y cuando los parametros
        this.creditos = creditos;          // no sean iguales
    }

    public Curso(int creditos, String codigo, String nombre) {
    this.codigo = codigo;
    this.nombre = nombre;
    this.creditos = creditos;
    }


    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String pCodigo) {
        codigo = pCodigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String pNombre) {
        nombre = pNombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int pCreditos) {
        creditos = pCreditos;
    }

    @Override
    public String toString() {
        return "Curso [codigo=" + codigo + ", nombre=" + nombre + ", creditos=" + creditos + "]";
    }
    
}