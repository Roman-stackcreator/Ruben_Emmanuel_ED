//Emmanuel roman bañuelos
/* Nodo de un árbol binario de enteros con método para insertar un valor. */
public class Nodo {
    private Nodo izq;
    private Nodo der;
    private int dato;

    public Nodo(int dato) {
        this.dato = dato;
    }

    public int getDato() {
        return dato;
    }

    public Nodo getIzq() {
        return izq;
    }

    public Nodo getDer() {
        return der;
    }
 
   public void insertar(int valor) {
    Nodo actual = this;
    while (actual != null) {
        if (valor < actual.dato) {//comprueva si el valor es menor que el dato del nodo actual
            if (actual.izq == null) {//si el nodo izquierdo es nulo, crea un nuevo nodo con el valor y lo asigna como hijo izquierdo del nodo actual
                actual.izq = new Nodo(valor);//crea un nuevo nodo con el valor y lo asigna como hijo izquierdo del nodo actual
                return;
            }
            actual = actual.izq;//si el nodo izquierdo no es nulo, se mueve al hijo izquierdo del nodo actual y repite el proceso
        } else {
            if (actual.der == null) {//si el nodo derecho es nulo, crea un nuevo nodo con el valor y lo asigna como hijo derecho del nodo actual
                actual.der = new Nodo(valor);//crea un nuevo nodo con el valor y lo asigna como hijo derecho del nodo actual
                return;
            }
            actual = actual.der;//si el nodo derecho no es nulo, se mueve al hijo derecho del nodo actual y repite el proceso
        }
    }
}
}