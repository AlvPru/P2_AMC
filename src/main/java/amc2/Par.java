/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package amc2;

import Modelo.Punto;

/**
 *
 * @author 34646
 */
public class Par {

    private Punto p1;
    private Punto p2;
    private double distancia;

    public Par(Punto p1, Punto p2, double distancia) {
        this.p1 = p1;
        this.p2 = p2;
        this.distancia = distancia;
    }

    public double getDistancia() {
        return p1.distancia(p2);
    }

    public Punto getP1() {
        return p1;
    }

    public Punto getP2() {
        return p2;
    }

}
