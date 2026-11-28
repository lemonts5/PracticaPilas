package practicapilas;

/**
 * Clase que representa un nodo de una pila.
 *
 * @author lesli
 * @param <T> Tipo de dato almacenado.
 */
public class nodoPila<T> {

    // Atributos
    private T dato;
    private nodoPila<T> siguiente;

    // Constructor
    public nodoPila(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // Getter y Setter del dato
    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    // Getter y Setter del siguiente nodo
    public nodoPila<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(nodoPila<T> siguiente) {
        this.siguiente = siguiente;
    }
}