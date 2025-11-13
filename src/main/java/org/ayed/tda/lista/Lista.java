package org.ayed.tda.lista;

import java.io.EOFException;

import org.ayed.tda.iterador.ExcepcionNoHayDato;
import org.ayed.tda.iterador.Iterador;

public class Lista<T> {
    Nodo<T> primero;
    Nodo<T> ultimo;
    int cantidadDatos;

    /**
     * Constructor de Lista.
     */
    public Lista() {
        this.primero = null;
        this.ultimo = null;
        cantidadDatos = 0;
    }

    /**
     * Constructor de copia de Lista.
     *
     * @param lista Lista a copiar.
     *              No puede ser nula.
     * @throws ExcepcionLista si la lista es nula.
     */
    public Lista(Lista<T> lista) {
        if(lista == null)
            throw new ExcepcionLista("No se paso una lista valida");
        
        Nodo<T> visitado = lista.getPrimero();
        while (visitado != null) {
            agregar(visitado.getDato());
            visitado = visitado.getSig();
        }
    }

    /**
     * Agrega un dato al final de la lista.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);

        if (vacio() == true){ // Caso 1: Alta al principio
            nuevoNodo.setSig(primero);
            primero = nuevoNodo;
            ultimo = nuevoNodo;
        }
        else { // Caso 2: Alta al final
            nuevoNodo.setAnt(ultimo);
            ultimo.setSig(nuevoNodo);
            ultimo = nuevoNodo;
        }
        cantidadDatos ++;
    }

    /**
     * Agrega un dato a la lista en el índice indicado.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> 0 -> 1 -> 5 -> 3
     * agregar(4, 1);
     * >> 0 -> 4 -> 1 -> 5 -> 3
     * }
     * </pre>
     *
     * @param dato   Dato a agregar.
     * @param indice Índice en el que se inserta el dato.
     *               No puede ser negativo.
     *               No puede ser mayor que el tamaño de la lista.
     * @throws ExcepcionLista si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if (indice < 0 || indice > cantidadDatos) {
            throw new ExcepcionLista("Indice no valido");
        }
        Nodo<T> nuevoNodo = new Nodo<>(dato);

        if (indice == 0) { // Caso 1: Alta al principio
            nuevoNodo.setSig(primero);
            primero = nuevoNodo;
            if (ultimo == null) {
                ultimo = nuevoNodo;
            }
        }
        else if(indice == cantidadDatos) { // Caso 2: Alta al final
            nuevoNodo.setAnt(ultimo);
            ultimo.setSig(nuevoNodo);
            ultimo = nuevoNodo;
        }
        else{ // Caso 3: Alta al medio (indice < cantidad)
            Nodo<T> anterior = obtenerNodo(indice).getAnt();
            Nodo<T> siguiente = anterior.getSig();
            nuevoNodo.setAnt(anterior);
            nuevoNodo.setSig(siguiente);
            anterior.setSig(nuevoNodo);
            siguiente.setAnt(nuevoNodo);
        }
        cantidadDatos++;
    }

    /**
     * Elimina el último dato de la lista
     *
     * @return el dato eliminado.
     * @throws ExcepcionLista si la lista está vacía.
     */
    public T eliminar() {
        verificarPosicionExistente(cantidadDatos - 1);
        T datoEliminado = ultimo.getDato();
        if(cantidadDatos == 1){
            ultimo = null;
            primero = null;
        }
        else{
            Nodo<T> anteultimo = ultimo.getAnt();
            anteultimo.setSig(null);
            ultimo = anteultimo;
        }
        cantidadDatos --;
        return datoEliminado;
    }

    /**
     * Verifica que la posicion sea valida 
     *
     * @param posicion
     * @throws ExcepcionLista si la posicion es menor que 0 o mayor que la cantidad de datos
     */
    private void verificarPosicion(int posicion){
        if(cantidadDatos == 0)
            throw new ExcepcionLista("La lista esta vacia");
        else if(posicion > cantidadDatos || posicion < 0)
            throw new ExcepcionLista("La posicion ingresada no es valida");
    }

    /**
     * Verifica que la posicion sea valida 
     *
     * @param posicion
     * @throws ExcepcionLista si la posicion es menor que 0 o mayor/igual que la cantidad de datos
     */
    private void verificarPosicionExistente(int posicion){
        if(cantidadDatos == 0)
            throw new ExcepcionLista("La lista esta vacia");
        else if(posicion >= cantidadDatos || posicion < 0)
            throw new ExcepcionLista("La posicion ingresada no es valida");
    }

     /**
     *Devuelve el nodo en la posicion ingresada, si esta es valida 
     *
     * @param posicion
     * @return nodo
     */
    public Nodo<T> obtenerNodo(int posicion){
        verificarPosicionExistente(posicion);
        Nodo<T> buscado = primero;
        for(int i = 0; i < posicion; i ++){
            buscado = buscado.getSig();
        }
        return buscado;
    }

    /**
     * Elimina el dato de la lista en el índice indicado por parámetro.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> 0 -> 1 -> 5 -> 3
     * eliminar(1);
     * >> 0 -> 5 -> 3
     * }
     * </pre>
     *
     * @param indice Índice del dato a eliminar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño de la lista.
     * @return el dato eliminado.
     */
    public T eliminar(int indice) {
        verificarPosicionExistente(indice);
    
        Nodo<T> basura = obtenerNodo(indice);
        Nodo<T> anterior = basura.getAnt();
        Nodo<T> siguiente = basura.getSig();
    
        if(cantidadDatos == 1){
            ultimo = null;
            primero = null;
        } 
        else if(basura == primero){
            siguiente.setAnt(null);
            primero = primero.getSig();
        }
        else if(basura == ultimo){
            anterior.setSig(null);
            ultimo = ultimo.getAnt();
        }
        else{
           anterior.setSig(siguiente);
           siguiente.setAnt(anterior);
        }
        cantidadDatos --;

        return basura.getDato();
    }

    /**
     * Obtiene el dato de la lista en el índice indicado.
     *
     * @param indice Índice del dato a obtener.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño de la lista.
     * @return el dato en el índice indicado.
     * @throws ExcepcionLista si el índice no es válido.
     */
    public T dato(int indice) {
        verificarPosicionExistente(indice);
        Nodo<T> buscado = obtenerNodo(indice);
        return buscado.getDato();
    }

    /**
     * Modifica el dato de la lista en el índice indicado
     * por el dato indicado por parámetro.
     *
     * @param indice Índice del dato a modificar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño de la lista.
     * @throws ExcepcionLista si el índice no es válido.
     */
    public void modificarDato(T dato, int indice) {
        verificarPosicionExistente(indice);
        Nodo<T> nodoModificado = obtenerNodo(indice);
        nodoModificado.setDato(dato);
    }

    /**
     * Obtiene el tamaño de la lista.
     *
     * @return el tamaño de la lista.
     */
    public int tamanio() {
        return cantidadDatos;
    }

    /**
     * Evalúa si la lista está vacía.
     *
     * @return true si la lista está vacía.
     */
    public boolean vacio() {
        if(cantidadDatos == 0)
            return true;
        else
            return false;
    }

    /**
     * Obtiene un iterador bidireccional posicionado
     * en el primer dato de la lista.
     *
     * @return el iterador.
     * @see Iterador
     */
    public Iterador<T> iterador() {
        return new IteradorLista<>(this);
    }

    /**
     * Obtiene un iterador bidireccional posicionado
     * en el índice indicado por parámetro.
     *
     * @param indice Índice del nodo inicial del iterador.
     *               No puede ser negativo.
     *               No puede ser mayor que el tamaño de la lista.
     * @return el iterador.
     * @throws ExcepcionLista si el índice no es válido.
     * @see Iterador
     */
    public Iterador<T> iterador(int indice) {
        if (indice < 0 || indice > tamanio())
            throw new ExcepcionLista("Índice fuera de rango.");
        return new IteradorLista<>(this, indice);
    }

    /**
     *
     * @return primero
     */
    public Nodo<T> getPrimero(){
        return primero;
    }

     /**
     *
     * @return ultimo
     */
    public Nodo<T> getUltimo(){
        return ultimo;
    }

    public void mostrar(){
        Nodo<T> recorrido = primero;
        while(recorrido != null){
            System.out.println(recorrido.getDato());
            recorrido = recorrido.getSig();
        }
    }
}
