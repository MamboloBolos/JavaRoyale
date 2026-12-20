package herramientas;

import estadisticas.Modificacion;

public class Consumible extends Herramienta{
    private final Modificacion estadistica;
    private int duracion;
    private boolean enUso = false;

    public Consumible(String nombre, String descripcion, Modificacion estadistica, int duracion, int coste){
        super(nombre,descripcion,coste);
        this.duracion = duracion;
        this.estadistica = estadistica;
    }

    public Consumible(){
        super(null,null,0);
        this.estadistica = null;
    }

    public Modificacion getEstadistica(){
        return estadistica;
    }

    public int getDuracion(){
        return duracion;
    }

    public boolean getEnUso(){
        return enUso;
    }

    @Override

    public String toString(){
        return super.toString() +"Modificación: " + estadistica.toString();
    }
}
