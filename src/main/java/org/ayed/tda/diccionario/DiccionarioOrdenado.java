package org.ayed.tda.diccionario;

import org.ayed.tda.comparador.Comparador;
import org.ayed.tda.lista.Cola;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.tupla.Tupla;

/**
 * Diccionario asociativo (clave, valor) que mantiene
 * el orden de los datos en base a su clave y al
 * comparador utilizado. Está implementado con un
 * árbol binario de búsqueda no balanceado.
 *
 * @param <C> El tipo de dato de la clave.
 *            Este tipo debe ser comparable.
 * @param <V> El tipo de dato del valor.
 *            Este tipo no necesita ser comparable obligatoriamente,
 *            pero puede ser útil para el usuario si se decide
 *            implementar métodos para consultar si un valor está
 *            en el diccionario.
 */
public class DiccionarioOrdenado<C, V> {
    private Nodo<C, V> raiz;
    private Comparador<C> comparador;
    private int cantidadDatos;

    /**
     * Constructor.
     *
     * @param comparador Comparador a utilizar.
     *                   No puede ser nulo.
     * @throws ExcepcionDiccionario si el comparador es nulo.
     */
    public DiccionarioOrdenado(Comparador<C> comparador) {
        if (comparador == null) {
            throw new ExcepcionDiccionario("El comparador no puede ser nulo.");
        }
        this.comparador = comparador;
        this.raiz = null;
        this.cantidadDatos = 0;
    }

    /**
     * Constructor de copia de DiccionarioOrdenado.
     * <p>
     * TIP: Implementar un método que clone un subárbol.
     *
     * @param diccionarioOrdenado Diccionario a copiar.
     *                            No puede ser nulo.
     * @throws ExcepcionDiccionario si el diccionario es nulo.
     */
    public DiccionarioOrdenado(DiccionarioOrdenado<C, V> diccionarioOrdenado) {
        if (diccionarioOrdenado == null) {
            throw new ExcepcionDiccionario("El diccionario no puede ser nulo.");
        }
        this.comparador = diccionarioOrdenado.comparador;
        this.raiz = copiarSubarbol(diccionarioOrdenado.raiz, null);
        this.cantidadDatos = diccionarioOrdenado.cantidadDatos;
    }

    /**
     * Copia un subárbol a partir de un nodo dado.
     *
     * @param nodo  	Nodo inicial del subárbol.
     * @param padre 	Nodo padre del nuevo nodo.
     * @return El nuevo nodo copiado.
     */
    private Nodo<C, V> copiarSubarbol(Nodo<C, V> nodo, Nodo<C, V> padre) {
        if (nodo == null) {
            return null;
        }
        Nodo<C, V> nuevoNodo = new Nodo<>(nodo.clave, nodo.valor, padre, null, null);
        nuevoNodo.hijoIzquierdo = copiarSubarbol(nodo.hijoIzquierdo, nuevoNodo);
        nuevoNodo.hijoDerecho = copiarSubarbol(nodo.hijoDerecho, nuevoNodo);
        return nuevoNodo;
    }
    
    /**
     * Obtiene el sucesor inmediato del nodo.
     *
     * @param nodo Nodo inicial.
     * @return el sucesor inmediato.
     */
    private Nodo<C, V> obtenerSucesorInmediato(Nodo<C, V> nodo) {
        if (nodo == null)
            return null;
        Nodo<C, V> actual = nodo;
        while (actual.hijoIzquierdo != null) {
            actual = actual.hijoIzquierdo;
        }
        return actual;
    }

    /**
     * Agrega un mapeo {clave, valor} al diccionario.
     * Si ya existía la clave en el diccionario, reemplaza
     * el valor anterior y lo devuelve.
     *
     * @param clave Clave a agregar.
     * @param valor Valor a agregar.
     * @return el valor anterior. Si no había un valor
     * anterior, devuelve null.
     */
    public V agregar(C clave, V valor) {
        if (clave == null) {
            throw new ExcepcionDiccionario("La clave no puede ser nula.");
        }
        if (valor == null) {
            throw new ExcepcionDiccionario("El valor no puede ser nulo.");
        }

        Nodo<C, V> nodoActual = raiz;
        Nodo<C, V> nodoPadre = null;

        while (nodoActual != null) {
            int comparacion = comparador.comparar(clave, nodoActual.clave);
            if (comparacion == 0) {
                // Clave ya existe, reemplaza valor.
                V valorAnterior = nodoActual.valor;
                nodoActual.valor = valor;
                return valorAnterior;
            } else if (comparacion < 0) {
                nodoPadre = nodoActual;
                nodoActual = nodoActual.hijoIzquierdo;
            } else {
                nodoPadre = nodoActual;
                nodoActual = nodoActual.hijoDerecho;
            }
        }

        // Crea nuevo nodo
        Nodo<C, V> nuevoNodo = new Nodo<>(clave, valor, nodoPadre);
        if (nodoPadre == null) {
            // Arbol vacio, nuevo nodo es la raiz
            raiz = nuevoNodo;
        } else if (comparador.comparar(clave, nodoPadre.clave) < 0) {
            nodoPadre.hijoIzquierdo = nuevoNodo;
        } else {
            nodoPadre.hijoDerecho = nuevoNodo;
        }
        cantidadDatos++;
        return null;
    }

    /**
     * Elimina un mapeo {clave, valor} del diccionario,
     * si existe. Si no existe, el diccionario queda en
     * el mismo estado.
     * <p>
     * NOTA: Para eliminar nodos interiores, se utiliza
     * el sucesor inmediato.
     *
     * @param clave Clave a eliminar.
     * @return el valor eliminado. Si no se eliminó
     * un valor, devuelve null.
     */
    public V eliminar(C clave) {
        if (clave == null) {
            throw new ExcepcionDiccionario("La clave no puede ser nula.");
        }

        Nodo<C, V> nodoActual = raiz;

        while (nodoActual != null) {
            int comparacion = comparador.comparar(clave, nodoActual.clave);

            if (comparacion == 0) {
                V valorEliminado = nodoActual.valor;

                // Caso 1: sin hijos
                if (nodoActual.hijoIzquierdo == null && nodoActual.hijoDerecho == null) {
                    reemplazarEnPadre(nodoActual, null);
                }

                // Caso 2: un solo hijo
                else if (nodoActual.hijoIzquierdo == null || nodoActual.hijoDerecho == null) {
                    Nodo<C, V> hijoUnico = (nodoActual.hijoIzquierdo != null)
                            ? nodoActual.hijoIzquierdo
                            : nodoActual.hijoDerecho;
                    reemplazarEnPadre(nodoActual, hijoUnico);
                }

                // Caso 3: dos hijos
                else {
                    Nodo<C, V> sucesor = obtenerSucesorInmediato(nodoActual.hijoDerecho);

                    // Guarda clave y valor del sucesor
                    nodoActual.clave = sucesor.clave;
                    nodoActual.valor = sucesor.valor;

                    // Elimina el sucesor (tiene 0 o 1 hijo)
                    eliminarNodoCon0o1Hijo(sucesor);
                }

                cantidadDatos--;
                return valorEliminado;
            }

            // Avanza a izquierda o derecha
            if (comparacion < 0) {
                nodoActual = nodoActual.hijoIzquierdo;
            } else {
                nodoActual = nodoActual.hijoDerecho;
            }
        }

        return null; // Clave no encontrada
    }

    private void reemplazarEnPadre(Nodo<C, V> nodo, Nodo<C, V> nuevoHijo) {
        if (nodo.padre == null) {
            raiz = nuevoHijo;
        } else if (nodo.padre.hijoIzquierdo == nodo) {
            nodo.padre.hijoIzquierdo = nuevoHijo;
        } else {
            nodo.padre.hijoDerecho = nuevoHijo;
        }

        if (nuevoHijo != null) {
            nuevoHijo.padre = nodo.padre;
        }
    }

    private void eliminarNodoCon0o1Hijo(Nodo<C, V> nodo) {
        Nodo<C, V> hijo = (nodo.hijoIzquierdo != null) ? nodo.hijoIzquierdo : nodo.hijoDerecho;
        reemplazarEnPadre(nodo, hijo);
    }

    /**
     * Obtiene un mapeo {clave, valor} del diccionario,
     * si existe.
     *
     * @param clave Clave a buscar.
     * @return el valor buscado. Si no existe, devuelve
     * null.
     */
    public V obtenerValor(C clave) {
        if (clave == null) {
            throw new ExcepcionDiccionario("La clave no puede ser nula.");
        }

        Nodo<C, V> nodoActual = raiz;
        while (nodoActual != null) {
            int comparacion = comparador.comparar(clave, nodoActual.clave);
            if (comparacion == 0) {
                return nodoActual.valor; // Clave encontrada
            } else if (comparacion < 0) {
                nodoActual = nodoActual.hijoIzquierdo; // Busca en el subarbol izquierdo
            } else {
                nodoActual = nodoActual.hijoDerecho; // Busca en el subarbol derecho
            }
        }
        return null; // Clave no encontrada
    }

    /**
     * Devuelve el recorrido inorder del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> inorder() {
        Lista<Tupla<C, V>> recorrido = new Lista<>();
        inorderRecursivo(raiz, recorrido);
        return recorrido;
    }
    
    /**
     * Método recursivo para realizar el recorrido inorder.
     *
     * @param nodo      	Nodo actual.
     * @param recorrido 	Lista donde se almacenan las tuplas (clave, valor).
     */
    private void inorderRecursivo(Nodo<C, V> nodo, Lista<Tupla<C, V>> recorrido) {
        if (nodo != null) {
            inorderRecursivo(nodo.hijoIzquierdo, recorrido);
            recorrido.agregar(new Tupla<>(nodo.clave, nodo.valor));
            inorderRecursivo(nodo.hijoDerecho, recorrido);
        }
    }

    /**
     * Devuelve el recorrido preorder del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> preorder() {
        Lista<Tupla<C, V>> recorrido = new Lista<>();
        preorderRecursivo(raiz, recorrido);
        return recorrido;
    }
    
    /**
     * Método recursivo para realizar el recorrido preorder.
     *
     * @param nodo      	Nodo actual.
     * @param recorrido 	Lista donde se almacenan las tuplas (clave, valor).
     */
    private void preorderRecursivo(Nodo<C, V> nodo, Lista<Tupla<C, V>> recorrido) {
        if (nodo != null) {
            recorrido.agregar(new Tupla<>(nodo.clave, nodo.valor));
            preorderRecursivo(nodo.hijoIzquierdo, recorrido);
            preorderRecursivo(nodo.hijoDerecho, recorrido);
        }
    }

    /**
     * Devuelve el recorrido postorder del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> postorder() {
        Lista<Tupla<C, V>> recorrido = new Lista<>();
        postorderRecursivo(raiz, recorrido);
        return recorrido;
    }
    
    /**
     * Método recursivo para realizar el recorrido postorder.
     *
     * @param nodo      	Nodo actual.
     * @param recorrido 	Lista donde se almacenan las tuplas (clave, valor).
     */
    private void postorderRecursivo(Nodo<C, V> nodo, Lista<Tupla<C, V>> recorrido) {
        if (nodo != null) {
            postorderRecursivo(nodo.hijoIzquierdo, recorrido);
            postorderRecursivo(nodo.hijoDerecho, recorrido);
            recorrido.agregar(new Tupla<>(nodo.clave, nodo.valor));
        }
    }

    /**
     * Devuelve el recorrido en ancho del árbol.
     *
     * @return el recorrido.
     */
    public Lista<Tupla<C, V>> ancho() {
        Lista<Tupla<C, V>> recorrido = new Lista<>();
        if (raiz == null) {
            return recorrido; 
        }
        Cola<Nodo<C, V>> cola = new Cola<>();
        cola.agregar(raiz); 

        while (!cola.vacio()) {
            Nodo<C, V> nodoActual = cola.eliminar();
            recorrido.agregar(new Tupla<>(nodoActual.clave, nodoActual.valor));

            // Agrega los hijos a la cola si existen
            if (nodoActual.hijoIzquierdo != null) {
                cola.agregar(nodoActual.hijoIzquierdo);
            }
            if (nodoActual.hijoDerecho != null) {
                cola.agregar(nodoActual.hijoDerecho);
            }
        }
        return recorrido;
    }

    /**
     * Obtiene el tamaño del diccionario.
     *
     * @return el tamaño del diccionario.
     */
    public int tamanio() {
        return cantidadDatos;
    }

    /**
     * Evalúa si el diccionario está vacío.
     *
     * @return true si el diccionario está vacío.
     */
    public boolean vacio() {
        return cantidadDatos == 0;
    }
}
