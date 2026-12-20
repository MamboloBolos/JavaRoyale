package herramientas;

import estadisticas.Modificacion;
import java.util.Arrays;

public class Objeto extends Herramienta{
    private Modificacion[] estadisticas = new Modificacion[3];

    public Objeto(String nombre, String descripcion, Modificacion[] estadisticas, int coste){
        super(nombre,descripcion,coste);
        this.estadisticas = estadisticas;
    }

    public Objeto(){
        super(null,null,0);
    }

    public Modificacion[] getEstadisticas(){
        return estadisticas;
    }

    @Override
    
    public String toString(){
        return super.toString() + "Estadísticas: " + Arrays.toString(estadisticas);
    }
}

