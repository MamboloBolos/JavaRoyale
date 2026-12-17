public class Modificacion{
    private TipoEstadistica estadistica;
    private float cantidad;
    private boolean porcentaje;

    public Modificacion(TipoEstadistica estadistica, float cantidad){
        this.estadistica = estadistica;
        this.cantidad = cantidad;
        this.porcentaje = false;
    }
    public Modificacion(TipoEstadistica estadistica, float cantidad, boolean porcentaje){
        this.estadistica = estadistica;
        this.cantidad = cantidad;
        this.porcentaje = true;
    }
}