package personajes;

import estadisticas.Modificacion;
import estadisticas.TipoEstadistica;
import herramientas.Objeto;
import inventario.Inventario;

public class Personaje{
    private final String nombre;
    private int oro;
    private float vida_maxima;
    private float vida;
    private float vida_porcentual;
    private float daño;
    private float daño_porcentual;
    private float armadura;
    private float armadura_porcentual;
    private float robo_vida;        //En porcentaje
    private float velocidad;
    private float velocidad_porcentual;
    private float escudo;
    private float porcentaje_veneno;
    private int rondas_veneno;
    private Inventario inventario = new Inventario();

    public Personaje(String nombre, int oro, float vida, float daño, float armadura, float robo_vida, float velocidad){
        this.nombre = nombre;
        this.oro = oro;
        this.vida = vida;
        this.daño = daño;
        this.armadura = armadura;
        this.robo_vida = robo_vida;
        this.velocidad = velocidad;
        this.vida_porcentual = 0;
        this.daño_porcentual = 0;
        this.armadura_porcentual = 0;
        this.velocidad_porcentual = 0;
        this.escudo = 0;
        this.vida_maxima = vida;
        this.porcentaje_veneno = 0;
        this.rondas_veneno = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getOro() {
        return oro;
    }

    public float getVida() {
       return vida;
    }

    public float getVidaMaxima() {
        return vida_maxima;
    }

    public float getVidaPorcentual() {
      return vida_porcentual;
    }

    public float getDaño() {
      return daño;
    }

    public float getDañoPorcentual() {
        return daño_porcentual;
    }

    public float getArmadura() {
        return armadura;
    }

    public float getArmaduraPorcentual() {
        return armadura_porcentual;
    }

    public float getRoboVida() {
        return robo_vida;
    }

    public float getVelocidad() {
        return velocidad;
    }

    public float getVelocidadPorcentual() {
        return velocidad_porcentual;
    }

    public float getEscudo() {
        return escudo;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void restaurarVida() {
        this.vida = this.vida_maxima;
    }

    public float calcularAtaque() {
        return daño * (1 + daño_porcentual / 100);
    }

    public void recibirDaño(float daño_enemigo) {

        // El escudo absorbe el daño original
        if (escudo >= daño_enemigo) {
            escudo -= daño_enemigo;
            return;
        }

        daño_enemigo -= escudo;
        escudo = 0;

        // La armadura reduce el daño restante
        float armaduraTotal = armadura * (1 + armadura_porcentual / 100);
        float dañoFinal = daño_enemigo * (100 / (100 + armaduraTotal));

        vida -= dañoFinal;

        if (vida < 0) {
            vida = 0;
        }
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void curar(float cantidad) {
        vida += cantidad;

        if (vida > vida_maxima) {
        vida = vida_maxima;
        }
    }

    public void ganarOro(int cantidad) {
        if (cantidad > 0) {
            oro += cantidad;
        }
    }

    public boolean gastarOro(int cantidad) {
        if (cantidad <= 0 || oro < cantidad) {
            return false;
        }

        oro -= cantidad;
        return true;
        }
    
    public void aplicarModificaciones(Objeto objeto, boolean fueraDeCombate) {

        for (Modificacion modificacion : objeto.getEstadisticas()) {

            TipoEstadistica tipo = modificacion.getEstadistica();
            float cantidad = modificacion.getCantidad();

            // Modificaciones porcentuales
            if (modificacion.getIfPorcentaje()) {

                switch(tipo) {
                    case VIDA:
                        cantidad = vida_maxima * cantidad / 100;
                        vida_maxima += cantidad;

                        if (fueraDeCombate) {
                            vida += cantidad;
                        }
                        break;

                    case DAÑO:
                        daño_porcentual += cantidad;
                        break;

                    case ARMADURA:
                        armadura_porcentual += cantidad;
                        break;

                    case VELOCIDAD:
                        velocidad_porcentual += cantidad;
                        break;

                    case ROBO_VIDA:
                        robo_vida += cantidad;
                        break;

                    case ESCUDO:
                        escudo += escudo * cantidad / 100;
                        break;
                }

            } else {

                // Modificaciones de cantidad fija
                switch(tipo) {
                    case VIDA:
                        vida_maxima += cantidad;

                        if (fueraDeCombate) {
                            vida += cantidad;
                        }
                        break;

                    case DAÑO:
                        daño += cantidad;
                        break;

                    case ARMADURA:
                        armadura += cantidad;
                        break;

                    case VELOCIDAD:
                        velocidad += cantidad;
                        break;

                    case ROBO_VIDA:
                        robo_vida += cantidad;
                        break;

                    case ESCUDO:
                        escudo += cantidad;
                        break;
                }
            }
        }
    }

    public void recibirDañoVerdadero(float daño) {
        if (daño <= 0) {
            return;
        }

        if (escudo >= daño) {
            escudo -= daño;
            return;
        }

        daño -= escudo;
        escudo = 0;

        vida -= daño;

        if (vida < 0) {
            vida = 0;
        }
    }

    public void aplicarVeneno(float porcentaje, int duracion) {
        this.porcentaje_veneno = porcentaje;
        this.rondas_veneno = duracion;
    }

    public void procesarVeneno() {
        if (rondas_veneno > 0 && estaVivo()) {

            float dañoVeneno = vida * porcentaje_veneno / 100;

            recibirDañoVerdadero(dañoVeneno);

            rondas_veneno--;
        }
    }

    public void generarEscudo(float cantidad) {
        if (cantidad > 0) {
            escudo += cantidad;
        }
    }

    public void modificarVelocidad(float multiplicador) {
        velocidad *= multiplicador;
    }

    @Override
    public String toString() {
        return "Personaje: " + nombre +
                "\nOro: " + oro +
                "\nVida: " + vida + "/" + vida_maxima +
                "\nDaño: " + daño +
                "\nArmadura: " + armadura +
                "\nRobo de vida: " + robo_vida + "%" +
                "\nVelocidad: " + velocidad +
                "\nEscudo: " + escudo;
    }
}
