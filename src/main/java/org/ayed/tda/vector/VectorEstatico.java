package org.ayed.tda.vector;

public class VectorEstatico<T> {
    private T[] datos;
    private int tamanioFisico;
    private int tamanioLogico;

    /**
     * Constructor de Vector Estático.
     *
     * @param tamanio Tamaño físico del vector.
     *                No puede ser negativo.
     * @throws ExcepcionVector si el tamaño físico es negativo.
     */
    @SuppressWarnings("unchecked")
    public VectorEstatico(int tamanio) {
        if(tamanio < 0) {
        	throw new ExcepcionVector("El tamaño del vector no puede ser negativo.");
        }
        
        this.tamanioFisico = tamanio;
        this.tamanioLogico = 0;
        this.datos = (T[]) new Object[tamanioFisico];
    }

    /**
     * Constructor de copia de Vector Estático.
     *
     * @param vectorEstatico Vector a copiar.
     *                       No puede ser nulo.
     * @throws ExcepcionVector si el vector es nulo.
     */
    @SuppressWarnings("unchecked")
    public VectorEstatico(VectorEstatico<T> vectorEstatico) {
    	if (vectorEstatico == null) {
        	throw new ExcepcionVector("El tamaño del vector no puede ser nulo.");
        }
    	
    	this.tamanioFisico = vectorEstatico.tamanioFisico;
    	this.tamanioLogico = vectorEstatico.tamanioLogico;
    	this.datos = (T[]) new Object[tamanioFisico];
    	
    	for (int i = 0; i < tamanioLogico; i++) {
    		this.datos[i] = vectorEstatico.datos[i];
    	}
    }

    /**
     * Agrega un dato al final del vector.
     *
     * @param dato Dato a agregar.
     * @throws ExcepcionVector si el vector está lleno.
     */
    public void agregar(T dato) {
        if (tamanioLogico >= tamanioFisico) {
        	throw new ExcepcionVector("El vector esta lleno.");
        }
        
        datos[tamanioLogico] = dato;
        
        tamanioLogico++;
    }

    /**
     * Agrega un dato al vector en el índice indicado.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> [1, 3, 2, 7, 0]
     * agregar(9, 2);
     * >> [1, 3, 9, 2, 7, 0]
     * }
     * </pre>
     *
     * @param dato   Dato a agregar.
     * @param indice Índice en el que se inserta el dato.
     *               No puede ser negativo.
     *               No puede ser mayor que el tamaño del vector.
     * @throws ExcepcionVector si el vector está lleno,
     *                         o si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
        if (indice < 0) {
        	throw new ExcepcionVector("El indice es menor a 0.");
        } else if (indice > tamanioLogico) {
        	throw new ExcepcionVector("El indice es mayor al tamaño del vector.");
        }
        
        if (tamanioLogico >= tamanioFisico) {
        	throw new ExcepcionVector("El vector esta lleno.");
        }
        
        int i = tamanioLogico;
        
        while (i > indice) {
        	datos[i] = datos[i - 1];
        	i--;
        }
        
        datos[indice] = dato;
        
        tamanioLogico++;
    }

    /**
     * Elimina el último dato del vector.
     *
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío.
     */
    public T eliminar() {
        if (vacio()) {
        	throw new ExcepcionVector("El vector esta vacio.");
        }
        
        T valorEliminado = datos[tamanioLogico - 1];
        
        tamanioLogico--;
        
        return valorEliminado;
    }

    /**
     * Elimina el dato del vector en el índice indicado.
     * <p>
     * Ejemplo:
     * <pre>
     * {@code
     * >> [1, 3, 2, 7, 0]
     * eliminar(1);
     * >> [1, 2, 7, 0]
     * }
     * </pre>
     *
     * @param indice Índice del dato a eliminar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @return el dato eliminado.
     * @throws ExcepcionVector si el vector está vacío,
     *                         o si el índice no es válido.
     */
    public T eliminar(int indice) {
    	if (vacio()) {
        	throw new ExcepcionVector("El vector esta vacio.");
        }
    	
        if (indice < 0) {
        	throw new ExcepcionVector("El indice es menor a 0.");
        } else if (indice >= tamanioLogico) {
        	throw new ExcepcionVector("El indice es mayor o igual al tamaño del vector.");
        }
        
        T valorEliminado = datos[indice];
        
        for (int i = indice; i < tamanioLogico - 1; i++) {
        	datos[i] = datos[i + 1];
        }
        
        tamanioLogico--;
        
        return valorEliminado;
    }

    /**
     * Obtiene el dato del vector en el índice indicado.
     *
     * @param indice Índice del dato a obtener.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @return el dato en el índice indicado.
     * @throws ExcepcionVector si el índice no es válido.
     */
    public T dato(int indice) {
    	if (indice < 0) {
        	throw new ExcepcionVector("El indice es menor a 0.");
        } else if (indice >= tamanioLogico) {
        	throw new ExcepcionVector("El indice es mayor o igual al tamaño del vector.");
        }
    	
    	T valor = datos[indice];
    	
    	return valor;
    }

    /**
     * Modifica el dato del vector en el índice indicado
     * por el dato indicado por parámetro.
     *
     * @param indice Índice del dato a modificar.
     *               No puede ser negativo.
     *               No puede ser mayor o igual que el tamaño del vector.
     * @param dato 	 Nuevo valor a insertar.	
     * @throws ExcepcionVector si el índice no es válido.
     */
    public void modificarDato(T dato, int indice) {
    	if (indice < 0) {
        	throw new ExcepcionVector("El indice es menor a 0.");
        } else if (indice >= tamanioLogico) {
        	throw new ExcepcionVector("El indice es mayor o igual al tamaño del vector.");
        }
    	
    	datos[indice] = dato;
    }

    /**
     * Obtiene el tamaño del vector.
     *
     * @return el tamaño del vector.
     */
    public int tamanio() {
        return tamanioLogico;
    }

    /**
     * Obtiene el tamaño máximo de datos del vector.
     *
     * @return el tamaño máximo del vector.
     */
    public int tamanioMaximo() {
        return tamanioFisico;
    }

    /**
     * Evalúa si el vector está vacío.
     *
     * @return true si el vector está vacío.
     */
    public boolean vacio() {
        boolean vacio = false;
        
    	if(tamanioLogico == 0) {
        	vacio = true;
        }
    	
        return vacio;
    }
}
