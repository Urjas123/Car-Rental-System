package Recipt;

import java.sql.*;

public class Receipt {
    public static double calculateFare(String carType, int days) {
        double ratePerDay;
        switch (carType.toLowerCase()) {
            case "sedan": ratePerDay = 50.0; break;
            case "suv": ratePerDay = 70.0; break;
            case "luxury": ratePerDay = 100.0; break;
            default: ratePerDay = 30.0; break;
        }
        return ratePerDay * days;
    }

    public static void generateReceipt(Connection conn, int bookingId) throws SQLException {
        String query = "SELECT u.name, c.name AS car_name, b.start_date, b.end_date FROM booking b JOIN user u ON b.user_id = u.id JOIN car c ON b.car_id = c.id WHERE b.id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, bookingId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String userName = rs.getString("name");
                String carName = rs.getString("car_name");
                Date startDate = rs.getDate("start_date");
                Date endDate = rs.getDate("end_date");

                long days = (endDate.getTime() - startDate.getTime()) / (1000 * 60 * 60 * 24);
                double fare = calculateFare(carName, (int) days);

                System.out.println("Receipt:");
                System.out.println("User: " + userName);
                System.out.println("Car: " + carName);
                System.out.println("Start Date: " + startDate);
                System.out.println("End Date: " + endDate);
                System.out.println("Total Fare: $" + fare);
            } else {
                System.out.println("Booking not found.");
            }
        }
    }
}

