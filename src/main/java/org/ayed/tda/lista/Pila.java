package org.ayed.tda.lista;
import org.ayed.tda.vector.Vector;

public class Pila<T> {
    private Nodo<T> ultimo;
    private int cantidadDatos;
    private Nodo<T> actual;

    /**
     * Constructor de Pila.
     */
    public Pila() {
        ultimo = null;
        actual = null;
        cantidadDatos = 0;
    }

    /**
     * Constructor de copia de Pila.
     *
     * @param pila Pila a copiar.
     *             No puede ser nula.
     * @throws ExcepcionLista si la pila es nula.
     */
    public Pila(Pila<T> pila) {
        Vector<T> elementosPila = new Vector<>();
        if (pila == null) {
            throw new ExcepcionLista("La Pila a copiar no puede ser nula");
        }

        for (int i = 1; i <= pila.cantidadDatos; i++) {
            elementosPila.agregar(pila.siguientes());
        }

        for (int j = (elementosPila.tamanio() - 1); j >= 0 ; j--) {
            this.agregar(elementosPila.dato(j));
        }

    }

    /**
     * Agrega el dato al final de la pila.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        nuevoNodo.siguiente = ultimo;
        ultimo = nuevoNodo;

        cantidadDatos++;
    }

    /**
     * Elimina el siguiente dato de la pila (LIFO).
     *
     * @return el siguiente dato de la pila.
     * @throws ExcepcionLista si la pila está vacía.
     */
    public T eliminar() {
        if (cantidadDatos == 0) {
            throw new ExcepcionLista("La Pila no puede estar vacia");
        }

        T datoDevolver = ultimo.dato;
        ultimo = ultimo.siguiente;

        cantidadDatos--;

        return datoDevolver;
    }

    /**
     * Obtiene el siguiente dato de la pila dependiendo de la referencia de actual
     *
     * @return el siguiente dato de la pila segun la referencia de actual.
     * @throws ExcepcionLista si la pila está vacía.
     */
    private T siguientes() {
        if (cantidadDatos == 0) {
            throw new ExcepcionLista("La Pila no puede estar vacia");
        }
        if (actual == null || actual.siguiente == null) { // Si la referencia de actual es nula o esta en el ultimo nodo, se reinicia
            actual = ultimo;
        }
        else{
            actual = actual.siguiente;
        }

        return actual.dato;
    }
    
    /**
     * Obtiene el siguiente dato de la pila (LIFO).
     *
     * @return el siguiente dato de la pila.
     * @throws ExcepcionLista si la pila está vacía.
     */
    public T siguiente() {
        if (cantidadDatos == 0) {
            throw new ExcepcionLista("La Pila no puede estar vacia");
        }
        return ultimo.dato;
    }

    /**
     * Obtiene el tamaño de la pila.
     *
     * @return el tamaño de la pila.
     */
    public int tamanio() {
        return cantidadDatos;
    }

    /**
     * Evalúa si la pila está vacía.
     *
     * @return true si la pila está vacía.
     */
    public boolean vacio() {
        return (cantidadDatos == 0);
    }
}
