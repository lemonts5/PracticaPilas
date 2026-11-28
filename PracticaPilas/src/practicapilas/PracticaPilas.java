package practicapilas;

/**
 * Clase principal para probar el funcionamiento
 * de la estructura de datos Pila.
 *
 * @author lesli
 */
public class PracticaPilas {

    public static void main(String[] args) {

        // Crear una pila de números enteros
        pila<Integer> miPila = new pila<>();

        System.out.println("===== PRACTICA DE PILAS =====");

        // Verificar si está vacía
        System.out.println("\n¿La pila esta vacia? "
                + miPila.isEmpty());

        // Insertar elementos
        System.out.println("\n--- INSERTAR ELEMENTOS ---");

        miPila.push(10);
        miPila.push(20);
        miPila.push(30);
        miPila.push(40);

        System.out.println("Se insertaron los elementos: 10, 20, 30, 40");

        // Consultar el tamaño
        System.out.println("Tamaño de la pila: "
                + miPila.size());

        // Consultar la cima
        System.out.println("\n--- CONSULTAR CIMA ---");

        System.out.println("Elemento en la cima: "
                + miPila.peek());

        // Eliminar elementos
        System.out.println("\n--- ELIMINAR ELEMENTOS ---");

        System.out.println("Elemento eliminado: "
                + miPila.pop());

        System.out.println("Elemento eliminado: "
                + miPila.pop());

        // Consultar estado actual
        System.out.println("\n--- ESTADO ACTUAL ---");

        System.out.println("Nueva cima: "
                + miPila.peek());

        System.out.println("Tamaño actual: "
                + miPila.size());

        System.out.println("¿La pila esta vacia? "
                + miPila.isEmpty());

        // Vaciar la pila
        System.out.println("\n--- VACIAR PILA ---");

        while (!miPila.isEmpty()) {

            System.out.println("Elemento eliminado: "
                    + miPila.pop());
        }

        // Verificar estado final
        System.out.println("\n--- ESTADO FINAL ---");

        System.out.println("¿La pila esta vacía? "
                + miPila.isEmpty());

        System.out.println("Tamaño final: "
                + miPila.size());

        // Prueba de excepción
        System.out.println("\n--- PRUEBA DE EXCEPCION ---");

        try {

            miPila.pop();

        } catch (IllegalStateException e) {

            System.out.println("Mensaje: "
                    + e.getMessage());
        }

        System.out.println("\n===== FIN DE LA PRACTICA =====");
    }
}
