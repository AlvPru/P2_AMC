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
        return (double)(Math.round(distanciaTotal) * 100.0)/ 100.0;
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
        Punto primero = ciudadesVisitadas.get(0);
        Punto ultimo = ciudadesVisitadas.get(ciudadesVisitadas.size() - 1);
        double distanciaVuelta = distancia(ultimo, primero);
        Algoritmos.distanciaTotal += distanciaVuelta;
        c.addPar(new Par(ultimo, primero, distanciaVuelta));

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
        Punto primero2 = ciudadesVisitadas.get(0);
        Punto ultimo2 = ciudadesVisitadas.get(ciudadesVisitadas.size() - 1);
        double distanciaVuelta2 = distancia(ultimo2, primero2);
        Algoritmos.distanciaTotal += distanciaVuelta2;
        c.addPar(new Par(ultimo2, primero2, distanciaVuelta2));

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
        Punto izqUlt = extremoIzq.get(extremoIzq.size() - 1);
        Punto derUlt = extremoDer.get(extremoDer.size() - 1);
        distanciaTotal += distancia(izqUlt, derUlt);

        // MONTAR LA RUTA (combinando cIzq en orden inverso y cDer en orden)
        Camino ruta = new Camino();
        for (int i = cIzq.getSize() - 1; i >= 0; i--) {
            ruta.addPar(cIzq.getPar(i));
        }
        for (int i = 0; i < cDer.getSize(); i++) {
            ruta.addPar(cDer.getPar(i));
        }

        double end = System.nanoTime();
        return new ResultadoCamino("Exhaustivo Bidirecional", ruta, Algoritmos.getCalculadas(), (long) ((end - start) / 1e6));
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
        Punto izqUlt2 = extremoIzq.get(extremoIzq.size() - 1);
        Punto derUlt2 = extremoDer.get(extremoDer.size() - 1);
        distanciaTotal += distancia(izqUlt2, derUlt2);

        // MONTAR LA RUTA (combinando cIzq en orden inverso y cDer en orden)
        Camino ruta2 = new Camino();
        for (int i = cIzq.getSize() - 1; i >= 0; i--) {
            ruta2.addPar(cIzq.getPar(i));
        }
        for (int i = 0; i < cDer.getSize(); i++) {
            ruta2.addPar(cDer.getPar(i));
        }

        double end = System.nanoTime();
        return new ResultadoCamino("Poda Bidirecional", ruta2, Algoritmos.getCalculadas(), (long) ((end - start) / 1e6));
    }

}
