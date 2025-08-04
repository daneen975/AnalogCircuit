package coe318.lab7;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private final ArrayList<Object> components; // Stores Voltage and Resistor objects
    private final ArrayList<Node> nodes;

    public UserInterface() {
        components = new ArrayList<>();
        nodes = new ArrayList<>();
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please input your circuit elements in the correct format. " +
                "Follow the format [v/r] [node1] [node2] [resistance/Voltage]");
        System.out.println("Type 'spice' to display the spice description or 'end' to end the program");

        while (true) {
            String userInput = scanner.nextLine().trim();
            if (userInput.equalsIgnoreCase("end")) {
                System.out.println("All Done");
                break;
            }

            if (userInput.equalsIgnoreCase("spice")) {
                printSpiceDescription();
                continue;
            }

            String[] userLineParts = userInput.split("\\s+");
            if (userLineParts.length != 4) {
                System.out.println("Invalid input format. Please try again.");
                continue;
            }

            try {
                String componentType = userLineParts[0].toLowerCase();
                int node1Id = Integer.parseInt(userLineParts[1]);
                int node2Id = Integer.parseInt(userLineParts[2]);
                double value = Double.parseDouble(userLineParts[3]);

                Node node1 = getNode(node1Id);
                Node node2 = getNode(node2Id);

                if (componentType.equals("v")) {
                    Voltage voltage = new Voltage(node1, node2, value);
                    components.add(voltage);
                } else if (componentType.equals("r")) {
                    Resistor resistor = new Resistor(node1, node2, value);
                    components.add(resistor);
                } else {
                    System.out.println("Unknown component type. Use 'v' for voltage or 'r' for resistor.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid numeric value. Please try again.");
            }
        }

        scanner.close();
    }

    private Node getNode(int id) {
        // Check if the node already exists
        for (Node node : nodes) {
            if (node.getId() == id) {
                return node;
            }
        }

        // If not, create a new node and add it to the list
        Node newNode = new Node(id);
        nodes.add(newNode);
        return newNode;
    }

    private void printSpiceDescription() {
        for (Object component : components) {
            System.out.println(component.toString());
        }
    }

    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.start();
    }
}
