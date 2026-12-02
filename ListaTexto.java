package Sonora;

/**
 * Lista de textos con capacidad fija (usa un arreglo por dentro).
 */
public class ListaTexto {
    public static final int CAPACIDAD = 20;

    private String[] datos;
    private int total;

    public ListaTexto() {
        datos = new String[CAPACIDAD];
        total = 0;
    }

    public boolean estaLlena() {
        return total == datos.length;
    }

    public int getTotal() {
        return total;
    }

    public String get(int indice) {
        return datos[indice];
    }

    public boolean agregar(String texto) {
        if (estaLlena()) {
            return false;
        }
        datos[total] = texto;
        total++;
        return true;
    }

    /** Pide un texto al usuario y lo agrega a la lista. */
    public void agregarDesdeTeclado(String pregunta, String mensajeExito) {
        if (estaLlena()) {
            System.out.println("Lista llena");
            return;
        }
        agregar(Entrada.leerTexto(pregunta));
        System.out.println(mensajeExito);
    }

    public boolean algunoEmpiezaCon(String prefijo) {
        for (int i = 0; i < total; i++) {
            if (datos[i].startsWith(prefijo)) {
                return true;
            }
        }
        return false;
    }

    public void mostrar(String titulo) {
        System.out.println("\n" + titulo);
        if (total == 0) {
            System.out.println("(vacio)");
        }
        for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + ". " + datos[i]);
        }
    }
}
