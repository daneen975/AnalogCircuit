package coe318.lab7;

public class Voltage {
    private static int voltageCount = 0;
    private final int voltageId;
    private final Node node1; // Positive terminal
    private final Node node2; // Negative terminal
    private final double voltageValue;

    public Voltage(Node node1, Node node2, double voltageValue) {
        this.node1 = node1;
        this.node2 = node2;
        this.voltageValue = voltageValue;
        this.voltageId = ++voltageCount;
    }

    public int getVoltageId() {
        return voltageId;
    }

    public double getVoltageValue() {
        return voltageValue;
    }

    @Override
    public String toString() {
        // Ensure correct order: node1 = positive, node2 = negative
        return "V" + voltageId + " " + node1.getId() + " " + node2.getId() + " DC " + voltageValue;
    }
}
