package Car;

import java.sql.*;

public class Car {
    private String name;
    private String type;
    private String color;
    private String registrationNumber;
    private boolean isAvailable;
    private boolean serviceDone;

    public Car(String name, String type, String color, String registrationNumber, boolean isAvailable, boolean serviceDone) {
        this.name = name;
        this.type = type;
        this.color = color;
        this.registrationNumber = registrationNumber;
        this.isAvailable = isAvailable;
        this.serviceDone = serviceDone;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public String getColor() { return color; }
    public String getRegistrationNumber() { return registrationNumber; }
    public boolean isAvailable() { return isAvailable; }
    public boolean isServiceDone() { return serviceDone; }

    public void addCarToDatabase(Connection conn) throws SQLException {
        String query = "INSERT INTO car (name, type, color, registration_number, is_available, service_done) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, name);
            pstmt.setString(2, type);
            pstmt.setString(3, color);
            pstmt.setString(4, registrationNumber);
            pstmt.setBoolean(5, isAvailable);
            pstmt.setBoolean(6, serviceDone);
            pstmt.executeUpdate();
        }
    }

    public static void removeCarFromDatabase(Connection conn, String registrationNumber) throws SQLException {
        String query = "DELETE FROM car WHERE registration_number = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, registrationNumber);
            pstmt.executeUpdate();
        }
    }

    public static ResultSet getAvailableCars(Connection conn) throws SQLException {
        String query = "SELECT * FROM car WHERE is_available = true AND service_done = true";
        return conn.createStatement().executeQuery(query);
    }
}
