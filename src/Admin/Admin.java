package Admin;
import Car.*;
import java.sql.*;

public class Admin {
    private String adminName;

    public void addCar(Connection conn, Car car) throws SQLException {
        car.addCarToDatabase(conn);
    }

    public void removeCar(Connection conn, String registrationNumber) throws SQLException {
        Car.removeCarFromDatabase(conn, registrationNumber);
    }

    public ResultSet viewAllCars(Connection conn) throws SQLException {
        String query = "SELECT * FROM car";
        return conn.createStatement().executeQuery(query);
    }

    public void updateCarServiceStatus(Connection conn, String registrationNumber, boolean status) throws SQLException {
        String query = "UPDATE car SET service_done = ? WHERE registration_number = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setBoolean(1, status);
            pstmt.setString(2, registrationNumber);
            pstmt.executeUpdate();
        }
    }
}
