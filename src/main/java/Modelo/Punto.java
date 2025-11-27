/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import javafx.scene.control.TextInputDialog;

/**
 * Clase Punto:
 * Representa un punto en el plano cartesiano con coordenadas X e Y.
 * Cada punto tiene además un identificador único (id).
 * 
 * Se utiliza en los algoritmos de búsqueda de la distancia mínima entre pares de puntos.
 * 
 * @author Juan Rafael Reyes
 */
public class Punto implements Comparable<Punto> {
 
    // Atributos que representan el identificador y las coordenadas del punto
    private int id;
    private double x;
    private double y;

    /**
     * Constructor principal de la clase Punto.
     * 
     * @param id Identificador único del punto.
     * @param x Coordenada X del punto.
     * @param y Coordenada Y del punto.
     */
    public Punto(int id, double x, double y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }
    
    // --- Métodos de acceso (getters) ---
    
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    /**
     * Compara si dos puntos son iguales en coordenadas.
     * 
     * @param p Punto a comparar.
     * @return true si las coordenadas X e Y son idénticas, false en caso contrario.
     */
    public boolean equals(Punto p) {
        return x == p.getX() && y == p.getY();
    }

    /**
     * Calcula la distancia euclidiana entre el punto actual y otro punto.
     * 
     * @param p Punto con el que se calcula la distancia.
     * @return Distancia euclidiana entre ambos puntos.
     */
    public double distancia(Punto p) {
        return Math.sqrt(Math.pow(x - p.getX(), 2) + Math.pow(y - p.getY(), 2));
    }

    /**
     * Representación en texto del punto, mostrando sus coordenadas.
     */
    @Override
    public String toString() {
        return String.format("X: %f Y: %f", x, y);
    }

    /**
     * Permite comparar dos puntos según su coordenada X.
     * Esto es útil para ordenar listas de puntos antes de aplicar los algoritmos.
     * 
     * @param o Punto a comparar.
     * @return -1 si el punto actual está a la izquierda, 1 si está a la derecha, 0 si tienen la misma X.
     */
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
    
    // --- Métodos estáticos para generar listas de puntos aleatorios ---

    /**
     * Genera una lista de puntos aleatorios con coordenadas dentro de un rango dado.
     * 
     * @param nPuntos Número de puntos a generar.
     * @param maxX Valor máximo para la coordenada X.
     * @param maxY Valor máximo para la coordenada Y.
     * @return Lista de puntos generados aleatoriamente.
     */
    public static ArrayList<Punto> GenerarPuntosAleatorios(int nPuntos, int maxX, int maxY) {
        ArrayList<Punto> puntos = new ArrayList<>();
        Random r = new Random(System.nanoTime());

        for (int i = 0; i < nPuntos; i++) {
            puntos.add(new Punto(i, r.nextDouble(maxX), r.nextDouble(maxY)));
        }

        return puntos;
    }

    /**
     * Genera puntos aleatorios con coordenadas entre 0 y 1.
     * 
     * @param nPuntos Número de puntos a generar.
     * @return Lista de puntos con coordenadas normalizadas.
     */
    public static List<Punto> GenerarPuntosAleatorios(int nPuntos) {
        List<Punto> puntos = new ArrayList<>();
        Random r = new Random(System.nanoTime());

        for (int i = 0; i < nPuntos; i++) {
            puntos.add(new Punto(i, r.nextDouble(), r.nextDouble()));
        }

        return puntos;
    }

    /**
     * Genera una lista predeterminada de 100 puntos aleatorios con valores de 0 a 100.
     * 
     * @return Lista de puntos generados.
     */
    public static List<Punto> GenerarPuntosAleatorios() {
        List<Punto> puntos = new ArrayList<>();
        Random r = new Random(System.nanoTime());

        for (int i = 0; i < 100; i++) {
            puntos.add(new Punto(i, r.nextDouble(100), r.nextDouble(100)));
        }

        return puntos;
    }

    /**
     * Muestra un cuadro de diálogo para que el usuario introduzca el número de puntos a generar.
     * 
     * @return Número de puntos introducido por el usuario.
     * @throws Exception si el usuario no introduce un número válido.
     */
    public static int PedirNumeroDePuntos() throws Exception {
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

        throw new Exception("No se ha ingresado un número válido");
    }

    /**
     * Calcula las dimensiones mínimas y máximas (en X y Y) de una lista de puntos.
     * Esto se usa para escalar los puntos en la interfaz gráfica.
     * 
     * @param puntos Lista de puntos.
     * @return Arreglo con los valores: {minX, maxX, minY, maxY}.
     */
    public static double[] GetDimensions(List<Punto> puntos) {
        double minX = Double.MAX_VALUE, maxX = Double.MIN_VALUE;
        double minY = Double.MAX_VALUE, maxY = Double.MIN_VALUE;

        for (Punto p : puntos) {
            if (p.x < minX) minX = p.x;
            if (p.y < minY) minY = p.y;
            if (p.x > maxX) maxX = p.x;
            if (p.y > maxY) maxY = p.y;
        }
        
        return new double[] {minX, maxX, minY, maxY};
    }
    
    /**
     * Escala la coordenada X de un punto a las dimensiones de la ventana.
     * 
     * @param minX Valor mínimo de X en el conjunto de puntos.
     * @param escala Factor de escala calculado según el tamaño del lienzo.
     * @return Coordenada X escalada.
     */
    public double getXEscalado(double minX, double escala) {
        return (x - minX) * escala;
    }
    
    /**
     * Escala la coordenada Y de un punto a las dimensiones de la ventana.
     * 
     * @param minY Valor mínimo de Y en el conjunto de puntos.
     * @param escala Factor de escala calculado según el tamaño del lienzo.
     * @return Coordenada Y escalada.
     */
    public double getYEscalado(double minY, double escala) {
        return (y - minY) * escala;
    }
}