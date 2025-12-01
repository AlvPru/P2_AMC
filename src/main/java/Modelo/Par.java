/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 * Clase Par: Representa un par de puntos en el plano y permite calcular la
 * distancia entre ellos. Esta clase se utiliza en los algoritmos para almacenar
 * el par de puntos más cercanos encontrado.
 *
 * @author Juan Rafael Reyes
 */
public class Par {

    // Atributos que representan los dos puntos del par
    private Punto p1;
    private Punto p2;
    private double distancia;

    /**
     * Constructor por defecto. Inicializa los puntos como null, útil cuando se
     * crea un par vacío y se asignan los puntos posteriormente.
     */
    public Par() {
        p1 = null;
        p2 = null;
    }

    /**
     * Constructor con parámetros. Permite crear un par con dos puntos definidos
     * desde el inicio.
     *
     * @param p1 Primer punto del par.
     * @param p2 Segundo punto del par.
     */
    public Par(Punto p1, Punto p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public Par(Punto p1, Punto p2, double distancia) {
        this.p1 = p1;
        this.p2 = p2;
        this.distancia = distancia;
    }

    // Métodos setter y getter para modificar y obtener los puntos del par
    public void setP1(Punto p1) {
        this.p1 = p1;
    }

    public void setP2(Punto p2) {
        this.p2 = p2;
    }

    public Punto getP1() {
        return p1;
    }

    public Punto getP2() {
        return p2;
    }

    /**
     * Calcula la distancia euclidiana entre los dos puntos del par.
     *
     * Si alguno de los puntos es null, devuelve Double.MAX_VALUE, lo que indica
     * que no hay una distancia válida.
     *
     * @return Distancia entre p1 y p2.
     */
    public double getDistancia() {
        if (p1 == null || p2 == null) {
            return Double.MAX_VALUE; // Evita errores si los puntos no están definidos
        }
        // Fórmula de la distancia euclidiana: sqrt((x1-x2)^2 + (y1-y2)^2)
        return Math.sqrt(
                Math.pow(p1.getX() - p2.getX(), 2)
                + Math.pow(p1.getY() - p2.getY(), 2)
        );
    }
}
