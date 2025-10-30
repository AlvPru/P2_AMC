/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Clase: Resultado
 * Representa el resultado obtenido al ejecutar un algoritmo que busca
 * el par de puntos más cercanos (u otra comparación). 
 * Contiene información como el nombre del algoritmo, el par encontrado,
 * las iteraciones realizadas y el tiempo de ejecución.
 */
package Modelo;

/**
 * @author Juan Rafael Reyes
 */
public class Resultado {
    
    // Nombre del algoritmo o método que produjo este resultado
    private String nombre;
    
    // Par de puntos resultante (por ejemplo, los más cercanos)
    private Par par;
    
    // Número total de iteraciones realizadas durante el cálculo
    private int iteraciones;
    
    // Tiempo total de ejecución del algoritmo (en milisegundos)
    private long tiempo;

    /**
     * Constructor por defecto: inicializa los valores con datos vacíos o nulos
     */
    public Resultado() {
        nombre = "";
        par = new Par();
        iteraciones = 0;
        tiempo = 0;
    }
    
    /**
     * Constructor que solo define el nombre del algoritmo.
     * Útil para iniciar el objeto antes de calcular resultados.
     */
    public Resultado(String nombre) {
        this.nombre = nombre;
        par = new Par();
        iteraciones = 0;
        tiempo = 0;
    }

    /**
     * Constructor completo: permite definir todos los valores del resultado.
     * @param nombre Nombre del algoritmo.
     * @param par Par de puntos obtenido.
     * @param iteraciones Número de iteraciones ejecutadas.
     * @param tiempo Tiempo total de ejecución.
     */
    public Resultado(String nombre, Par par, int iteraciones, long tiempo) {
        this.nombre = nombre;
        this.par = par;
        this.iteraciones = iteraciones;
        this.tiempo = tiempo;
    }

    /**
     * Incrementa el contador de iteraciones en una unidad.
     */
    public void incrementaIteraciones() {
        iteraciones++;
    }
    
    /**
     * Incrementa el contador de iteraciones en 'n' unidades.
     * @param n Número de iteraciones a añadir.
     */
    public void incrementaIteraciones(int n) {
        iteraciones += n;
    }

    // --- Métodos SETTERS ---
    
    public void setPar(Par par) {
        this.par = par;
    }

    public void setTiempo(long tiempo) {
        this.tiempo = tiempo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // --- Métodos GETTERS ---

    public int getIteraciones() {
        return iteraciones;
    }

    public Par getPar() {
        return par;
    }

    public long getTiempo() {
        return tiempo;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Representa el resultado como texto formateado:
     * muestra los puntos, la distancia, las iteraciones y el tiempo.
     */
    @Override
    public String toString() {
        return String.format("%s\t%s\t%f\t%d\t%d", 
                par.getP1(), par.getP2(), par.getDistancia(), iteraciones, tiempo);
    }
}
