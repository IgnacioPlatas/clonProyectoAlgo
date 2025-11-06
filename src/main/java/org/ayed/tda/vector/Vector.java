package org.ayed.tda.vector;

public class Vector<T> {
    private T[] datos;
    private int tamanioFisico;
    private int tamanioLogico;

    /**
     * Constructor de Vector.
     */
    @SuppressWarnings("unchecked")
    public Vector() {
    	this.tamanioFisico = 25;
        this.tamanioLogico = 0;
        this.datos = (T[]) new Object[tamanioFisico];
    }

    /**
     * Constructor de copia de Vector.
     *
     * @param vector Vector a copiar.
     *               No puede ser nulo.
     * @throws ExcepcionVector si el vector es nulo.
     */
    @SuppressWarnings("unchecked")
    public Vector(Vector<T> vector) {
    	if (vector ==  null) {
        	throw new ExcepcionVector("El tamaño del vector no puede ser nulo.");
        }
        
        this.tamanioFisico = vector.tamanioFisico;
        this.tamanioLogico = vector.tamanioLogico;
        this.datos = (T[]) new Object[tamanioFisico];
        
        for (int i = 0; i < tamanioLogico; i++) {
        	this.datos[i] = vector.datos[i];
        }
    }

    /**
     * Agrega un dato al final del vector.
     *
     * @param dato Dato a agregar.
     */
    public void agregar(T dato) {
    	if (tamanioLogico >= tamanioFisico) {
        	aumentarTamanioVector();
        }
             
        datos[tamanioLogico] = dato;
        
        tamanioLogico++;
    }

    /**
     * Aumenta el tamaño del vector.
     */
    private void aumentarTamanioVector() {
    	int nuevoTamanio = tamanioFisico * 2 + 1;
    	
    	T[] copiaDatos = (T[]) new Object[nuevoTamanio];
    	
    	for (int i = 0; i < tamanioLogico; i++) {
    		copiaDatos[i] = datos[i];
    	}
    	
    	datos = copiaDatos;
    	
    	tamanioFisico = nuevoTamanio;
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
     * @throws ExcepcionVector si el índice no es válido.
     */
    public void agregar(T dato, int indice) {
    	if (indice < 0) {
        	throw new ExcepcionVector("El indice es menor a 0.");
        } else if (indice > tamanioLogico) {
        	throw new ExcepcionVector("El indice es mayor al tamaño del vector.");
        }
    	
        if (tamanioLogico >= tamanioFisico) {
        	aumentarTamanioVector();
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
    	if (tamanioLogico == 0) {
        	throw new ExcepcionVector("El vector esta vacio.");
        }
        
        T valorEliminado = datos[tamanioLogico - 1];
        
        tamanioLogico--;
        
        reducirTamanioVector();
        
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
    	if (tamanioLogico == 0) {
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
        
        reducirTamanioVector();
        
        return valorEliminado;
    }
    
    /**
     * Reduce el tamaño del vector si el tamaño lógico es la cuarta parte del tamaño físico.
     * Como se parte de un vector de 25 elementos, se comprueba que sea mayor a dicho número el tamaño lógico.
     */
    @SuppressWarnings("unchecked")
    private void reducirTamanioVector() {
        if (tamanioFisico > 25) {
        	if (tamanioLogico <= tamanioFisico / 4) {
        		int nuevoTamanio = tamanioFisico / 2;
        		T[] copiaDatos = (T[]) new Object[nuevoTamanio];

        		for (int i = 0; i < tamanioLogico; i++) {
        			copiaDatos[i] = datos[i];
        		}

        		datos = copiaDatos;
        		tamanioFisico = nuevoTamanio;
        	}
        }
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
     * Obtiene el tamaño máximo del vector.
     * <p>
     * NOTA: Este método es únicamente para probar
     * el TDA.
     *
     * @return el tamaño máximo del vector.
     */
    public int tamanioMaximo() {
    	return tamanioLogico;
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
