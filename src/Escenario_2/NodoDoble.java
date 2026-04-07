package Escenario_2;

public class NodoDoble {
    String url;
    NodoDoble anterior;
    NodoDoble siguiente;


    public NodoDoble(String url) {
        this.url = url;
        this.anterior = null;
        this.siguiente = null;
    }
}

