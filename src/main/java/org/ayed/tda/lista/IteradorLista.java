package org.ayed.tda.lista;

import org.ayed.tda.iterador.ExcepcionNoHayDato;
import org.ayed.tda.iterador.Iterador;

class IteradorLista<T> implements Iterador<T> {
    private Lista<T> lista;
    private Nodo<T> cursor;
    private int indice;

    /**
     * Constructor de Iter.
     *
     * @param lista Lista a iterar.
     */
    IteradorLista(Lista<T> lista) {
        this.lista = lista;
        this.cursor = lista.getPrimero();
        this.indice = 0;
    }

    /**
     * Constructor de Iter.
     *
     * @param lista  Lista a iterar.
     * @param indice Índice inicial del iterador.
     */
    IteradorLista(Lista<T> lista, int indice) {
        this.lista = lista;
        this.indice = indice;
        if (indice == lista.tamanio()) {
            this.cursor = null; 
        } else {
            this.cursor = lista.obtenerNodo(indice);
        }
    }

    @Override
    public T dato() {
        if(cursor == null || cursor.getDato() == null)
            throw new ExcepcionNoHayDato("La lista esta vacia");

        T dato = cursor.getDato();
        return dato;
    }

    @Override
    public boolean haySiguiente() {
       return cursor != null;
    }

    @Override
    public void siguiente() {
        if (!haySiguiente()) {
        throw new ExcepcionNoHayDato("No hay siguiente.");
    }
        cursor = cursor.getSig();
        indice++;
    }

   public boolean hayAnterior() {
    if (cursor == null) {
        return lista.tamanio() > 0; 
    }
    return cursor.getAnt() != null;
   }

    @Override
    public void anterior() {
        if (!hayAnterior()) {
            throw new ExcepcionNoHayDato("No hay anterior.");
        }
        if (cursor == null) {
            cursor = lista.obtenerNodo(lista.tamanio() - 1);
            indice = lista.tamanio() - 1;
        } else {
            cursor = cursor.getAnt();
            indice--;
        }
    }

    @Override
     /**
     * Agrega un dato despues del cursor, y mueve el cursor al nodo agregado
     * Si la lista esta vacia el cursor esta vacia se agrega en la posicion incial y se establece ahi el cursor
     *
     * @param dato  
     */
    public void agregar(T dato) {
        lista.agregar(dato, indice);
        if(lista.tamanio() == 1){ // Caso 1: Cursor al principio --> cursor = null y indice = 0
            cursor = lista.getPrimero();
            indice = 0;
            indice++;
        }
        else if(lista.tamanio() - 1 == indice){ // Caso 2: Cursor al final -->
            cursor = lista.obtenerNodo(indice);
            indice ++;
        }
        else{
            cursor = cursor.getSig();
            indice ++;
        }
    }

    @Override
    public void modificarDato(T dato) {
    if (cursor == null) 
        throw new ExcepcionNoHayDato("No hay dato para modificar.");
    
    cursor.setDato(dato);
    }

    @Override
    /**
     * Elimina el nodo donde esta el cursor, y mueve el cursor al nodo siguiente
     *si el nodo eliminado es el ultimo el cursor se mueve al anterior
     * @param dato  
     */
    public T eliminar() {
        if (cursor == null) {
            throw new ExcepcionNoHayDato("No hay dato para eliminar.");
        }

        T datoEliminado = cursor.getDato();
        Nodo<T> siguiente = cursor.getSig();
        Nodo<T> anterior = cursor.getAnt();
        lista.eliminar(indice);

        cursor = siguiente;

        return datoEliminado;
    }
}
