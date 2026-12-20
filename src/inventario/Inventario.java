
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
}
