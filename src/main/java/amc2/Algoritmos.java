package amc2;

import Modelo.Par;
import Modelo.Punto;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Implementación de algoritmos greedy y versiones con poda para la
 * construcción de rutas aproximadas del problema del viajante (TSP).
 * Cada método devuelve un objeto {@link ResultadoCamino} con el camino
 * generado, el número de distancias calculadas y el tiempo de ejecución.
 */
public class Algoritmos {

    private static Random random = new Random(System.nanoTime());
    private static int calculdadas = 0;
    private static int ciudadPartida;
    private static double distanciaTotal;

    /**
     * Inicializa la distancia total acumulada a cero.
     */
    public static void setDistanciaTotal() {
        distanciaTotal = 0;
    }

    /**
     * Obtiene la distancia total acumulada redondeada a dos decimales.
     *
     * @return distancia total
     */
    public static double getDistanciaTotal() {
        return (double) (Math.round(distanciaTotal) * 100.0) / 100.0;
    }

    /**
     * Reinicia el contador de distancias calculadas.
     */
    public static void setCalculadasToZero() {
        calculdadas = 0;
    }

    /**
     * Obtiene el número de distancias calculadas.
     *
     * @return número de distancias evaluadas
     */
    public static int getCalculadas() {
        return calculdadas;
    }

    /**
     * Establece la ciudad de partida.
     *
     * @param dimension tamaño del conjunto de ciudades
     */
    public static void setCiudadPartida(int dimension) {
        ciudadPartida = 0;
    }

    /**
     * Obtiene la ciudad de partida.
     *
     * @return índice de la ciudad inicial
     */
    public static int getCiudadPartida() {
        return ciudadPartida;
    }

    /**
     * Calcula la distancia euclidiana entre dos puntos.
     *
     * @param a punto origen
     * @param b punto destino
     * @return distancia entre a y b
     */
    public static double distancia(Punto a, Punto b) {
        calculdadas++;
        return Math.sqrt(
            (b.getX() - a.getX()) * (b.getX() - a.getX()) +
            (b.getY() - a.getY()) * (b.getY() - a.getY())
        );
    }

    /**
     * Reinicia los parámetros globales para la ejecución de un algoritmo.
     */
    public static void setParameters() {
        Algoritmos.setCalculadasToZero();
        Algoritmos.setDistanciaTotal();
    }

    /**
     * Algoritmo greedy unidireccional sin poda. Selecciona siempre la ciudad no visitada
     * más cercana desde la ciudad actual.
     *
     * @param ciudades lista de puntos
     * @return resultado del camino obtenido
     */
    public static ResultadoCamino exhaustivoUnidireccional(List<Punto> ciudades) {
        Algoritmos.setParameters();
        double start = System.nanoTime();

        ArrayList<Punto> ciudadesVisitadas = new ArrayList<>();
        Camino c = new Camino();

        Punto ciudadActual = ciudades.get(Algoritmos.getCiudadPartida());
        ciudadesVisitadas.add(ciudadActual);

        while (ciudadesVisitadas.size() < ciudades.size()) {
            double minDistance = Double.MAX_VALUE;
            Punto ciudadDestino = null;

            for (Punto destino : ciudades) {
                if (!ciudadesVisitadas.contains(destino)) {
                    double dist = distancia(ciudadActual, destino);
                    if (dist < minDistance) {
                        minDistance = dist;
                        ciudadDestino = destino;
                    }
                }
            }

            ciudadesVisitadas.add(ciudadDestino);
            Algoritmos.distanciaTotal += minDistance;
            c.addPar(new Par(ciudadActual, ciudadDestino, minDistance));
            ciudadActual = ciudadDestino;
        }

        Punto primero = ciudadesVisitadas.get(0);
        Punto ultimo = ciudadesVisitadas.get(ciudadesVisitadas.size() - 1);
        double distanciaVuelta = distancia(ultimo, primero);
        Algoritmos.distanciaTotal += distanciaVuelta;
        c.addPar(new Par(ultimo, primero, distanciaVuelta));

        double end = System.nanoTime();
        return new ResultadoCamino("Exhaustiva Unidireccional", c, Algoritmos.getCalculadas(),
                (long) ((end - start) / 1e6));
    }

    /**
     * Algoritmo greedy unidireccional con poda basada en cota inferior cuadrática.
     * Evita calcular la distancia real si la cota inferior ya supera la mejor distancia actual.
     *
     * @param ciudades lista de puntos
     * @return resultado del camino obtenido
     */
    public static ResultadoCamino podaUnidireccional(List<Punto> ciudades) {
        Algoritmos.setParameters();
        double start = System.nanoTime();

        ArrayList<Punto> ciudadesVisitadas = new ArrayList<>();
        Camino c = new Camino();

        Punto ciudadActual = ciudades.get(Algoritmos.getCiudadPartida());
        ciudadesVisitadas.add(ciudadActual);

        while (ciudadesVisitadas.size() < ciudades.size()) {

            double minDistance = Double.MAX_VALUE;
            Punto ciudadDestino = null;

            for (Punto destino : ciudades) {
                if (!ciudadesVisitadas.contains(destino)) {

                    double dx = ciudadActual.getX() - destino.getX();
                    double dy = ciudadActual.getY() - destino.getY();
                    double cotaInferior = dx * dx + dy * dy;

                    if (cotaInferior >= minDistance * minDistance) {
                        continue;
                    }

                    double dist = distancia(ciudadActual, destino);
                    if (dist < minDistance) {
                        minDistance = dist;
                        ciudadDestino = destino;
                    }
                }
            }

            ciudadesVisitadas.add(ciudadDestino);
            Algoritmos.distanciaTotal += minDistance;
            c.addPar(new Par(ciudadActual, ciudadDestino, minDistance));
            ciudadActual = ciudadDestino;
        }

        Punto primero = ciudadesVisitadas.get(0);
        Punto ultimo = ciudadesVisitadas.get(ciudadesVisitadas.size() - 1);
        double distanciaVuelta = distancia(ultimo, primero);
        Algoritmos.distanciaTotal += distanciaVuelta;
        c.addPar(new Par(ultimo, primero, distanciaVuelta));

        double end = System.nanoTime();
        return new ResultadoCamino("Poda Unidireccional", c, Algoritmos.getCalculadas(),
                (long) ((end - start) / 1e6));
    }

    /**
     * Algoritmo greedy bidireccional sin poda. Extiende la ruta por ambos extremos
     * seleccionando en cada paso el punto más cercano a cualquiera de los dos.
     *
     * @param ciudades lista de puntos
     * @return resultado del camino obtenido
     */
    public static ResultadoCamino exhaustivoBidireccional(List<Punto> ciudades) {
        Algoritmos.setParameters();
        double start = System.nanoTime();

        ArrayList<Punto> ciudadesVisitadas = new ArrayList<>();
        ArrayList<Punto> extremoDer = new ArrayList<>();
        ArrayList<Punto> extremoIzq = new ArrayList<>();
        Camino cIzq = new Camino();
        Camino cDer = new Camino();

        extremoIzq.add(ciudades.get(0));
        extremoDer.add(ciudades.get(0));
        ciudadesVisitadas.add(ciudades.get(0));

        Punto ciudadActualIzq = ciudades.get(0);
        Punto ciudadActualDer = ciudades.get(0);

        while (ciudadesVisitadas.size() < ciudades.size()) {

            double minDistanceDer = Double.MAX_VALUE, minDistanceIzq = Double.MAX_VALUE;
            Punto destinoDer = null, destinoIzq = null;

            for (Punto destino : ciudades) {
                if (!ciudadesVisitadas.contains(destino)) {

                    double distIzq = distancia(ciudadActualIzq, destino);
                    if (distIzq < minDistanceIzq) {
                        minDistanceIzq = distIzq;
                        destinoIzq = destino;
                    }

                    double distDer = distancia(ciudadActualDer, destino);
                    if (distDer < minDistanceDer) {
                        minDistanceDer = distDer;
                        destinoDer = destino;
                    }
                }
            }

            if (minDistanceIzq <= minDistanceDer) {
                cIzq.addPar(new Par(ciudadActualIzq, destinoIzq, minDistanceIzq));
                ciudadActualIzq = destinoIzq;
                extremoIzq.add(destinoIzq);
                distanciaTotal += minDistanceIzq;
                ciudadesVisitadas.add(destinoIzq);
            } else {
                cDer.addPar(new Par(ciudadActualDer, destinoDer, minDistanceDer));
                ciudadActualDer = destinoDer;
                extremoDer.add(destinoDer);
                distanciaTotal += minDistanceDer;
                ciudadesVisitadas.add(destinoDer);
            }
        }

        Punto izqUlt = extremoIzq.get(extremoIzq.size() - 1);
        Punto derUlt = extremoDer.get(extremoDer.size() - 1);
        distanciaTotal += distancia(izqUlt, derUlt);

        Camino ruta = new Camino();
        for (int i = cIzq.getSize() - 1; i >= 0; i--) ruta.addPar(cIzq.getPar(i));
        for (int i = 0; i < cDer.getSize(); i++) ruta.addPar(cDer.getPar(i));

        double end = System.nanoTime();
        return new ResultadoCamino("Exhaustivo Bidireccional", ruta, Algoritmos.getCalculadas(),
                (long) ((end - start) / 1e6));
    }

    /**
     * Algoritmo greedy bidireccional con poda. Aplica cotas inferiores cuadráticas
     * en ambos extremos para evitar cálculos innecesarios de distancia euclidiana.
     *
     * @param ciudades lista de puntos
     * @return resultado del camino obtenido
     */
    public static ResultadoCamino podaBidireccional(List<Punto> ciudades) {
        Algoritmos.setParameters();
        double start = System.nanoTime();

        ArrayList<Punto> ciudadesVisitadas = new ArrayList<>();
        ArrayList<Punto> extremoDer = new ArrayList<>();
        ArrayList<Punto> extremoIzq = new ArrayList<>();
        Camino cIzq = new Camino();
        Camino cDer = new Camino();

        extremoIzq.add(ciudades.get(0));
        extremoDer.add(ciudades.get(0));
        ciudadesVisitadas.add(ciudades.get(0));

        Punto ciudadActualIzq = ciudades.get(0);
        Punto ciudadActualDer = ciudades.get(0);

        while (ciudadesVisitadas.size() < ciudades.size()) {

            double minDistanceDer = Double.MAX_VALUE, minDistanceIzq = Double.MAX_VALUE;
            Punto destinoDer = null, destinoIzq = null;

            for (Punto destino : ciudades) {
                if (!ciudadesVisitadas.contains(destino)) {

                    double dx1 = ciudadActualIzq.getX() - destino.getX();
                    double dy1 = ciudadActualIzq.getY() - destino.getY();
                    double cotaIzq = dx1 * dx1 + dy1 * dy1;

                    if (cotaIzq < minDistanceIzq * minDistanceIzq) {
                        double dist = distancia(ciudadActualIzq, destino);
                        if (dist < minDistanceIzq) {
                            minDistanceIzq = dist;
                            destinoIzq = destino;
                        }
                    }

                    double dx2 = ciudadActualDer.getX() - destino.getX();
                    double dy2 = ciudadActualDer.getY() - destino.getY();
                    double cotaDer = dx2 * dx2 + dy2 * dy2;

                    if (cotaDer < minDistanceDer * minDistanceDer) {
                        double dist = distancia(ciudadActualDer, destino);
                        if (dist < minDistanceDer) {
                            minDistanceDer = dist;
                            destinoDer = destino;
                        }
                    }
                }
            }

            if (minDistanceIzq <= minDistanceDer) {
                cIzq.addPar(new Par(ciudadActualIzq, destinoIzq, minDistanceIzq));
                ciudadActualIzq = destinoIzq;
                extremoIzq.add(destinoIzq);
                distanciaTotal += minDistanceIzq;
                ciudadesVisitadas.add(destinoIzq);
            } else {
                cDer.addPar(new Par(ciudadActualDer, destinoDer, minDistanceDer));
                ciudadActualDer = destinoDer;
                extremoDer.add(destinoDer);
                distanciaTotal += minDistanceDer;
                ciudadesVisitadas.add(destinoDer);
            }
        }

        Punto izqUlt2 = extremoIzq.get(extremoIzq.size() - 1);
        Punto derUlt2 = extremoDer.get(extremoDer.size() - 1);
        distanciaTotal += distancia(izqUlt2, derUlt2);

        Camino ruta2 = new Camino();
        for (int i = cIzq.getSize() - 1; i >= 0; i--) ruta2.addPar(cIzq.getPar(i));
        for (int i = 0; i < cDer.getSize(); i++) ruta2.addPar(cDer.getPar(i));

        double end = System.nanoTime();
        return new ResultadoCamino("Poda Bidireccional", ruta2, Algoritmos.getCalculadas(),
                (long) ((end - start) / 1e6));
    }

}
