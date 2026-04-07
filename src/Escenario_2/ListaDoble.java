package Escenario_2;

public class ListaDoble {
    private NodoDoble actual;


    public ListaDoble() { actual = null; }


    // Visitar nueva página (elimina páginas futuras)
    public void visitar(String url) {
        NodoDoble nuevo = new NodoDoble(url);
        if (actual != null) {
            actual.siguiente = nuevo;
            nuevo.anterior = actual;
        }
        actual = nuevo;
    }


    // Retroceder
    public String retroceder() {
        if (actual == null || actual.anterior == null)
            return "No hay página anterior";
        actual = actual.anterior;
        return actual.url;
    }


    // Avanzar
    public String avanzar() {
        if (actual == null || actual.siguiente == null)
            return "No hay página siguiente";
        actual = actual.siguiente;
        return actual.url;
    }


    // Página actual
    public String paginaActual() {
        if (actual == null) return "Sin páginas";
        return actual.url;
    }


    // Buscar url en historial
    public boolean buscar(String url) {
        NodoDoble temp = actual;
        while (temp != null) { // busca hacia atrás
            if (temp.url.equals(url)) return true;
            temp = temp.anterior;
        }
        return false;
    }


    // Mostrar historial completo
    public void mostrar() {
        NodoDoble temp = actual;
        while (temp.anterior != null) temp = temp.anterior; // ir al inicio
        System.out.print("Historial: ");
        while (temp != null) {
            System.out.print(temp == actual ? "[" + temp.url + "]" : temp.url);
            if (temp.siguiente != null) System.out.print(" -> ");
            temp = temp.siguiente;
        }
        System.out.println();
    }
}

