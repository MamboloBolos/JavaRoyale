package herramientas;

public abstract class Herramienta{
    private final String nombre;
    private final String descripcion;
    private final int coste;

    public Herramienta(String nombre, String descripcion, int coste){
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.coste = coste;
    }

    public String getNombre(){
        return nombre;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public int getCoste(){
        return coste;
    }

    @Override

    public String toString(){
        return nombre +", " + descripcion;
    }
}