import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Driver class
class Driver {
    String name;
    boolean available = true;

    Driver(String name) {
        this.name = name;
    }
}

// RideBookingSystem class
class RideBookingSystem {
    private List<Driver> drivers;
    private List<String> rideHistory;

    public RideBookingSystem() {
        drivers = new ArrayList<>();
        rideHistory = new ArrayList<>();
        drivers.add(new Driver("Driver1"));
        drivers.add(new Driver("Driver2"));
    }

    public synchronized String bookRide(String user, String type, int distance) {
        for (Driver d : drivers) {
            if (d.available) {
                d.available = false;
                double fare = type.equals("Car") ? distance * 10 : distance * 5;
                String result = user + " booked " + type + " ride with " + d.name + " | Fare: ₹" + fare;
                rideHistory.add(result);
                return result;
            }
        }
        return "❌ No drivers available!";
    }

    public List<String> getRideHistory() {
        return rideHistory;
    }
}

// Main GUI class
public class RideBookingGUI {
    private RideBookingSystem system;

    public RideBookingGUI() {
        system = new RideBookingSystem();

        JFrame frame = new JFrame("Ride Booking System");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField userField = new JTextField(10);
        JComboBox<String> typeBox = new JComboBox<>(new String[]{"Bike", "Car"});
        JTextField distField = new JTextField(5);
        JButton bookButton = new JButton("Book Ride");
        JTextArea output = new JTextArea(10, 40);

        JPanel panel = new JPanel();
        panel.add(new JLabel("User:"));
        panel.add(userField);
        panel.add(new JLabel("Type:"));
        panel.add(typeBox);
        panel.add(new JLabel("Distance:"));
        panel.add(distField);
        panel.add(bookButton);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(output), BorderLayout.CENTER);

        bookButton.addActionListener(e -> {
            String user = userField.getText();
            String type = (String) typeBox.getSelectedItem();
            int dist = Integer.parseInt(distField.getText());
            String result = system.bookRide(user, type, dist);

            // ✅ Fix: show "No drivers available!" as well
            if (result.equals("❌ No drivers available!")) {
                output.setText(String.join("\n", system.getRideHistory()) + "\n" + result);
            } else {
                output.setText(String.join("\n", system.getRideHistory()));
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RideBookingGUI::new);
    }
}
