// import javax.swing.*;
// import java.awt.*;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;
// import java.sql.*;
// import Admin.*;
// import User.*;
// import Receipt.*;
// import Car.*;

// import javax.swing.*;
// import java.awt.*;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;
// import java.sql.*;

// public class CarRentalSystem extends JFrame {
//     private Connection conn;
//     private User loggedInUser = null;

//     public CarRentalSystem() {
//         setTitle("Car Rental System");
//         setSize(400, 300);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);

//         // Establish connection to the MySQL database
//         try {
//             conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/carrentalsystem", "root", "");
//         } catch (SQLException e) {
//             JOptionPane.showMessageDialog(this, "Unable to connect to the database.", "Error", JOptionPane.ERROR_MESSAGE);
//             System.exit(1);
//         }

//         // Main menu panel
//         JPanel panel = new JPanel();
//         panel.setLayout(new GridLayout(3, 1));

//         JButton adminButton = new JButton("Admin");
//         JButton userButton = new JButton("User");
//         JButton exitButton = new JButton("Exit");

//         panel.add(adminButton);
//         panel.add(userButton);
//         panel.add(exitButton);

//         add(panel);

//         // Admin button action
//         adminButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 openAdminPanel();
//             }
//         });

//         // User button action
//         userButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 openUserPanel();
//             }
//         });

//         // Exit button action
//         exitButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 System.exit(0);
//             }
//         });
//     }

//     private void openAdminPanel() {
//         JFrame adminFrame = new JFrame("Admin Panel");
//         adminFrame.setSize(400, 300);
//         adminFrame.setLocationRelativeTo(null);
//         adminFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

//         JPanel panel = new JPanel();
//         panel.setLayout(new GridLayout(5, 1));

//         JButton addCarButton = new JButton("Add Car");
//         JButton removeCarButton = new JButton("Remove Car");
//         JButton viewCarsButton = new JButton("View All Cars");
//         JButton updateServiceButton = new JButton("Update Car Service");
//         JButton backButton = new JButton("Back");

//         panel.add(addCarButton);
//         panel.add(removeCarButton);
//         panel.add(viewCarsButton);
//         panel.add(updateServiceButton);
//         panel.add(backButton);

//         adminFrame.add(panel);

//         // Add Car action
//         addCarButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 addCar();
//             }
//         });

//         // Remove Car action
//         removeCarButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 removeCar();
//             }
//         });

//         // View All Cars action
//         viewCarsButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 viewAllCars();
//             }
//         });

//         // Update Car Service action
//         updateServiceButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 updateCarService();
//             }
//         });

//         // Back button action
//         backButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 adminFrame.dispose();
//             }
//         });

//         adminFrame.setVisible(true);
//     }

//     private void addCar() {
//         JTextField nameField = new JTextField();
//         JTextField typeField = new JTextField();
//         JTextField colorField = new JTextField();
//         JTextField regNumberField = new JTextField();

//         Object[] message = {
//             "Car Name:", nameField,
//             "Car Type:", typeField,
//             "Color:", colorField,
//             "Registration Number:", regNumberField
//         };

//         int option = JOptionPane.showConfirmDialog(null, message, "Add Car", JOptionPane.OK_CANCEL_OPTION);
//         if (option == JOptionPane.OK_OPTION) {
//             String name = nameField.getText();
//             String type = typeField.getText();
//             String color = colorField.getText();
//             String regNumber = regNumberField.getText();

//             try {
//                 Car car = new Car(name, type, color, regNumber, true, true);
//                 car.addCarToDatabase(conn);
//                 JOptionPane.showMessageDialog(null, "Car added successfully.");
//             } catch (SQLException e) {
//                 JOptionPane.showMessageDialog(null, "Error adding car: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }

//     private void removeCar() {
//         String regNumber = JOptionPane.showInputDialog("Enter the Registration Number of the car to remove:");

//         if (regNumber != null) {
//             try {
//                 Car.removeCarFromDatabase(conn, regNumber);
//                 JOptionPane.showMessageDialog(null, "Car removed successfully.");
//             } catch (SQLException e) {
//                 JOptionPane.showMessageDialog(null, "Error removing car: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }

//     private void viewAllCars() {
//         try {
//             ResultSet rs = new Admin().viewAllCars(conn);
//             JTextArea textArea = new JTextArea(10, 30);
//             textArea.setEditable(false);
//             while (rs.next()) {
//                 textArea.append("ID: " + rs.getInt("id") + "\n");
//                 textArea.append("Name: " + rs.getString("name") + "\n");
//                 textArea.append("Type: " + rs.getString("type") + "\n");
//                 textArea.append("Color: " + rs.getString("color") + "\n");
//                 textArea.append("Registration Number: " + rs.getString("registration_number") + "\n");
//                 textArea.append("Available: " + rs.getBoolean("is_available") + "\n");
//                 textArea.append("Service Done: " + rs.getBoolean("service_done") + "\n\n");
//             }
//             JOptionPane.showMessageDialog(null, new JScrollPane(textArea), "All Cars", JOptionPane.INFORMATION_MESSAGE);
//         } catch (SQLException e) {
//             JOptionPane.showMessageDialog(null, "Error retrieving cars: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//         }
//     }

//     private void updateCarService() {
//         String regNumber = JOptionPane.showInputDialog("Enter the Registration Number of the car to update service:");
//         String[] options = {"Yes", "No"};
//         int serviceStatus = JOptionPane.showOptionDialog(null, "Is service done?", "Update Car Service",
//                 JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

//         if (regNumber != null) {
//             try {
//                 new Admin().updateCarServiceStatus(conn, regNumber, serviceStatus == 0);
//                 JOptionPane.showMessageDialog(null, "Car service status updated successfully.");
//             } catch (SQLException e) {
//                 JOptionPane.showMessageDialog(null, "Error updating service status: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }

//     private void openUserPanel() {
//         JFrame userFrame = new JFrame("User Panel");
//         userFrame.setSize(400, 300);
//         userFrame.setLocationRelativeTo(null);
//         userFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

//         JPanel panel = new JPanel();
//         panel.setLayout(new GridLayout(5, 1));

//         JButton loginButton = new JButton("Login");
//         JButton searchCarButton = new JButton("Search Car");
//         JButton bookCarButton = new JButton("Book Car");
//         JButton cancelBookingButton = new JButton("Cancel Booking");
//         JButton backButton = new JButton("Back");

//         panel.add(loginButton);
//         panel.add(searchCarButton);
//         panel.add(bookCarButton);
//         panel.add(cancelBookingButton);
//         panel.add(backButton);

//         userFrame.add(panel);

//         // Login button action
//         loginButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 loginUser();
//             }
//         });

//         // Search Car action
//         searchCarButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 searchCar();
//             }
//         });

//         // Book Car action
//         bookCarButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 bookCar();
//             }
//         });

//         // Cancel Booking action
//         cancelBookingButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 cancelBooking();
//             }
//         });

//         // Back button action
//         backButton.addActionListener(new ActionListener() {
//             @Override
//             public void actionPerformed(ActionEvent e) {
//                 userFrame.dispose();
//             }
//         });

//         userFrame.setVisible(true);
//     }

//     private void loginUser() {
//         JTextField adharField = new JTextField();
//         JTextField nameField = new JTextField();
//         JTextField phoneField = new JTextField();
//         JTextField emailField = new JTextField();

//         Object[] message = {
//             "Adharcard:", adharField,
//             "Name:", nameField,
//             "Phone:", phoneField,
//             "Email:", emailField
//         };

//         int option = JOptionPane.showConfirmDialog(null, message, "Login/Register", JOptionPane.OK_CANCEL_OPTION);
//         if (option == JOptionPane.OK_OPTION) {
//             String adhar = adharField.getText();
//             String name = nameField.getText();
//             String phone = phoneField.getText();
//             String email = emailField.getText();

//             try {
//                 loggedInUser = new User(name, phone, email, adhar);
//                 loggedInUser.registerOrLogin(conn);
//                 JOptionPane.showMessageDialog(null, "Login/Register successful.");
//             } catch (Exception e) {
//                 JOptionPane.showMessageDialog(null, "Error during login/register: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }

//     private void searchCar() {
//         String carType = JOptionPane.showInputDialog("Enter the type of car to search:");

//         if (carType != null) {
//             try {
//                 ResultSet rs = loggedInUser.searchCarByType(conn, carType);
//                 JTextArea textArea = new JTextArea(10, 30);
//                 textArea.setEditable(false);
//                 while (rs.next()) {
//                     textArea.append("ID: " + rs.getInt("id") + "\n");
//                     textArea.append("Name: " + rs.getString("name") + "\n");
//                     textArea.append("Type: " + rs.getString("type") + "\n");
//                     textArea.append("Color: " + rs.getString("color") + "\n");
//                     textArea.append("Registration Number: " + rs.getString("registration_number") + "\n");
//                     textArea.append("Available: " + rs.getBoolean("is_available") + "\n\n");
//                 }
//                 JOptionPane.showMessageDialog(null, new JScrollPane(textArea), "Available Cars", JOptionPane.INFORMATION_MESSAGE);
//             } catch (SQLException e) {
//                 JOptionPane.showMessageDialog(null, "Error searching cars: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }
 // private void searchCar() {
    //     String carType = JOptionPane.showInputDialog("Enter the type of car to search:");

    //     if (carType != null) {
    //         try {
    //             ResultSet rs = loggedInUser.searchCarByType(conn, carType);
    //             JTextArea textArea = new JTextArea(10, 30);
    //             textArea.setEditable(false);
    //             while (rs.next()) {
    //                 textArea.append("ID: " + rs.getInt("id") + "\n");
    //                 textArea.append("Name: " + rs.getString("name") + "\n");
    //                 textArea.append("Type: " + rs.getString("type") + "\n");
    //                 textArea.append("Color: " + rs.getString("color") + "\n");
    //                 textArea.append("Registration Number: " + rs.getString("registration_number") + "\n");
    //                 textArea.append("Available: " + rs.getBoolean("is_available") + "\n\n");
    //             }
    //             JOptionPane.showMessageDialog(null, new JScrollPane(textArea), "Available Cars", JOptionPane.INFORMATION_MESSAGE);
    //         } catch (SQLException e) {
    //             JOptionPane.showMessageDialog(null, "Error searching cars: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    //         }
    //     }
    // }
    
//     private void bookCar() {
//         String carIdStr = JOptionPane.showInputDialog("Enter the ID of the car to book:");
//         String startDateStr = JOptionPane.showInputDialog("Enter the start date (yyyy-mm-dd):");
//         String endDateStr = JOptionPane.showInputDialog("Enter the end date (yyyy-mm-dd):");

//         if (carIdStr != null && startDateStr != null && endDateStr != null) {
//             try {
//                 int carId = Integer.parseInt(carIdStr);
//                 Date startDate = Date.valueOf(startDateStr);
//                 Date endDate = Date.valueOf(endDateStr);

//                 loggedInUser.bookCar(conn, carId, startDate, endDate);

//                 JOptionPane.showMessageDialog(null, "Car booked successfully.");
//             } catch (SQLException | IllegalArgumentException e) {
//                 JOptionPane.showMessageDialog(null, "Error booking car: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }

//     private void cancelBooking() {
//         String bookingIdStr = JOptionPane.showInputDialog("Enter the ID of the booking to cancel:");

//         if (bookingIdStr != null) {
//             try {
//                 int bookingId = Integer.parseInt(bookingIdStr);

//                 loggedInUser.cancelBooking(conn, bookingId);

//                 JOptionPane.showMessageDialog(null, "Booking canceled successfully.");
//             } catch (SQLException | IllegalArgumentException e) {
//                 JOptionPane.showMessageDialog(null, "Error canceling booking: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }

//     public static void main(String[] args) {
//         SwingUtilities.invokeLater(() -> {
//             new CarRentalSystem().setVisible(true);
//         });
//     }
// }
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

import Admin.Admin;
import Car.Car;
import Recipt.Receipt;
import user.User;

public class CarRentalSystemApp extends JFrame {
    private Connection conn;
    private User loggedInUser = null;

    public CarRentalSystemApp() {
        setTitle("Car Rental System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Establish connection to the MySQL database
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/carrentalsystem", "root", "");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Unable to connect to the database.", "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // Main menu panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1));

        JButton adminButton = new JButton("Admin");
        JButton userButton = new JButton("User");
        JButton exitButton = new JButton("Exit");

        panel.add(adminButton);
        panel.add(userButton);
        panel.add(exitButton);

        add(panel);

        // Admin button action
        adminButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openAdminPanel();
            }
        });

        // User button action
        userButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openUserPanel();
            }
        });

        // Exit button action
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void openAdminPanel() {
        JFrame adminFrame = new JFrame("Admin Panel");
        adminFrame.setSize(400, 300);
        adminFrame.setLocationRelativeTo(null);
        adminFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1));

        JButton addCarButton = new JButton("Add Car");
        JButton removeCarButton = new JButton("Remove Car");
        JButton viewCarsButton = new JButton("View All Cars");
        JButton updateServiceButton = new JButton("Update Car Service");
        JButton backButton = new JButton("Back");

        panel.add(addCarButton);
        panel.add(removeCarButton);
        panel.add(viewCarsButton);
        panel.add(updateServiceButton);
        panel.add(backButton);

        adminFrame.add(panel);

        // Add Car action
        addCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCar();
            }
        });

        // Remove Car action
        removeCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeCar();
            }
        });

        // View All Cars action
        viewCarsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewAllCars();
            }
        });

        // Update Car Service action
        updateServiceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateCarService();
            }
        });

        // Back button action
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adminFrame.dispose();
            }
        });

        adminFrame.setVisible(true);
    }

    private void addCar() {
        JTextField nameField = new JTextField();
        JTextField typeField = new JTextField();
        JTextField colorField = new JTextField();
        JTextField regNumberField = new JTextField();

        Object[] message = {
            "Car Name:", nameField,
            "Car Type:", typeField,
            "Color:", colorField,
            "Registration Number:", regNumberField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add Car", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            String type = typeField.getText();
            String color = colorField.getText();
            String regNumber = regNumberField.getText();

            try {
                Car car = new Car(name, type, color, regNumber, true, true);
                car.addCarToDatabase(conn);
                JOptionPane.showMessageDialog(null, "Car added successfully.");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error adding car: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void removeCar() {
        String regNumber = JOptionPane.showInputDialog("Enter the Registration Number of the car to remove:");

        if (regNumber != null) {
            try {
                Car.removeCarFromDatabase(conn, regNumber);
                JOptionPane.showMessageDialog(null, "Car removed successfully.");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error removing car: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void viewAllCars() {
        try {
            ResultSet rs = new Admin().viewAllCars(conn);
            JTextArea textArea = new JTextArea(10, 30);
            textArea.setEditable(false);
            while (rs.next()) {
                textArea.append("ID: " + rs.getInt("id") + "\n");
                textArea.append("Name: " + rs.getString("name") + "\n");
                textArea.append("Type: " + rs.getString("type") + "\n");
                textArea.append("Color: " + rs.getString("color") + "\n");
                textArea.append("Registration Number: " + rs.getString("registration_number") + "\n");
                textArea.append("Available: " + rs.getBoolean("is_available") + "\n");
                textArea.append("Service Done: " + rs.getBoolean("service_done") + "\n\n");
            }
            JOptionPane.showMessageDialog(null, new JScrollPane(textArea), "All Cars", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error retrieving cars: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateCarService() {
        String regNumber = JOptionPane.showInputDialog("Enter the Registration Number of the car to update service:");
        String[] options = {"Yes", "No"};
        int serviceStatus = JOptionPane.showOptionDialog(null, "Is service done?", "Update Car Service",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        if (regNumber != null) {
            try {
                new Admin().updateCarServiceStatus(conn, regNumber, serviceStatus == 0);
                JOptionPane.showMessageDialog(null, "Car service status updated successfully.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error updating service status: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void openUserPanel() {
        JFrame userFrame = new JFrame("User Panel");
        userFrame.setSize(400, 300);
        userFrame.setLocationRelativeTo(null);
        userFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1));

        JButton loginButton = new JButton("Login");
        JButton searchCarButton = new JButton("Search Car");
        JButton bookCarButton = new JButton("Book Car");
        JButton cancelBookingButton = new JButton("Cancel Booking");
        JButton backButton = new JButton("Back");

        panel.add(loginButton);
        panel.add(searchCarButton);
        panel.add(bookCarButton);
        panel.add(cancelBookingButton);
        panel.add(backButton);

        userFrame.add(panel);

        // Login button action
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginUser();
            }
        });

        // Search Car action
        searchCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchCar();
            }
        });

        // Book Car action
        bookCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bookCar();
            }
        });

        // Cancel Booking action
        cancelBookingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelBooking();
            }
        });

        // Back button action
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                userFrame.dispose();
            }
        });

        userFrame.setVisible(true);
    }

    private void loginUser() {
        JTextField adharField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();

        Object[] message = {
            "Aadhar Number:", adharField,
            "Name:", nameField,
            "Phone Number:", phoneField,
            "Email:", emailField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Login/Register", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String adhar = adharField.getText();
            String name = nameField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            try {
                loggedInUser = new User(name, phone, email, adhar);
                loggedInUser.registerOrLogin(conn);
                JOptionPane.showMessageDialog(null, "Login/Register successful.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error during login/register: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

   
    
    private void searchCar() {
        String carType = JOptionPane.showInputDialog("Enter the type of car to search:");
    
        if (carType != null && !carType.trim().isEmpty()) {
            ResultSet rs = null;
            PreparedStatement pstmt = null;
            try {
                pstmt = conn.prepareStatement("SELECT * FROM car WHERE type = ?");
                pstmt.setString(1, carType);
                rs = pstmt.executeQuery();
    
                if (!rs.isBeforeFirst()) {  // Checks if ResultSet is empty
                    JOptionPane.showMessageDialog(null, "No cars found for the specified type.", "No Results", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
    
                JTextArea textArea = new JTextArea(10, 30);
                textArea.setEditable(false);
    
                while (rs.next()) {
                    textArea.append("ID: " + rs.getInt("id") + "\n");
                    textArea.append("Name: " + rs.getString("name") + "\n");
                    textArea.append("Type: " + rs.getString("type") + "\n");
                    textArea.append("Color: " + rs.getString("color") + "\n");
                    textArea.append("Registration Number: " + rs.getString("registration_number") + "\n");
                    textArea.append("Available: " + (rs.getBoolean("is_available") ? "Yes" : "No") + "\n\n");
                }
    
                JOptionPane.showMessageDialog(null, new JScrollPane(textArea), "Available Cars", JOptionPane.INFORMATION_MESSAGE);
    
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error searching cars: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                try {
                    if (rs != null) rs.close();
                    if (pstmt != null) pstmt.close();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error closing resources: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Car type cannot be empty.", "Input Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    

    private void bookCar() {
        String carIdStr = JOptionPane.showInputDialog("Enter the ID of the car to book:");
        String startDateStr = JOptionPane.showInputDialog("Enter the start date (yyyy-mm-dd):");
        String endDateStr = JOptionPane.showInputDialog("Enter the end date (yyyy-mm-dd):");

        if (carIdStr != null && startDateStr != null && endDateStr != null) {
            try {
                int carId = Integer.parseInt(carIdStr);
                Date startDate = Date.valueOf(startDateStr);
                Date endDate = Date.valueOf(endDateStr);

                loggedInUser.bookCar(conn, carId, startDate, endDate);

                JOptionPane.showMessageDialog(null, "Car booked successfully.");
            } catch (SQLException | IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, "Error booking car: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cancelBooking() {
        String bookingIdStr = JOptionPane.showInputDialog("Enter the ID of the booking to cancel:");

        if (bookingIdStr != null) {
            try {
                int bookingId = Integer.parseInt(bookingIdStr);

                loggedInUser.cancelBooking(conn, bookingId);

                JOptionPane.showMessageDialog(null, "Booking canceled successfully.");
            } catch (SQLException | IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, "Error canceling booking: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CarRentalSystemApp().setVisible(true);
        });
    }
}
