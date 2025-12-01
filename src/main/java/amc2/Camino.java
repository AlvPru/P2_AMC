/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package amc2;

import Modelo.Par;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Daniel
 */
public class Camino {

    private final List<Par> pares;

    public Camino() {
        pares = new ArrayList<>();
    }

    public int getSize() {
        return pares.size();
    }

    public Par getPar(int i) {
        return pares.get(i);
    }

    public void addPar(Par par) {
        pares.add(par);
    }

    public double getDistanciaTotal() {
        double suma = 0;

        for (Par par : pares) {
            suma += par.getDistancia();
        }

        return suma;
    }
}
