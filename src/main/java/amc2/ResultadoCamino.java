/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package amc2;

import amc2.Camino;

/**
 *
 * @author Daniel
 */
public class ResultadoCamino {
    private String nombre;
    private Camino camino;
    private int iteraciones;
    private long tiempo;
    private double distancia;

    public ResultadoCamino() {
        nombre = "";
        camino = new Camino();
        iteraciones = 0;
        tiempo = 0;
        distancia =0;
    }

    public void setIteraciones(int iteraciones) {
        this.iteraciones = iteraciones;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }
    
    public ResultadoCamino(String nombre) {
        this();
        this.nombre = nombre;
    }

    public ResultadoCamino(String nombre, Camino camino, int iteraciones, long tiempo) {
        this.nombre = nombre;
        this.camino = camino;
        this.iteraciones = iteraciones;
        this.tiempo = tiempo;
    }

    public void incrementaIteraciones() {
        iteraciones++;
    }
    
    public void incrementaIteraciones(int n) {
        iteraciones+=n;
    }

    public void setCamino(Camino camino) {
        this.camino = camino;
    }

    public void setTiempo(long tiempo) {
        this.tiempo = tiempo;
    }

    public int getIteraciones() {
        return iteraciones;
    }

    public Camino getCamino() {
        return camino;
    }

    public long getTiempo() {
        return tiempo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return String.format("%f\t%d\t%d", camino.getDistanciaTotal(), iteraciones, tiempo);
    }
}