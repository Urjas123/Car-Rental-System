package user;

import java.sql.*;
import java.util.LinkedList;

import Car.Car;

public class User 
{
    private String adharcard;
    private String name;
    private String phone;
    private String email;
     private LinkedList<Car> bookedCars;

    public User(String adharcard, String name, String phone, String email) {
        this.adharcard = adharcard;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.bookedCars = new LinkedList<>();
    }

    public void registerOrLogin(Connection conn) throws SQLException {
        // Check if user already exists
        if (login(conn, adharcard) == null) {
            // User does not exist, so register
            String query = "INSERT INTO user (adharcard, name, phone, email) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, adharcard);
                pstmt.setString(2, name);
                pstmt.setString(3, phone);
                pstmt.setString(4, email);
                pstmt.executeUpdate();
            }
        } else {
            // Optionally, you could update user details if needed
        }
    }

    public static User login(Connection conn, String adharcard) throws SQLException {
        String query = "SELECT * FROM user WHERE adharcard = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, adharcard);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new User(rs.getString("adharcard"), rs.getString("name"), rs.getString("phone"), rs.getString("email"));
            } else {
                return null;
            }
        }
    }

    public ResultSet searchCarByType(Connection conn, String type) throws SQLException {
        String query = "SELECT * FROM car WHERE type = ? AND is_available = true";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, type);
            return pstmt.executeQuery();
        }
    }

    public void bookCar(Connection conn, int carId, Date startDate, Date endDate) throws SQLException {
        // Check if car is available
        String checkCarQuery = "SELECT is_available FROM car WHERE id = ?";
        try (PreparedStatement checkCarStmt = conn.prepareStatement(checkCarQuery)) {
            checkCarStmt.setInt(1, carId);
            ResultSet rs = checkCarStmt.executeQuery();
            if (rs.next() && rs.getBoolean("is_available")) {
                // Book the car
                String bookQuery = "INSERT INTO booking (user_id, car_id, start_date, end_date) VALUES ((SELECT id FROM user WHERE adharcard = ?), ?, ?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(bookQuery)) {
                    pstmt.setString(1, this.adharcard);
                    pstmt.setInt(2, carId);
                    pstmt.setDate(3, startDate);
                    pstmt.setDate(4, endDate);
                    pstmt.executeUpdate();

                    // Update car availability
                    String updateCarQuery = "UPDATE car SET is_available = false WHERE id = ?";
                    try (PreparedStatement updateCarStmt = conn.prepareStatement(updateCarQuery)) {
                        updateCarStmt.setInt(1, carId);
                        updateCarStmt.executeUpdate();
                    }
                }
            } else {
                throw new SQLException("Car is not available.");
            }
        }
        Car bookedCar = getCarById(conn, carId);
        if (bookedCar != null) {
            bookedCars.add(bookedCar);
        
    }
}

    public void cancelBooking(Connection conn, int bookingId) throws SQLException {
        // Delete booking and update car availability
        String cancelBookingQuery = "DELETE FROM booking WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(cancelBookingQuery)) {
            pstmt.setInt(1, bookingId);
            pstmt.executeUpdate();

            // Update car availability
            String updateCarQuery = "UPDATE car SET is_available = true WHERE id = (SELECT car_id FROM booking WHERE id = ?)";
            try (PreparedStatement updateCarStmt = conn.prepareStatement(updateCarQuery)) {
                updateCarStmt.setInt(1, bookingId);
                updateCarStmt.executeUpdate();
            }
        }
        Car canceledCar = getCarByBookingId(conn, bookingId);
        if (canceledCar != null) {
            bookedCars.remove(canceledCar);
        }
    }
    
        private Car getCarById(Connection conn, int carId) throws SQLException {
            Car car = null;
            PreparedStatement pstmt = null;
            ResultSet rs = null;
            try {
                String query = "SELECT * FROM car WHERE id = ?";
                pstmt = conn.prepareStatement(query);
                pstmt.setInt(1, carId);
                rs = pstmt.executeQuery();
        
                if (rs.next()) {
                    // Assuming the Car class has a constructor that matches this
                    car = new Car(
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("color"),
                        rs.getString("registration_number"),
                        rs.getBoolean("is_available"),
                        rs.getBoolean("service_done")
                    );
                }
            } finally {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
            }
            return car;
             
    }
    private Car getCarByBookingId(Connection conn, int bookingId) throws SQLException {
        Car car = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            // Query to get the car ID from the booking table
            String query = "SELECT car_id FROM booking WHERE id = ?";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, bookingId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                int carId = rs.getInt("car_id");
    
                // Use the previously defined getCarById method to retrieve the car details
                car = getCarById(conn, carId);
            }
        } finally {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
        }
        
        return car;
    }
    
    public LinkedList<Car> getBookedCars() {
        return bookedCars;
    }
}
