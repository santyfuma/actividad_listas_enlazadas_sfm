package Escenario_4;

public class NodoCD {
    String jugador;
    NodoCD siguiente;
    NodoCD anterior;


    public NodoCD(String jugador) {
        this.jugador = jugador;
        this.siguiente = null;
        this.anterior = null;
    }
}

