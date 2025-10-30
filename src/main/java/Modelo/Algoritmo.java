/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Clase que contiene la implementación de distintos algoritmos para encontrar
 * el par de puntos más cercano entre un conjunto de puntos.
 * 
 * Cada método aplica una estrategia diferente:
 *  - Búsqueda Exhaustiva
 *  - Búsqueda con Poda
 *  - Divide y Vencerás
 *  - Divide y Vencerás Mejorado
 * 
 * Los métodos devuelven un objeto {@link Resultado} que contiene:
 *  - El par de puntos más cercano encontrado.
 *  - La distancia mínima.
 *  - El número de iteraciones realizadas.
 *  - El tiempo de ejecución.
 * 
 * @author Juan Rafael Reyes
 */
public final class Algoritmo  {
    
    // Constructor privado: evita que se creen instancias de la clase
    private Algoritmo() {}

    /**
     * Algoritmo de **Búsqueda Exhaustiva**.
     * 
     * Compara todas las posibles combinaciones de puntos para encontrar
     * la menor distancia. Tiene complejidad O(n²).
     */
    public static Resultado BusquedaExahustiva(List<Punto> puntos) {
        int iteraciones = 0;
        
        var tiempoInicial = System.nanoTime(); // Marca el tiempo inicial
        long tiempoTranscurrido;
        
        // Inicializa el par mínimo con los dos primeros puntos
        Par min = new Par(puntos.get(0), puntos.get(1));
        double distanciaMinima = min.getDistancia();

        // Doble bucle: compara cada punto con todos los demás
        for (int i = 1; i < puntos.size(); i++, iteraciones++) {
            Punto p1 = puntos.get(i);

            for (int j = i + 1; j < puntos.size(); j++, iteraciones++) {
                Punto p2 = puntos.get(j);

                double distancia = p1.distancia(p2);

                if (distancia < distanciaMinima) {
                    distanciaMinima = distancia;
                    min.setP1(p1);
                    min.setP2(p2);
                }
            }
        }
        
        tiempoTranscurrido = System.nanoTime() - tiempoInicial;
        
        // Muestra información en consola
        System.out.printf("Exhaustiva: distancia mínima entre\n%s y %s = %f (%d iteraciones)\n",
                min.getP1(), min.getP2(), distanciaMinima, iteraciones);

        return new Resultado("Exahustiva", min, iteraciones, tiempoTranscurrido);
    }

    /**
     * Algoritmo de **Búsqueda con Poda**.
     * 
     * Optimiza la búsqueda exhaustiva ordenando los puntos por su coordenada X.
     * Si la diferencia en X entre dos puntos ya es mayor que la distancia mínima
     * actual, se omiten las comparaciones restantes (poda).
     */
    public static Resultado BusquedaConPoda(List<Punto> puntos) {
        int iteraciones = 0;
        puntos.sort((c1, c2) -> c1.compareTo(c2)); // Ordenar por X

        var tiempoInicial = System.nanoTime();
        long tiempoTranscurrido;
        
        Par min = new Par(puntos.get(0), puntos.get(1));
        double distanciaMinima = min.getDistancia();

        // Recorre los puntos comparando solo cuando hay posibilidad de mejora
        for (int i = 1; i < puntos.size(); i++, iteraciones++) {
            Punto p1 = puntos.get(i);

            for (int j = i + 1; j < puntos.size(); j++, iteraciones++) {
                Punto p2 = puntos.get(j);

                // Si la diferencia en X supera la distancia mínima, se interrumpe
                if (p2.getX() - p1.getX() >= distanciaMinima) {
                    break;
                }

                double distancia = p1.distancia(p2);

                if (distancia < distanciaMinima) {
                    distanciaMinima = distancia;
                    min.setP1(p1);
                    min.setP2(p2);
                }
            }
        }

        tiempoTranscurrido = System.nanoTime() - tiempoInicial;
        
        System.out.printf("Poda: distancia mínima entre\n%s y %s = %f (%d iteraciones)\n",
                min.getP1(), min.getP2(), distanciaMinima, iteraciones);

        return new Resultado("Poda", min, iteraciones, tiempoTranscurrido);
    }

    /**
     * Algoritmo de **Divide y Vencerás**.
     * 
     * Divide el conjunto de puntos en dos mitades, busca el par más cercano en cada una
     * y luego compara los puntos cercanos a la línea divisoria.
     * 
     * Complejidad: aproximadamente O(n log n)
     */
    public static Resultado BusquedaDivideYVenceras(List<Punto> puntos) {
        puntos.sort((c1, c2) -> c1.compareTo(c2)); // Ordenar por coordenada X
        
        var tiempoInicial = System.nanoTime();
        var resultado = DivideYVenceras(puntos); // Llamada recursiva
        long tiempoTranscurrido = System.nanoTime() - tiempoInicial;
        
        resultado.setTiempo(tiempoTranscurrido);
        resultado.setNombre("Divide");
        
        System.out.printf("Divide y vencerás: menor distancia entre\n%s y %s = %f (%d iteraciones)\n",
                resultado.getPar().getP1(), resultado.getPar().getP2(),
                resultado.getPar().getDistancia(), resultado.getIteraciones());
        return resultado;
    }

    /**
     * Método recursivo para el algoritmo de Divide y Vencerás.
     * 
     * Divide la lista hasta que queden pocos puntos, aplica fuerza bruta en subconjuntos pequeños
     * y combina los resultados comparando los pares cercanos a la frontera.
     */
    public static Resultado DivideYVenceras(List<Punto> puntos) {
        int longitud = puntos.size();
        double dMin = Double.MAX_VALUE;
        Punto puntoMin1 = null, puntoMin2 = null;
        Resultado resultado = new Resultado();

        // Caso base: pocos puntos -> se aplica fuerza bruta
        if (longitud <= 2) {
            for (int i = 0; i < longitud - 1; i++) {
                double distanciaActual = puntos.get(i).distancia(puntos.get(i + 1));
                if (distanciaActual < dMin) {
                    dMin = distanciaActual;
                    puntoMin1 = puntos.get(i);
                    puntoMin2 = puntos.get(i + 1);
                }
            }
            resultado.incrementaIteraciones(longitud - 1);
        } else {
            // División en dos mitades
            List<Punto> p1 = puntos.subList(0, longitud / 2);
            List<Punto> p2 = puntos.subList(longitud / 2, longitud);

            // Resolución recursiva
            Resultado resultadoIzquierdo = DivideYVenceras(p1);
            Resultado resultadoDerecho = DivideYVenceras(p2);

            resultado.incrementaIteraciones(resultadoIzquierdo.getIteraciones() + resultadoDerecho.getIteraciones());
            
            // Se escoge el menor entre las dos mitades
            if (resultadoIzquierdo.getPar().getDistancia() < resultadoDerecho.getPar().getDistancia()) {
                dMin = resultadoIzquierdo.getPar().getDistancia();
                puntoMin1 = resultadoIzquierdo.getPar().getP1();
                puntoMin2 = resultadoIzquierdo.getPar().getP2();
            } else {
                dMin = resultadoDerecho.getPar().getDistancia();
                puntoMin1 = resultadoDerecho.getPar().getP1();
                puntoMin2 = resultadoDerecho.getPar().getP2();
            }

            // Comparación cruzada (puntos cercanos entre mitades)
            double dMedio = p1.get(p1.size() - 1).distancia(p2.get(0));
            if (dMedio < dMin) {
                dMin = dMedio;
                puntoMin1 = p1.get(p1.size() - 1);
                puntoMin2 = p2.get(0);
            }
        }
        
        resultado.setPar(new Par(puntoMin1, puntoMin2));
        return resultado;
    }

    /**
     * Variante **mejorada** del algoritmo Divide y Vencerás.
     * 
     * Implementa una optimización conocida: sólo compara los puntos dentro
     * de una franja (strip) de ancho `dMin` alrededor del eje central y
     * ordenados por coordenada Y.
     */
    public static Resultado BusquedaDivideYVencerasMejorado(List<Punto> puntos) {
        puntos.sort((c1, c2) -> Double.compare(c1.getX(), c2.getX())); // Ordenar por X

        var tiempoInicial = System.nanoTime();
        var resultado = DivideYVencerasMejorado(puntos);
        long tiempoTranscurrido = System.nanoTime() - tiempoInicial;
        
        resultado.setTiempo(tiempoTranscurrido);
        resultado.setNombre("DivideMejorado");
        
        return resultado;
    }

    /**
     * Implementación recursiva del algoritmo Divide y Vencerás mejorado.
     */
    private static Resultado DivideYVencerasMejorado(List<Punto> puntos) {
        int longitud = puntos.size();
        Punto puntoMin1 = null, puntoMin2 = null;
        var resultado = new Resultado();
                
        // Si hay pocos puntos, aplica fuerza bruta
        if (longitud <= 3) {
            return bruteForce(puntos);
        }

        // Divide el conjunto en dos mitades
        int medio = longitud / 2;
        List<Punto> p1 = puntos.subList(0, medio);
        List<Punto> p2 = puntos.subList(medio, longitud);

        // Resuelve recursivamente en ambas mitades
        Resultado resultadoIzquierdo = DivideYVencerasMejorado(p1);
        Resultado resultadoDerecho = DivideYVencerasMejorado(p2);

        // Obtiene la distancia mínima entre ambas mitades
        double dMin = Math.min(resultadoIzquierdo.getPar().getDistancia(), resultadoDerecho.getPar().getDistancia());
        puntoMin1 = resultadoIzquierdo.getPar().getDistancia() < resultadoDerecho.getPar().getDistancia()
                ? resultadoIzquierdo.getPar().getP1() : resultadoDerecho.getPar().getP1();
        puntoMin2 = resultadoIzquierdo.getPar().getDistancia() < resultadoDerecho.getPar().getDistancia()
                ? resultadoIzquierdo.getPar().getP2() : resultadoDerecho.getPar().getP2();

        // Crea una lista con puntos dentro de la franja central
        List<Punto> puntosCercanos = new ArrayList<>();
        double midX = puntos.get(medio).getX();

        for (Punto p : puntos) {
            if (Math.abs(p.getX() - midX) < dMin) {
                puntosCercanos.add(p);
            }
            resultado.incrementaIteraciones();
        }

        // Ordena los puntos cercanos por coordenada Y
        puntosCercanos.sort((c1, c2) -> Double.compare(c1.getY(), c2.getY()));

        // Solo compara hasta 7 puntos por cada punto (propiedad demostrada matemáticamente)
        for (int i = 0; i < puntosCercanos.size(); i++) {
            for (int j = i + 1; j < puntosCercanos.size()
                    && (puntosCercanos.get(j).getY() - puntosCercanos.get(i).getY()) < dMin
                    && j < i + 8; j++) {
                double distanciaActual = puntosCercanos.get(i).distancia(puntosCercanos.get(j));
                if (distanciaActual < dMin) {
                    dMin = distanciaActual;
                    puntoMin1 = puntosCercanos.get(i);
                    puntoMin2 = puntosCercanos.get(j);
                }
                resultado.incrementaIteraciones();
            }
        }
        
        resultado.setPar(new Par(puntoMin1, puntoMin2));
        return resultado;
    }

    /**
     * Método auxiliar de **fuerza bruta** usado por el Divide y Vencerás mejorado
     * para subconjuntos pequeños (<= 3 puntos).
     */
    private static Resultado bruteForce(List<Punto> puntos) {
        double minDist = Double.MAX_VALUE;
        Punto punto1 = null, punto2 = null;
        var resultado = new Resultado();

        for (int i = 0; i < puntos.size(); i++) {
            for (int j = i + 1; j < puntos.size(); j++) {
                double distanciaActual = puntos.get(i).distancia(puntos.get(j));
                if (distanciaActual < minDist) {
                    minDist = distanciaActual;
                    punto1 = puntos.get(i);
                    punto2 = puntos.get(j);
                }
                resultado.incrementaIteraciones();
            }
        }
        
        resultado.setPar(new Par(punto1, punto2));
        return resultado;
    }
}