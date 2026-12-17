package estadisticas;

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

    public TipoEstadistica getEstadistica(){
        return estadistica;
    }

    public float getCantidad(){
        return cantidad;
    }

    public boolean getIfPorcentaje(){
        return porcentaje;
    }

    @Override

    public String toString(){
        if(porcentaje){
            if(cantidad<0){
                return estadistica + ": -"+cantidad +"%";
            }else{
                return estadistica + ": "+cantidad +"%";
            }
        }else{
            return estadistica + ": "+cantidad;
        }
    }
}