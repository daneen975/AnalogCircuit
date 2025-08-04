/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package coe318.lab7;

/**
 * This is the class that is the template for the resistor  circuit element 
 * @author Daneen Ashaf
 */


public class Resistor {
    private static int resistorCount = 0;
    private final int resistorId;
    private final Node node1;
    private final Node node2;
    private final double resistance;

    public Resistor(Node node1, Node node2, double resistance) {
        this.node1 = node1;
        this.node2 = node2;
        this.resistance = resistance;
        this.resistorId = ++resistorCount;
    }

    public int getResistorId() {
        return resistorId;
    }

    public double getResistance() {
        return resistance;
    }

    @Override
    public String toString() {
        return "R" + resistorId + " " + node1.getId() + " " + node2.getId() + " " + resistance;
    }
}
