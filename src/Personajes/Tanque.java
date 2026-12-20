
package personajes;

public class Tanque extends Personaje {

    private static final float ESCUDO_HABILIDAD = 30;
    private static final float PORCENTAJE_REFLEJO = 25;

    public Tanque(String nombre, int oro, float vida, float daño,
                  float armadura, float robo_vida, float velocidad) {

        super(nombre, oro, vida, daño, armadura, robo_vida, velocidad);
    }

    public void usarHabilidad(Personaje objetivo) {
        if (!this.estaVivo()) {
            return;
        }

        generarEscudo(ESCUDO_HABILIDAD);
    }

    public void reflejarDaño(Personaje atacante, float dañoAbsorbido) {
        if (atacante == null || !atacante.estaVivo() || dañoAbsorbido <= 0) {
            return;
        }

        float dañoReflejado = dañoAbsorbido * PORCENTAJE_REFLEJO / 100;

        atacante.recibirDañoVerdadero(dañoReflejado);
    }
}
