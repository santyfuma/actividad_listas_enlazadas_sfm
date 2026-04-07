package Escenario_3;

public class ListaCircular {
    private NodoCircular ultimo; // apunta al último; último.siguiente = primero
    private NodoCircular actual;
    private int tamanio;


    public ListaCircular() {
        ultimo = null; actual = null; tamanio = 0;
    }


    // Agregar canción
    public void agregar(String cancion) {
        NodoCircular nuevo = new NodoCircular(cancion);
        if (ultimo == null) {
            ultimo = nuevo;
            ultimo.siguiente = ultimo; // apunta a sí mismo
            actual = nuevo;
        } else {
            nuevo.siguiente = ultimo.siguiente;
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }
        tamanio++;
    }


    // Siguiente canción (circular)
    public String siguiente() {
        if (actual == null) return "Lista vacía";
        actual = actual.siguiente;
        return actual.cancion;
    }


    // Eliminar canción actual
    public void eliminar() {
        if (ultimo == null) return;
        NodoCircular temp = ultimo.siguiente; // primer nodo
        while (temp.siguiente != actual) temp = temp.siguiente;
        temp.siguiente = actual.siguiente;
        if (actual == ultimo) ultimo = temp;
        actual = temp.siguiente;
        tamanio--;
    }


    // Buscar canción
    public boolean buscar(String cancion) {
        if (ultimo == null) return false;
        NodoCircular temp = ultimo.siguiente;
        do {
            if (temp.cancion.equals(cancion)) return true;
            temp = temp.siguiente;
        } while (temp != ultimo.siguiente);
        return false;
    }


    // Mostrar lista
    public void mostrar() {
        if (ultimo == null) return;
        NodoCircular temp = ultimo.siguiente;
        System.out.print("Playlist: ");
        do {
            System.out.print(temp == actual ? "[" + temp.cancion + "]" : temp.cancion);
            System.out.print(" -> ");
            temp = temp.siguiente;
        } while (temp != ultimo.siguiente);
        System.out.println("(vuelve al inicio)");
    }
}

