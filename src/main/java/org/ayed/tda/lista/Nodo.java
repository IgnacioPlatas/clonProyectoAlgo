package org.ayed.tda.lista;

/**
 * Nodo para el uso exclusivo del paquete lista (Package-private).
 */
class Nodo<T> {
    T dato;
    Nodo<T> anterior;
    Nodo<T> siguiente;

    /**
     * Constructor de Nodo.
     *
     * @param dato      Dato a guardar.
     * @param anterior  Nodo anterior.
     * @param siguiente Nodo siguiente.
     */
    public Nodo(T dato, Nodo<T> anterior, Nodo<T> siguiente) {
        this.dato = dato;
        this.anterior = anterior;
        this.siguiente = siguiente;
    }

    /**
     * Constructor de Nodo.
     *
     * @param dato Dato a guardar.
     */
    public Nodo(T dato) {
        this(dato, null, null);
    }
    
    /**
     *
     * @return dato
     */
    public T getDato(){
    	return dato;
    }

    /**
     *
     * @return siguiente
     */
    public Nodo<T> getSig(){
    	return siguiente;
    }

    /**
     *
     * @return anterior
     */
    public Nodo<T> getAnt(){
    	return anterior;
    }

    /**
     * Estable al siguiente como el nodo pasado por parametro
     * @param siguiente
     */
    public void setSig(Nodo<T> siguiente){
    	this.siguiente = siguiente;
    }

    /**
     * Estable al anterior como el nodo pasado por parametro
     * @param anterior
     */
    public void setAnt(Nodo<T> anterior){
    	this.anterior = anterior;
    }

    /**
     * Modifica el dato
     * @param datoNuevo
     */
    public void setDato(T datoNuevo){
    	this.dato = datoNuevo;
    }
}