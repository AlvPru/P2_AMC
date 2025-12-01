package amc2;


import Modelo.Par;
import Modelo.Punto;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Algoritmos {

    private static Random random = new Random(System.nanoTime());
    private static int calculdadas = 0;
    private static int ciudadPartida;
    private static double distanciaTotal;

    public static void setDistanciaTotal() {
        distanciaTotal = 0;
    }

    public static double getDistanciaTotal() {
        return Math.round(distanciaTotal * 100.0) / 100.0;
    }

    public static void setCalculadasToZero() {
        calculdadas = 0;
    }

    public static int getCalculadas() {
        return calculdadas;
    }

    public static void setCiudadPartida(int dimension) {
        ciudadPartida = 0;
    }

    public static int getCiudadPartida() {
        return ciudadPartida;
    }

    public static double distancia(Punto a, Punto b) {
        calculdadas++;
        return (Math.sqrt((b.getX() - a.getX()) * (b.getX() - a.getX()) + (b.getY() - a.getY()) * (b.getY() - a.getY())));
    }

    public static void setParameters() {
        Algoritmos.setCalculadasToZero();
        Algoritmos.setDistanciaTotal();
    }

    public static ResultadoCamino exhaustivoUnidireccional(List<Punto> ciudades) {
        Algoritmos.setParameters();
        double start = System.nanoTime();

        ArrayList<Punto> ciudadesVisitadas = new ArrayList<>();
        //ArrayList<Par> rutaAristas = new ArrayList<>();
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
            // hago la elección y vuelvo a iterar
            ciudadesVisitadas.add(ciudadDestino);
            Algoritmos.distanciaTotal += minDistance;
            c.addPar(new Par(ciudadActual, ciudadDestino, minDistance));
            ciudadActual = ciudadDestino;
        }

        // volvemos al inicio
        double distanciaVuelta = distancia(ciudadesVisitadas.getLast(), ciudadesVisitadas.getFirst());
        Algoritmos.distanciaTotal += distanciaVuelta;
        c.addPar(new Par(ciudadesVisitadas.getLast(), ciudadesVisitadas.getFirst(), distanciaVuelta));

        double end = System.nanoTime();
        return new ResultadoCamino("Exhaustiva Unidireccional", c, Algoritmos.getCalculadas(), (long) ((end - start) / 1e6));
    }

    public static ResultadoCamino podaUnidireccional(List<Punto> ciudades) {
        Algoritmos.setParameters();
        double start = System.nanoTime();

        ArrayList<Punto> ciudadesVisitadas = new ArrayList<>();
        //ArrayList<Par> rutaAristas = new ArrayList<>();
        Camino c = new Camino();

        Punto ciudadActual = ciudades.get(Algoritmos.getCiudadPartida());
        ciudadesVisitadas.add(ciudadActual);

        while (ciudadesVisitadas.size() < ciudades.size()) {
            double minDistance = Double.MAX_VALUE;
            Punto ciudadDestino = null;

            for (Punto destino : ciudades) {
                if (!ciudadesVisitadas.contains(destino)) {
                    if (Math.abs(ciudadActual.getX() - destino.getX()) < minDistance) {
                        double dist = distancia(ciudadActual, destino);
                        if (dist < minDistance) {
                            minDistance = dist;
                            ciudadDestino = destino;
                        }
                    }
                }
            }
            // hago la elección y vuelvo a iterar
            ciudadesVisitadas.add(ciudadDestino);
            Algoritmos.distanciaTotal += minDistance;
            c.addPar(new Par(ciudadActual, ciudadDestino, minDistance));
            ciudadActual = ciudadDestino;
        }

        // volvemos al inicio
        double distanciaVuelta = distancia(ciudadesVisitadas.getLast(), ciudadesVisitadas.getFirst());
        Algoritmos.distanciaTotal += distanciaVuelta;
        c.addPar(new Par(ciudadesVisitadas.getLast(), ciudadesVisitadas.getFirst(), distanciaVuelta));

        double end = System.nanoTime();
        return new ResultadoCamino("Poda Unidireccional", c, Algoritmos.getCalculadas(), (long) ((end - start) / 1e6));
    }

    public static ResultadoCamino exhaustivoBidireccional(List<Punto> ciudades) {
        Algoritmos.setParameters();
        double start = System.nanoTime();

        ArrayList<Punto> ciudadesVisitadas = new ArrayList<>();

        // extremos
        ArrayList<Punto> extremoDer = new ArrayList<>();
        ArrayList<Punto> extremoIzq = new ArrayList<>();
        //ArrayList<Camino> extremoAristaIzq = new ArrayList<>();
        Camino cIzq = new Camino();
        //ArrayList<Arista> extremoAristaDer = new ArrayList<>();
        Camino cDer = new Camino();

        extremoIzq.add(ciudades.get(Algoritmos.getCiudadPartida()));
        extremoDer.add(ciudades.get(Algoritmos.getCiudadPartida()));
        ciudadesVisitadas.add(ciudades.get(Algoritmos.getCiudadPartida()));

        Punto ciudadActualIzq = ciudades.get(Algoritmos.getCiudadPartida());
        Punto ciudadActualDer = ciudades.get(Algoritmos.getCiudadPartida());

        while (ciudadesVisitadas.size() < ciudades.size()) {
            // buscamos unidireccionalmente y lo dejamos en extremo de la derecna
            double minDistanceDer = Double.MAX_VALUE, minDistanceIzq = Double.MAX_VALUE;
            Punto destinoDer = null, destinoIzq = null;

            for (Punto destino : ciudades) {
                if (ciudadesVisitadas.size() == 1 && !ciudadesVisitadas.contains(destino)) {
                    // lo queremos agregar en el extremo de la derecha
                    double dist = distancia(ciudadActualDer, destino);
                    if (dist < minDistanceDer) {
                        minDistanceDer = dist;
                        destinoDer = destino;
                    }
                } else {
                    // comienza la búsqueda bidireccional
                    if (!ciudadesVisitadas.contains(destino)) {
                        // calculamos derecha
                        double dist = distancia(ciudadActualIzq, destino);
                        if (dist < minDistanceIzq) {
                            minDistanceIzq = dist;
                            destinoIzq = destino;
                        }

                        // calculamos der
                        dist = distancia(ciudadActualDer, destino);
                        if (dist < minDistanceDer) {
                            minDistanceDer = dist;
                            destinoDer = destino;
                        }
                    }
                }
            }

            // hacemos la selecion
            if (minDistanceIzq <= minDistanceDer) {
                // nos quedams con el punto de la izquierdo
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

        // calculamos la distancia que nos quda por detrás
        distanciaTotal += distancia(extremoIzq.getLast(), extremoDer.getLast());

        // MONTAR LA RUTA
        //ArrayList<Arista> rutaAristas = new ArrayList<>(extremoAristaIzq);
        Camino c = new Camino();
        for (int i = cIzq.getSize() - 1; i >= 0; i++) {
            cDer.addPar(cIzq.getPar(i));
        }

        double end = System.nanoTime();
        return new ResultadoCamino("Exhaustivo Bidirecional", cDer, Algoritmos.getCalculadas(), (long) ((end - start) / 1e6));
    }

    public static ResultadoCamino podaBidireccional(List<Punto> ciudades) {
        Algoritmos.setParameters();
        double start = System.nanoTime();

        ArrayList<Punto> ciudadesVisitadas = new ArrayList<>();

        // extremos
        ArrayList<Punto> extremoDer = new ArrayList<>();
        ArrayList<Punto> extremoIzq = new ArrayList<>();
        //ArrayList<Arista> extremoAristaIzq = new ArrayList<>();
        Camino cIzq = new Camino();
        //ArrayList<Arista> extremoAristaDer = new ArrayList<>();
        Camino cDer = new Camino();

        extremoIzq.add(ciudades.get(Algoritmos.getCiudadPartida()));
        extremoDer.add(ciudades.get(Algoritmos.getCiudadPartida()));
        ciudadesVisitadas.add(ciudades.get(Algoritmos.getCiudadPartida()));

        Punto ciudadActualIzq = ciudades.get(Algoritmos.getCiudadPartida());
        Punto ciudadActualDer = ciudades.get(Algoritmos.getCiudadPartida());

        while (ciudadesVisitadas.size() < ciudades.size()) {
            // buscamos unidireccionalmente y lo dejamos en extremo de la derecna
            double minDistanceDer = Double.MAX_VALUE, minDistanceIzq = Double.MAX_VALUE;
            Punto destinoDer = null, destinoIzq = null;

            for (Punto destino : ciudades) {
                if (ciudadesVisitadas.size() == 1 && !ciudadesVisitadas.contains(destino)) {
                    // lo queremos agregar en el extremo de la derecha
                    double dist = distancia(ciudadActualDer, destino);
                    if (dist < minDistanceDer) {
                        minDistanceDer = dist;
                        destinoDer = destino;
                    }
                } else {
                    // comienza la búsqueda bidireccional
                    if (!ciudadesVisitadas.contains(destino)) {
                        double dist = 0;
                        // calculamos derecha
                        if (Math.abs(ciudadActualIzq.getX() - destino.getX()) < minDistanceIzq) {
                            dist = distancia(ciudadActualIzq, destino);
                            if (dist < minDistanceIzq) {
                                minDistanceIzq = dist;
                                destinoIzq = destino;
                            }
                        }

                        // calculamos der
                        if (Math.abs(ciudadActualDer.getX() - destino.getX()) < minDistanceDer) {
                            dist = distancia(ciudadActualDer, destino);
                            if (dist < minDistanceDer) {
                                minDistanceDer = dist;
                                destinoDer = destino;
                            }
                        }
                    }
                }
            }

            // hacemos la selecion
            if (minDistanceIzq <= minDistanceDer) {
                // nos quedams con el punto de la izquierdo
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

        // calculamos la distancia que nos quda por detrás
        distanciaTotal += distancia(extremoIzq.getLast(), extremoDer.getLast());

        // MONTAR LA RUTA
        //ArrayList<Arista> rutaAristas = new ArrayList<>(extremoAristaIzq);
        Camino c = new Camino();
        for (int i = cIzq.getSize() - 1; i >= 0; i++) {
            cDer.addPar(cIzq.getPar(i));
        }

        double end = System.nanoTime();
        return new ResultadoCamino("Poda Bidirecional", c, Algoritmos.getCalculadas(), (long) ((end - start) / 1e6));
    }

}
