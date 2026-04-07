package Escenario_4;

public class ListaCircularDoble {
    private NodoCD actual;
    private int tamanio;


    public ListaCircularDoble() { actual = null; tamanio = 0; }


    // Agregar jugador
    public void agregar(String jugador) {
        NodoCD nuevo = new NodoCD(jugador);
        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual;
            actual.anterior = actual;
        } else {
            NodoCD ultimo = actual.anterior;
            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            nuevo.siguiente = actual;
            actual.anterior = nuevo;
        }
        tamanio++;
    }


    // Siguiente turno
    public String siguienteTurno() {
        if (actual == null) return "Sin jugadores";
        actual = actual.siguiente;
        return actual.jugador;
    }


    // Turno anterior
    public String turnoAnterior() {
        if (actual == null) return "Sin jugadores";
        actual = actual.anterior;
        return actual.jugador;
    }


    // Expulsar jugador actual
    public void eliminar() {
        if (actual == null) return;
        if (tamanio == 1) { actual = null; tamanio = 0; return; }
        actual.anterior.siguiente = actual.siguiente;
        actual.siguiente.anterior = actual.anterior;
        actual = actual.siguiente;
        tamanio--;
    }


    // Buscar jugador
    public boolean buscar(String jugador) {
        if (actual == null) return false;
        NodoCD temp = actual;
        do {
            if (temp.jugador.equals(jugador)) return true;
            temp = temp.siguiente;
        } while (temp != actual);
        return false;
    }


    // Mostrar todos los jugadores
    public void mostrar() {
        if (actual == null) return;
        NodoCD temp = actual;
        System.out.print("Jugadores (turno actual en []): ");
        do {
            System.out.print(temp == actual ? "[" + temp.jugador + "]" : temp.jugador);
            System.out.print(" <-> ");
            temp = temp.siguiente;
        } while (temp != actual);
        System.out.println("(circular)");
    }
}

