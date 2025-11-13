package org.ayed.tda.lista;

public class Cola<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int cantidadDatos;
    private Nodo<T> actual;

    /**
     * Constructor de Cola.
     */
    public Cola() {
        primero = null;
        ultimo = null;
        actual = null;
        cantidadDatos = 0;
    }

    /**
     * Constructor de copia de Cola.
     *
     * @param cola Cola a copiar.
     *             No puede ser nula.
     * @throws ExcepcionLista si la cola es nula.
     */
    public Cola(Cola<T> cola) {
        if (cola == null) {
            throw new ExcepcionLista("La Cola a copiar no puede ser nula");
        }

        for (int i = 1; i <= cola.cantidadDatos; i++) {
            this.agregar(cola.siguientes());
        }

    }

    /**
     * Agrega el dato al final de la cola.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        if (ultimo == null) {
            primero = nuevoNodo;
        }
        else{
            ultimo.siguiente = nuevoNodo;
        }
        ultimo = nuevoNodo;

        cantidadDatos++;

    }

    /**
     * Elimina el siguiente dato de la cola (FIFO).
     *
     * @return el siguiente dato de la cola.
     * @throws ExcepcionLista si la cola está vacía.
     */
    public T eliminar() {
        if(cantidadDatos == 0) {
            throw new ExcepcionLista("La Cola no puede estar vacia");
        }
        T datoDevolver = primero.dato;
        primero = primero.siguiente;
        if (primero == null) {
            ultimo = null;
        }
        cantidadDatos--;

        return datoDevolver;
    }
    
    /**
     * Obtiene el siguiente dato de la cola dependiendo de la referencia de actual
     *
     * @return el siguiente dato de la cola segun la referencia de actual.
     * @throws ExcepcionLista si la cola está vacía.
     */
    private T siguientes() {
        if (cantidadDatos == 0) {
            throw new ExcepcionLista("La Cola no puede estar vacia");
        }

        if (actual == null || actual == ultimo) { // Si la referencia de actual es nula o esta en el ultimo nodo, se reinicia
            actual = primero;
        }
        else{
            actual = actual.siguiente;
        }

        return actual.dato;
    }

    /**
     * Obtiene el siguiente dato de la cola (FIFO).
     *
     * @return el siguiente dato de la cola.
     * @throws ExcepcionLista si la cola está vacía.
     */
    public T siguiente() {
        if (cantidadDatos == 0) {
            throw new ExcepcionLista("La Cola no puede estar vacia");
        }

        return primero.dato;
    }

    /**
     * Obtiene el tamaño de la cola.
     *
     * @return el tamaño de la cola.
     */
    public int tamanio() {
        return cantidadDatos;
    }

    /**
     * Evalúa si la cola está vacía.
     *
     * @return true si la cola está vacía.
     */
    public boolean vacio() {
        return (ultimo == null);
    }
}
