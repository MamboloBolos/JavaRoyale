package herramientas;

public class Aura extends Herramienta{
    private float ataque;       //Este ataque aplica daño verdadero, (ignora la armadura);
    private float curacionPorcentaje;
    private boolean objetoAleatorio;
    private boolean enUso = false;

    public Aura(String nombre, String descripcion, int coste, float ataque, float curacionPorcentaje, boolean objetoAleatorio){
        super(nombre,descripcion,coste);
        this.ataque = ataque;
        this.curacionPorcentaje = curacionPorcentaje;
        this.objetoAleatorio = objetoAleatorio;
    }

    public Aura(){
        super(null,null,0);
    }
    
    public float getAtaque(){
        return ataque;
    }

    public float getCuracion(){
        return curacionPorcentaje;
    }

    public boolean getIfObjetoAleatorio(){
        return objetoAleatorio;
    }

    public boolean getEnUso(){
        return enUso;
    }

    @Override

    public String toString(){
        if(ataque>0){
            return super.toString() +"Estadísticas: "+ ataque + " Daño verdadero";
        }else if(curacionPorcentaje>0){
            return super.toString() +"Estadísticas: "+ curacionPorcentaje + "% Curación";
        }else{
            return super.toString();
        }
        
    }
}