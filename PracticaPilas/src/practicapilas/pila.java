package practicapilas;

/**
 * Clase que implementa una estructura de datos Pila.
 * Utiliza el principio LIFO (Last In, First Out).
 *
 * @author lesli
 * @param <T> Tipo de dato almacenado en la pila.
 */
public class pila<T> {

    // Atributos
    private nodoPila<T> cima;
    private int tamanio;

    // Constructor
    public pila() {
        this.cima = null ;
        this.tamanio = 0;
    }

    /**
     * Inserta un elemento en la cima de la pila.
     * @param valor elemento que se desea insertar.
     */
    public void push(T valor) {

        nodoPila<T> nuevo = new nodoPila<>(valor);

        nuevo.setSiguiente(cima);
        cima = nuevo;

        tamanio++;
    }

    /**
     * Elimina y devuelve el elemento de la cima.
     * @return elemento eliminado.
     */
    public T pop() {

        if (isEmpty()) {
            throw new IllegalStateException(
                "La pila está vacía"
            );
        }

        T valor = cima.getDato();

        cima = cima.getSiguiente();

        tamanio--;

        return valor;
    }

    /**
     * Consulta el elemento de la cima sin eliminarlo.
     * @return elemento ubicado en la cima.
     */
    public T peek() {

        if (isEmpty()) {
            throw new IllegalStateException(
                "La pila está vacía"
            );
        }

        return cima.getDato();
    }

    /**
     * Comprueba si la pila está vacía.
     * @return true si está vacía.
     */
    public boolean isEmpty() {
        return cima == null;
    }

    /**
     * Obtiene la cantidad de elementos de la pila.
     * @return tamaño actual de la pila.
     */
    public int size() {
        return tamanio;
    }

    // Getter y Setter de la cima
    public nodoPila<T> getCima() {
        return cima;
    }

    public void setCima(nodoPila<T> cima) {
        this.cima = cima;
    }

    // Getter y Setter del tamaño
    public int getTamanio() {
        return tamanio;
    }

    public void setTamanio(int tamanio) {
        this.tamanio = tamanio;
    }
}
