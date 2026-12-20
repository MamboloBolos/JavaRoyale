
package inventario;

import herramientas.Herramienta;

public class Inventario {
    private Herramienta[] inventario = new Herramienta[6];

    public Inventario() {
    }

    public boolean añadirHerramienta(Herramienta herramienta) {
        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] == null) {
                inventario[i] = herramienta;
                return true;
            }
        }
        return false; // Inventario lleno
    }

    public float venderHerramienta(Herramienta herramienta) {
        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] == herramienta) {
                float oroDevuelto = herramienta.getCoste() * 0.5f;

                inventario[i] = null;

                return oroDevuelto;
            }
        }

        return 0; // Herramienta no encontrada
    }

    public Herramienta[] getInventario() {
        return inventario.clone();
    }

    public boolean estaLleno() {
        for (Herramienta herramienta : inventario) {
            if (herramienta == null) {
                return false;
            }
        }
        return true;
    }

    public boolean contieneHerramienta(Herramienta herramienta) {
        for (Herramienta h : inventario) {
            if (h == herramienta) {
                return true;
            }
        }
        return false;
    }
    public Herramienta extraerHerramientaAleatoria() {
        int cantidad = 0;

        // Contamos las posiciones ocupadas
        for (Herramienta herramienta : inventario) {
            if (herramienta != null) {
                cantidad++;
            }
        }

        // Si está vacío, no hay nada que robar
        if (cantidad == 0) {
            return null;
        }

        // Elegimos una posición ocupada aleatoriamente
        int seleccion = (int) (Math.random() * cantidad);

        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] != null) {

                if (seleccion == 0) {
                    Herramienta robada = inventario[i];
                    inventario[i] = null;
                    return robada;
                }

                seleccion--;
            }
        }

        return null;
    }
}
