package modelo;
import java.time.LocalDate;

public class Asitencia {

    //Zona de atributos
    private LocalDate fecha;
    private TipoAsistencia estado;
    
    //metodos
    public Asitencia() {
    }

    public Asitencia(LocalDate fecha, TipoAsistencia estado) {
        this.fecha = fecha;
        this.estado = estado;
    }

    public Asitencia(int dia, int mes, int annio, TipoAsistencia estado){
        this.estado = estado;
        fecha = LocalDate.of(annio, mes, dia);
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setFecha(int dia, int mes, int annio) {
        fecha = LocalDate.of(annio, mes, dia);
    }

    public TipoAsistencia getEstado() {
        return estado;
    }

    public void setEstado(TipoAsistencia estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Asitencia [fecha=" + fecha + ", estado=" + estado + "]";
    }

}
