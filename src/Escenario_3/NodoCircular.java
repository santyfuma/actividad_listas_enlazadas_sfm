package Escenario_3;

public class NodoCircular {
    String cancion;
    NodoCircular siguiente;


    public NodoCircular(String cancion) {
        this.cancion = cancion;
        this.siguiente = null;
    }
}

