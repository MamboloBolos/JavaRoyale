
package personajes;

import herramientas.Herramienta;

public class Ladron extends Personaje {

    public Ladron(String nombre, int oro, float vida, float daño,
                  float armadura, float robo_vida, float velocidad) {

        super(nombre, oro, vida, daño, armadura, robo_vida, velocidad);
    }

    public void usarHabilidad(Personaje objetivo) {

        if (!this.estaVivo() || objetivo == null || !objetivo.estaVivo()) {
            return;
        }

        // Comprobamos que nuestro inventario tenga espacio
        if (getInventario().estaLleno()) {
            return;
        }

        // Robamos una herramienta aleatoria
        Herramienta robada = objetivo.getInventario().extraerHerramientaAleatoria();

        if (robada != null) {
            getInventario().añadirHerramienta(robada);
        }
    }
}
