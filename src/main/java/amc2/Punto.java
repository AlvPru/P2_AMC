/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package amc2;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 *
 * @author Álvaro Pérez Romero y Daniel Marchena Jiménez
 */
public class Punto implements Comparable<Punto> {

    private int id;
    private double x;
    private double y;

    public Punto(int id, double x, double y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public boolean equals(Punto p) {
        return x == p.getX() && y == p.getY();
    }

    public double distancia(Punto p) {
        return Math.sqrt(Math.pow(x - p.getX(), 2) + Math.pow(y - p.getY(), 2));
    }

    @Override
    public String toString() {
        return String.format("X: %f Y: %f", x, y);
    }

    @Override
    public int compareTo(Punto o) {
        if (x == o.getX()) {
            return 0;
        } else if (x > o.getX()) {
            return 1;
        } else {
            return -1;
        }
    }

    public static List<Punto> GenerarPuntosAleatorios(int nPuntos, int maxX, int maxY) {
        List<Punto> puntos = new ArrayList<>();

        Random r = new Random(System.nanoTime());

        for (int i = 0; i < nPuntos; i++) {
            puntos.add(new Punto(i, r.nextDouble(maxX), r.nextDouble(maxY)));
        }

        return puntos;
    }

    public static List<Punto> GenerarPuntosAleatorios(int nPuntos) {
        List<Punto> puntos = new ArrayList<>();

        Random r = new Random(System.nanoTime());

        for (int i = 0; i < nPuntos; i++) {
            puntos.add(new Punto(i, r.nextDouble(), r.nextDouble()));
        }

        return puntos;
    }

    public static List<Punto> GenerarPuntosAleatorios() {
        List<Punto> puntos = new ArrayList<>();

        Random r = new Random(System.nanoTime());

        for (int i = 0; i < 100; i++) {
            puntos.add(new Punto(i, r.nextDouble(100), r.nextDouble(100)));
        }

        return puntos;
    }

    /*public static int PedirNumeroDePuntos() throws Exception {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Número de puntos");
        dialog.setHeaderText("Generar puntos aleatorios");
        dialog.setContentText("Ingrese el número de puntos (n):");

        Optional<String> result = dialog.showAndWait();

        if (result.isPresent()) {
            try {
                return Integer.parseInt(result.get());
            } catch (NumberFormatException e) {
                System.out.println("El valor ingresado no es un número válido.");
            }
        }

        throw new Exception("No se ha ingresado un numero valido");
    }*/

    public static double[] GetDimensions(List<Punto> puntos) {
        double minX = Double.MAX_VALUE, maxX = Double.MIN_VALUE, minY = Double.MAX_VALUE, maxY = Double.MIN_VALUE;

        for (Punto p : puntos) {
            if (p.x < minX) {
                minX = p.x;
            }
            if (p.y < minY) {
                minY = p.y;
            }
            if (p.x > maxX) {
                maxX = p.x;
            }
            if (p.y > maxY) {
                maxY = p.y;
            }
        }
        
        return new double[] {minX, maxX, minY, maxY};
    }
    
    public double getXEscalado(double minX, double escala) {
        return (x - minX) * escala;
    }
    
    public double getYEscalado(double minY, double escala) {
        return (y - minY) * escala;
    }
}
