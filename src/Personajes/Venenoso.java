package personajes;

public class Venenoso extends Personaje {

    private static final float PORCENTAJE_VENENO = 5;
    private static final int DURACION_VENENO = 3;

    public Venenoso(String nombre, int oro, float vida, float daño,
                    float armadura, float robo_vida, float velocidad) {

        super(nombre, oro, vida, daño, armadura, robo_vida, velocidad);
    }

    public void usarHabilidad(Personaje objetivo) {
        if (objetivo == null || !objetivo.estaVivo() || !this.estaVivo()) {
            return;
        }

        objetivo.aplicarVeneno(PORCENTAJE_VENENO, DURACION_VENENO);
    }
}
