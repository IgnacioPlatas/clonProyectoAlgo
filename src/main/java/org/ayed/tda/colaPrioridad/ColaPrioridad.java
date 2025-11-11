package org.ayed.tda.colaPrioridad;

import org.ayed.tda.comparador.Comparador;
import org.ayed.tda.vector.Vector;

public class ColaPrioridad<T> {
    // NOTA: Implementar el vector con factor-of-two
    // para tener complejidades logarítmicas.
    private Vector<T> datos;
    private Comparador<T> comparador;

    /**
     * Constructor de ColaPrioridad.
     *
     * @param comparador Comparador a utilizar.
     *                   No puede ser nulo.
     * @throws ExcepcionColaPrioridad si el comparador es nulo.
     */
    public ColaPrioridad(Comparador<T> comparador) {
        if (comparador == null)
            throw new ExcepcionColaPrioridad("El comparador no puede ser nulo.");
        this.datos = new Vector<>();
        this.comparador = comparador;

    }

    /**
     * Constructor de copia de ColaPrioridad.
     *
     * @param colaPrioridad Cola a copiar.
     *                      No puede ser nula.
     * @throws ExcepcionColaPrioridad si la cola es nula.
     */
    public ColaPrioridad(ColaPrioridad<T> colaPrioridad) {
        if (colaPrioridad == null)
            throw new ExcepcionColaPrioridad("La cola a copiar no es valida");

        this.datos = new Vector<>();
        this.comparador = colaPrioridad.comparador;

        for (int i = 0; i < colaPrioridad.datos.tamanio(); i++) {
            agregar(colaPrioridad.elemento(i));
        }
    }

    /**
     * Reordena el Heap para mantener el invariante.
     * Desplaza datos hacia arriba, comparando el dato actual
     * con su padre, hasta cumplir con el invariante.
     * Inicia en el último dato del vector.
     */
    private void heapificarHaciaArriba() {
        int hijo = datos.tamanio() - 1;
        while (hijo > 0) {
            int padre = (hijo - 1) / 2; // Indice del padre
            T datoHijo = datos.dato(hijo);
            T datoPadre = datos.dato(padre);

            // Si el hijo es mayor que el padre, intercambia
            if (comparador.comparar(datoHijo, datoPadre) > 0) {
                intercambiar(hijo, padre);
                hijo = padre; // Sube al padre
            } else {
                break; // Ya esta ordenado
            }
        }
    }

    /**
     * Reordena el Heap para mantener el invariante.
     * Desplaza datos hacia abajo, comparando el dato actual
     * con el hijo con mayor prioridad, hasta cumplir con el
     * invariante. Inicia en el primer dato del vector.
     */
    private void heapificarHaciaAbajo() {
        int padre = 0; // Empieza desde la raíz
        int tamaño = datos.tamanio();

        while (true) {
            int hijoIzquierdo = 2 * padre + 1;
            int hijoDerecho = 2 * padre + 2;
            int hijoMayor = padre;

            // Busca el hijo izquierdo mayor a el padre
            if (hijoIzquierdo < tamaño && comparador.comparar(datos.dato(hijoIzquierdo), datos.dato(hijoMayor)) > 0) {
                hijoMayor = hijoIzquierdo;
            }

            // Busca el hijo derecho mayor a el padre
            if (hijoDerecho < tamaño && comparador.comparar(datos.dato(hijoDerecho), datos.dato(hijoMayor)) > 0) {
                hijoMayor = hijoDerecho;
            }

            if (hijoMayor == padre) {
                break; // Ya esta ordenado
            }

            intercambiar(padre, hijoMayor);
            padre = hijoMayor; // Baja al hijo
        }
    }
    
    /**
     * Intercambia dos elementos en el vector.
     */
    private void intercambiar(int i, int j) {
        T temp = datos.dato(i);
        datos.modificarDato(datos.dato(j), i);
        datos.modificarDato(temp, j);
    }

    /**
     * Agrega el dato a la cola, manteniendo el invariante
     * del Heap.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
        datos.agregar(dato);
        heapificarHaciaArriba(); // Reordena hacia arriba
    }

    /**
     * Elimina el siguiente dato de la cola (mayor prioridad),
     * manteniendo el invariante del Heap.
     *
     * @return el dato con mayor prioridad en la cola.
     * @throws ExcepcionColaPrioridad si la cola está vacía.
     */
    public T eliminar() {
        if (vacio()) {
            throw new ExcepcionColaPrioridad("La cola está vacía.");
        }

        T raiz = datos.dato(0);
        T ultimo = datos.dato(datos.tamanio() - 1);

        // Mueve el último dato a la raíz
        datos.modificarDato(ultimo, 0);
        datos.eliminar(datos.tamanio() - 1); // Elimina el último dato
        heapificarHaciaAbajo(); // Reordena hacia abajo desde la raíz
        return raiz;
    }

    /**
     * Obtiene el siguiente dato de la cola (mayor prioridad).
     *
     * @return el dato con mayor prioridad en la cola.
     * @throws ExcepcionColaPrioridad si la cola está vacía.
     */
    public T siguiente() {
        if (vacio()) {
            throw new ExcepcionColaPrioridad("La cola está vacía.");
        }
        return datos.dato(0); // Retorna el dato en la raíz
    }

    /**
     * Obtiene el tamaño de la cola.
     *
     * @return el tamaño de la cola.
     */
    public int tamanio() {
        return datos.tamanio();
    }

    /**
     * Evalúa si la cola está vacía.
     *
     * @return true si la cola está vacía.
     */
    public boolean vacio() {
        return datos.tamanio() == 0;
    }
    
    /**
     * Indica un dato según el índice.
     * 
     * @param indice	Índice donde buscar el dato.
     * @return El dato en el indice dado
     */
    public T elemento(int indice) {
        if (indice < 0 || indice >= datos.tamanio())
            throw new ExcepcionColaPrioridad("El indice no es valido");
        return datos.dato(indice);
    }
}
