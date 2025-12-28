public class ComparativaAlgoritmos {
    
    // Variable para contar las comparaciones realizadas
    static int contadorComparaciones = 0;
    
    public static void main(String[] args) {
        int[] arregloOriginal = {3, 8, 12, 34, 84, 91, 110};
        
        System.out.println("---- COMPARATIVA DE ALGORITMOS ----\n");
        System.out.println("Array dado: " + convertirArregloATexto(arregloOriginal) + "\n");
        
        // Búsqueda de 45 y 54
        realizarBusquedas(arregloOriginal);
        
        // Comparaciones de ordenamiento
        compararAlgoritmosOrdenamiento();
        
        // Comparaciones con lista ordenada
        analizarListaOrdenada();
    }
    
    // -------------------- BÚSQUEDA --------------------
    static void realizarBusquedas(int[] arreglo) {
        System.out.println("--------------------------------------------");
        System.out.println("COMPARACIÓN DE ALGORITMOS DE BÚSQUEDA");
        System.out.println("--------------------------------------------\n");
        
        int[] numerosBuscados = {45, 54};
        
        for (int numeroBuscado : numerosBuscados) {
            System.out.println("Buscando el número: " + numeroBuscado);
            System.out.println("----------------------------------------");
            
            // Búsqueda Secuencial
            contadorComparaciones = 0;
            int posicionEncontrada = busquedaSecuencial(arreglo, numeroBuscado);
            System.out.println("Búsqueda Secuencial: " + contadorComparaciones + " comparaciones - " + 
                             (posicionEncontrada != -1 ? "Encontrado en posición " + posicionEncontrada : "No encontrado"));
            
            // Búsqueda Binaria
            contadorComparaciones = 0;
            posicionEncontrada = busquedaBinaria(arreglo, numeroBuscado);
            System.out.println("Búsqueda Binaria: " + contadorComparaciones + " comparaciones - " + 
                             (posicionEncontrada != -1 ? "Encontrado en posición " + posicionEncontrada : "No encontrado"));
            
            // Búsqueda por Interpolación
            contadorComparaciones = 0;
            posicionEncontrada = busquedaInterpolacion(arreglo, numeroBuscado);
            System.out.println("Búsqueda por Interpolación: " + contadorComparaciones + " comparaciones - " + 
                             (posicionEncontrada != -1 ? "Encontrado en posición " + posicionEncontrada : "No encontrado"));
            
            System.out.println();
        }
    }
    
    static int busquedaSecuencial(int[] arreglo, int valorBuscado) {
        for (int indice = 0; indice < arreglo.length; indice++) {
            contadorComparaciones++;
            if (arreglo[indice] == valorBuscado) {
                return indice;
            }
        }
        return -1;
    }
    
    static int busquedaBinaria(int[] arreglo, int valorBuscado) {
        int limiteIzquierdo = 0, limiteDerecho = arreglo.length - 1;
        
        while (limiteIzquierdo <= limiteDerecho) {
            int indiceMedio = limiteIzquierdo + (limiteDerecho - limiteIzquierdo) / 2;
            contadorComparaciones++;
            
            if (arreglo[indiceMedio] == valorBuscado) {
                return indiceMedio;
            }
            
            contadorComparaciones++;
            if (arreglo[indiceMedio] < valorBuscado) {
                limiteIzquierdo = indiceMedio + 1;
            } else {
                limiteDerecho = indiceMedio - 1;
            }
        }
        return -1;
    }
    
    static int busquedaInterpolacion(int[] arreglo, int valorBuscado) {
        int limiteIzquierdo = 0, limiteDerecho = arreglo.length - 1;
        
        while (limiteIzquierdo <= limiteDerecho && valorBuscado >= arreglo[limiteIzquierdo] && valorBuscado <= arreglo[limiteDerecho]) {
            if (limiteIzquierdo == limiteDerecho) {
                contadorComparaciones++;
                if (arreglo[limiteIzquierdo] == valorBuscado) return limiteIzquierdo;
                return -1;
            }
            
            int posicionEstimada = limiteIzquierdo + ((valorBuscado - arreglo[limiteIzquierdo]) * (limiteDerecho - limiteIzquierdo)) / (arreglo[limiteDerecho] - arreglo[limiteIzquierdo]);
            contadorComparaciones++;
            
            if (arreglo[posicionEstimada] == valorBuscado) {
                return posicionEstimada;
            }
            
            contadorComparaciones++;
            if (arreglo[posicionEstimada] < valorBuscado) {
                limiteIzquierdo = posicionEstimada + 1;
            } else {
                limiteDerecho = posicionEstimada - 1;
            }
        }
        return -1;
    }
    
    // -------------------- ORDENAMIENTO --------------------
    static void compararAlgoritmosOrdenamiento() {
        System.out.println("\n--------------------------------------------");
        System.out.println("COMPARACIONES PARA ORDENAR LA LISTA");
        System.out.println("--------------------------------------------\n");
        
        int[] arregloOriginal = {3, 8, 12, 34, 84, 91, 110};
        
        System.out.printf("%-20s | %s%n", "Algoritmo", "Comparaciones");
        System.out.println("------------------------------------------");
        
        // Bubble Sort
        contadorComparaciones = 0;
        ordenamientoBurbuja(arregloOriginal.clone());
        System.out.printf("%-20s | %d%n", "Bubble Sort", contadorComparaciones);
        
        // Selection Sort
        contadorComparaciones = 0;
        ordenamientoSeleccion(arregloOriginal.clone());
        System.out.printf("%-20s | %d%n", "Selection Sort", contadorComparaciones);
        
        // Merge Sort
        contadorComparaciones = 0;
        ordenamientoMezcla(arregloOriginal.clone(), 0, arregloOriginal.length - 1);
        System.out.printf("%-20s | %d%n", "Merge Sort", contadorComparaciones);
        
        // Shell Sort
        contadorComparaciones = 0;
        ordenamientoShell(arregloOriginal.clone());
        System.out.printf("%-20s | %d%n", "Shell Sort", contadorComparaciones);
        
        // Counting Sort 
        System.out.printf("%-20s | %s%n", "Counting Sort", "N/A (algoritmo lineal)");
        
        // Radix Sort 
        System.out.printf("%-20s | %s%n", "Radix Sort", "N/A (algoritmo lineal)");
    }
    
    static void ordenamientoBurbuja(int[] arreglo) {
        int tamanio = arreglo.length;
        for (int pasada = 0; pasada < tamanio - 1; pasada++) {
            boolean huboIntercambio = false;
            for (int posicion = 0; posicion < tamanio - pasada - 1; posicion++) {
                contadorComparaciones++;
                if (arreglo[posicion] > arreglo[posicion + 1]) {
                    int temporal = arreglo[posicion];
                    arreglo[posicion] = arreglo[posicion + 1];
                    arreglo[posicion + 1] = temporal;
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) break;
        }
    }
    
    static void ordenamientoSeleccion(int[] arreglo) {
        int tamanio = arreglo.length;
        for (int posicionActual = 0; posicionActual < tamanio - 1; posicionActual++) {
            int indiceMinimo = posicionActual;
            for (int indiceBusqueda = posicionActual + 1; indiceBusqueda < tamanio; indiceBusqueda++) {
                contadorComparaciones++;
                if (arreglo[indiceBusqueda] < arreglo[indiceMinimo]) {
                    indiceMinimo = indiceBusqueda;
                }
            }
            int temporal = arreglo[indiceMinimo];
            arreglo[indiceMinimo] = arreglo[posicionActual];
            arreglo[posicionActual] = temporal;
        }
    }
    
    static void ordenamientoMezcla(int[] arreglo, int limiteIzquierdo, int limiteDerecho) {
        if (limiteIzquierdo < limiteDerecho) {
            int puntoMedio = limiteIzquierdo + (limiteDerecho - limiteIzquierdo) / 2;
            ordenamientoMezcla(arreglo, limiteIzquierdo, puntoMedio);
            ordenamientoMezcla(arreglo, puntoMedio + 1, limiteDerecho);
            mezclarArreglos(arreglo, limiteIzquierdo, puntoMedio, limiteDerecho);
        }
    }
    
    static void mezclarArreglos(int[] arreglo, int limiteIzquierdo, int puntoMedio, int limiteDerecho) {
        int tamanioIzquierdo = puntoMedio - limiteIzquierdo + 1;
        int tamanioDerecho = limiteDerecho - puntoMedio;
        
        int[] arregloIzquierdo = new int[tamanioIzquierdo];
        int[] arregloDerecho = new int[tamanioDerecho];
        
        for (int indice = 0; indice < tamanioIzquierdo; indice++) 
            arregloIzquierdo[indice] = arreglo[limiteIzquierdo + indice];
        for (int indice = 0; indice < tamanioDerecho; indice++) 
            arregloDerecho[indice] = arreglo[puntoMedio + 1 + indice];
        
        int indiceIzquierdo = 0, indiceDerecho = 0, indiceArreglo = limiteIzquierdo;
        
        while (indiceIzquierdo < tamanioIzquierdo && indiceDerecho < tamanioDerecho) {
            contadorComparaciones++;
            if (arregloIzquierdo[indiceIzquierdo] <= arregloDerecho[indiceDerecho]) {
                arreglo[indiceArreglo] = arregloIzquierdo[indiceIzquierdo];
                indiceIzquierdo++;
            } else {
                arreglo[indiceArreglo] = arregloDerecho[indiceDerecho];
                indiceDerecho++;
            }
            indiceArreglo++;
        }
        
        while (indiceIzquierdo < tamanioIzquierdo) {
            arreglo[indiceArreglo] = arregloIzquierdo[indiceIzquierdo];
            indiceIzquierdo++;
            indiceArreglo++;
        }
        
        while (indiceDerecho < tamanioDerecho) {
            arreglo[indiceArreglo] = arregloDerecho[indiceDerecho];
            indiceDerecho++;
            indiceArreglo++;
        }
    }
    
    static void ordenamientoShell(int[] arreglo) {
        int tamanio = arreglo.length;
        for (int espaciado = tamanio / 2; espaciado > 0; espaciado /= 2) {
            for (int indiceActual = espaciado; indiceActual < tamanio; indiceActual++) {
                int valorTemporal = arreglo[indiceActual];
                int posicionComparacion;
                for (posicionComparacion = indiceActual; posicionComparacion >= espaciado; posicionComparacion -= espaciado) {
                    contadorComparaciones++;
                    if (arreglo[posicionComparacion - espaciado] > valorTemporal) {
                        arreglo[posicionComparacion] = arreglo[posicionComparacion - espaciado];
                    } else {
                        break;
                    }
                }
                arreglo[posicionComparacion] = valorTemporal;
            }
        }
    }
    
    // -------------------- LISTA ORDENADA --------------------
    static void analizarListaOrdenada() {
        System.out.println("\n--------------------------------------------");
        System.out.println("CAMBIO CON LISTA YA ORDENADA");
        System.out.println("--------------------------------------------\n");
        
        int[] arregloYaOrdenado = {3, 8, 12, 34, 84, 91, 110};
        
        System.out.println("Nota: La lista original ya está ordenada.");
        System.out.println("\nComparaciones con lista ordenada:\n");
        
        System.out.printf("%-20s | %15s | %s%n", "Algoritmo", "Comparaciones", "¿Mejora?");
        System.out.println("-----------------------------------------------------------");
        
        // Bubble Sort 
        contadorComparaciones = 0;
        ordenamientoBurbuja(arregloYaOrdenado.clone());
        System.out.printf("%-20s | %15d | %s%n", "Bubble Sort", contadorComparaciones, "Sí (optimizado)");
        
        // Selection Sort
        contadorComparaciones = 0;
        ordenamientoSeleccion(arregloYaOrdenado.clone());
        System.out.printf("%-20s | %15d | %s%n", "Selection Sort", contadorComparaciones, "No");
        
        // Merge Sort
        contadorComparaciones = 0;
        ordenamientoMezcla(arregloYaOrdenado.clone(), 0, arregloYaOrdenado.length - 1);
        System.out.printf("%-20s | %15d | %s%n", "Merge Sort", contadorComparaciones, "No");
        
        // Shell Sort
        contadorComparaciones = 0;
        ordenamientoShell(arregloYaOrdenado.clone());
        System.out.printf("%-20s | %15d | %s%n", "Shell Sort", contadorComparaciones, "Sí");
        
        System.out.println("\nConclusión de los algoritmos:");
        System.out.println("- Bubble Sort mejora significativamente si está optimizado.");
        System.out.println("- Shell Sort también mejora con listas ordenadas.");
        System.out.println("- Selection Sort y Merge Sort mantienen el mismo rendimiento.\n");
    }
    
    // Imprimir arreglos
    static String convertirArregloATexto(int[] arreglo) {
        StringBuilder constructor = new StringBuilder("[");
        for (int indice = 0; indice < arreglo.length; indice++) {
            constructor.append(arreglo[indice]);
            if (indice < arreglo.length - 1) constructor.append(", ");
        }
        constructor.append("]");
        return constructor.toString();
    }
}