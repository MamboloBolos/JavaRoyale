package personajes;

public class Veloz extends Personaje {

    public Veloz(String nombre, int oro, float vida, float daño,
                 float armadura, float robo_vida, float velocidad) {

        super(nombre, oro, vida, daño, armadura, robo_vida, velocidad);
    }

    private void duplicarVelocidad() {
        // Necesitamos un método protegido en Personaje
        // o una forma controlada de modificar la velocidad.
    }

    public void usarHabilidad(Personaje objetivo) {
        if (!this.estaVivo()) {
            return;
        }

        duplicarVelocidad();
    }
}