package herramientas;

import estadisticas.Modificacion;
import estadisticas.TipoEstadistica;
import java.util.Arrays;

public class Objeto extends Herramienta{
    private Modificacion[] estadisticas = new Modificacion[3];

    public Objeto(String nombre, String descripcion, Modificacion[] estadisticas, int coste){
        super(nombre,descripcion,coste);
        this.estadisticas = estadisticas;
    }

    public Modificacion[] getEstadisticas(){
        return estadisticas;
    }

    @Override
    
    public String toString(){
        return super.toString() + "Estadísticas: " + Arrays.toString(estadisticas);
    }
}

