package org.ayed.tda.diccionario;

import org.ayed.tda.iterador.Iterador;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.tupla.Tupla;
import org.ayed.tda.vector.VectorEstatico;

/**
 * Diccionario asociativo (clave, valor) que NO
 * mantiene necesariamente el orden de los datos.
 * Está implementado con un hash abierto.
 *
 * @param <C> El tipo de dato de la clave.
 *            Este tipo debe implementar el método {@code equals}
 *            e, idealmente, el método {@code hashCode}.
 * @param <V> El tipo de dato del valor.
 *            Este tipo no necesita ser comparable obligatoriamente,
 *            pero puede ser útil para el usuario si se decide
 *            implementar métodos para consultar si un valor está
 *            en el diccionario.
 */
public class Diccionario<C, V> {
    private VectorEstatico<Lista<Tupla<C, V>>> datos;
    private static final double FACTOR_DEFAULT = 0.8;
    private double factorDeCarga;
    private int tamanioTabla;
    private int cantidadDatos;

    /**
     * Función de hash. Obtiene el hash de la clave.
     *
     * @param clave Clave a hashear.
     * @return el hash.
     */
    private int hashear(C clave) {
        int resultado;
        if (clave == null) {
            resultado = 0;
        } else {
            int hash = clave.hashCode();
            resultado = hash ^ (hash >>> 16);
        }
        return resultado;
    }

    /**
     * Obtiene el índice de la tabla para la clave.
     *
     * @param clave Clave a acceder.
     * @return el índice de la clave.
     */
    private int obtenerIndice(C clave) {
        return hashear(clave) % tamanioTabla;
    }

    /**
     * Calcula el tamaño de la tabla.
     * Debe ser el primer número primo que permita guardar
     * la cantidad de datos deseada, según el factor de
     * carga a utilizar.
     *
     * @param tamanio Cantidad de datos a guardar.
     *                Ya validado.
     * @return el tamaño de la tabla.
     */
    private int calcularTamanioTabla(int tamanio) {
        double tamanioTablaNoPrimoDecimal;

        if (factorDeCarga != FACTOR_DEFAULT) {
            tamanioTablaNoPrimoDecimal = ((double) tamanio / factorDeCarga);
        }
        else{
            tamanioTablaNoPrimoDecimal = ((double) tamanio / FACTOR_DEFAULT);
        }
        int tamaioTablaNoPrimo = (int) Math.ceil(tamanioTablaNoPrimoDecimal);
        int tamanioTablaPrimo;

        if (esPrimo(tamaioTablaNoPrimo) == true){
            tamanioTablaPrimo = tamaioTablaNoPrimo;
        }
        else{
            tamanioTablaPrimo = primoSuperiorMasCercano(tamaioTablaNoPrimo);
        }

        return tamanioTablaPrimo;
    }
    
    /**
     * Verifica si un numero es primo o no.
     * 
     * @param numero 	Numero a chequar si es perimo
     * @return Devuelve true si el numero es primo y false sino.
     */
    private boolean esPrimo(int numero) {
        boolean esPrimo = true;
        int contador = 2;

        if (numero == 1){
            esPrimo = false;
        }

        while (esPrimo == true && contador < numero){
            if (numero % contador == 0){
                esPrimo = false;
            }
            else{
                contador++;
            }
        }

        return esPrimo;
    }
    
    /**
     * Obtiene el numero primo superior mas cercano del numero que recibe por parametro.
     * 
     * @param numero 	Número no primo de referencia
     * @return Devuelve el primo superior mas cercano al numero recibido
     */
    private int primoSuperiorMasCercano(int numero) {
        int primoPosterior = numero + 1;

        while (!esPrimo(primoPosterior)) {
            primoPosterior++;
        }

        return primoPosterior;
    }

    /**
     * Constructor.
     * <p>
     * NOTA: El tamaño de la tabla debe ser el primer número
     * primo que permita guardar la cantidad de datos deseada,
     * según el factor de carga a utilizar.
     *
     * @param tamanio       Cantidad de datos a guardar.
     *                      Debe ser positivo.
     * @param factorDeCarga Factor de carga a utilizar.
     *                      Debe estar entre 0 y 1.
     * @throws ExcepcionDiccionario si el tamaño o el factor
     *                              de carga no es válido.
     */
    public Diccionario(int tamanio, double factorDeCarga) {
        if (tamanio < 0) {
            throw new ExcepcionDiccionario("El tamaño debe ser positivo");
        }
        if (factorDeCarga < 0 || factorDeCarga > 1) {
            throw new ExcepcionDiccionario("El factor de carga debe estar entre 0 y 1");
        }
        this.cantidadDatos = 0;
        this.factorDeCarga = factorDeCarga;
        this.tamanioTabla = calcularTamanioTabla(tamanio);
        datos = new VectorEstatico<>(tamanioTabla);
        for (int i = 0; i < tamanioTabla; i++){
            datos.agregar(new Lista<>(), i);
        }
    }

    /**
     * Constructor. Usa el factor de carga por defecto.
     *
     * @param tamanio Cantidad de datos a guardar.
     *                Debe ser positivo.
     * @throws ExcepcionDiccionario si el tamaño no es válido.
     */
    public Diccionario(int tamanio) {
        if (tamanio < 0) {
            throw new ExcepcionDiccionario("El tamaño debe ser positivo");
        }
        this.cantidadDatos = 0;
        this.factorDeCarga = FACTOR_DEFAULT;
        this.tamanioTabla = calcularTamanioTabla(tamanio);
        datos = new VectorEstatico<>(tamanioTabla);
        for (int i = 0; i < tamanioTabla; i++){
            datos.agregar(new Lista<>(), i);
        }
    }

    /**
     * Constructor de copia de Diccionario.
     *
     * @param diccionario Diccionario a copiar.
     *                    No puede ser nulo.
     * @throws ExcepcionDiccionario si el diccionario es nulo.
     */
    public Diccionario(Diccionario<C, V> diccionario) {
        if (diccionario == null) {
            throw new ExcepcionDiccionario("El diccionario a copiar no puede ser nulo");
        }
        
        this.factorDeCarga = diccionario.factorDeCarga;
        this.tamanioTabla = diccionario.tamanioTabla;
        datos = new VectorEstatico<>(tamanioTabla);
        for (int i = 0; i < tamanioTabla; i++) {
            datos.agregar(new Lista<>(diccionario.datos.dato(i)));
        }
        cantidadDatos = diccionario.cantidadDatos;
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
        boolean insertado = false;
        V valorAnterior = null;
        Tupla<C, V> tuplaAgregar = new Tupla<>(clave, valor);
        int posicion = obtenerIndice(clave);
        int contadorLista = 0;

        while (insertado == false && contadorLista < datos.dato(posicion).tamanio()) {
            if (datos.dato(posicion).dato(contadorLista).clave() == clave){
                valorAnterior = datos.dato(posicion).dato(contadorLista).valor();
                datos.dato(posicion).modificarDato(tuplaAgregar, contadorLista);
                insertado = true;
            }
            else{
                contadorLista++;
            }
        }
        if (insertado == false) {
            datos.dato(posicion).agregar(tuplaAgregar);
            cantidadDatos++;
            insertado = true;
        }
        return valorAnterior;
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
        boolean eliminado = false;
        V valorEliminado = null;
        int posicion = obtenerIndice(clave);
        int contadorLista = 0;

        while (eliminado == false && contadorLista < datos.dato(posicion).tamanio()) {
            if (datos.dato(posicion).dato(contadorLista).clave() == clave){
                valorEliminado = datos.dato(posicion).dato(contadorLista).valor();
                datos.dato(posicion).eliminar(contadorLista);
                cantidadDatos--;
                eliminado = true;
            }
            else{
                contadorLista++;
            }
        }
        return valorEliminado;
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
        boolean encontrado = false;
        V valorBuscado = null;
        int posicion = obtenerIndice(clave);
        int contadorLista = 0;

        while (encontrado == false && contadorLista < datos.dato(posicion).tamanio()) {
            if (datos.dato(posicion).dato(contadorLista).clave() == clave){
                valorBuscado = datos.dato(posicion).dato(contadorLista).valor();
                encontrado = true;
            }
            else{
                contadorLista++;
            }
        }
        return valorBuscado;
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
        return (cantidadDatos == 0);
    }

    /**
     * Obtiene una lista de todos los valores.
     * Este método es para testear el TDA, no
     * utilizar en el proyecto.
     *
     * @return los valores.
     */
    public Lista<V> valores() {
        Lista<V> valores = new Lista<>();
        Iterador<Tupla<C, V>> iterador;
        for (int i = 0; i < tamanioTabla; i++) {
            iterador = this.datos.dato(i).iterador();
            while (iterador.haySiguiente()) {
                valores.agregar(iterador.dato().valor());
                iterador.siguiente();
            }
        }
        return valores;
    }
}
