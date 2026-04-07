package Escenario_1;

public class Cola {
    private Nodo frente;
    private Nodo fin;
    private int tamanio;


    public Cola() {
        frente = null;
        fin = null;
        tamanio = 0;
    }


    // Agregar cliente al final
    public void agregar(String dato) {
        Nodo nuevo = new Nodo(dato);
        if (fin == null) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        tamanio++;
    }


    // Atender (eliminar) al primer cliente
    public String eliminar() {
        if (frente == null) return "Cola vacía";
        String atendido = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tamanio--;
        return atendido;
    }


    // Ver quién es el siguiente
    public String siguiente() {
        if (frente == null) return "No hay clientes";
        return frente.dato;
    }


    // Buscar un turno
    public boolean buscar(String dato) {
        Nodo actual = frente;
        while (actual != null) {
            if (actual.dato.equals(dato)) return true;
            actual = actual.siguiente;
        }
        return false;
    }


    // Mostrar todos los turnos
    public void mostrar() {
        Nodo actual = frente;
        System.out.print("Turnos: ");
        while (actual != null) {
            System.out.print(actual.dato);
            if (actual.siguiente != null) System.out.print(" -> ");
            actual = actual.siguiente;
        }
        System.out.println();
    }
}

