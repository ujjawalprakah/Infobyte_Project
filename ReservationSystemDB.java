import java.sql.*;
import java.util.*;

public class ReservationSystemDB {

    static final String URL = "jdbc:mysql://localhost:3306/reservation_db";
    static final String USER = "root";       // change if needed
    static final String PASSWORD = "root";   // change if needed

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        if (login()) {
            while (true) {
                System.out.println("\n--- ONLINE RESERVATION SYSTEM ---");
                System.out.println("1. Reservation");
                System.out.println("2. Cancellation");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine(); // Scanner buffer clear karne ke liye

                switch (choice) {
                    case 1: reservation(); break;
                    case 2: cancellation(); break;
                    case 3: System.out.println("Thank You!"); return;
                    default: System.out.println("Invalid choice");
                }
            }
        } else {
            System.out.println("Login Failed!");
        }
    }

    // LOGIN
    static boolean login() {
        System.out.print("Username: ");
        String username = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        String query = "SELECT * FROM users WHERE username=? AND password=?";
        
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // RESERVATION
    static void reservation() {
        // PNR generation (100000 se 999999 tak tak ka unique 6-digit number)
        int pnr = 100000 + new Random().nextInt(900000);

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Train No: ");
        int trainNo = sc.nextInt();
        sc.nextLine(); // Buffer clear

        System.out.print("Class Type: ");
        String classType = sc.nextLine();

        System.out.print("Journey Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        // Safe Insert Query specifying columns
        String query = "INSERT INTO reservations (pnr, name, train_no, class_type, journey_date, from_station, to_station) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, pnr);
            ps.setString(2, name);
            ps.setInt(3, trainNo);
            ps.setString(4, classType);
            ps.setString(5, date);
            ps.setString(6, from);
            ps.setString(7, to);

            ps.executeUpdate();
            System.out.println("Reservation Successful! Your PNR: " + pnr);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CANCELLATION
    static void cancellation() {
        System.out.print("Enter PNR: ");
        int pnr = sc.nextInt();
        sc.nextLine(); // Buffer clear

        String checkQuery = "SELECT name FROM reservations WHERE pnr=?";
        
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement check = con.prepareStatement(checkQuery)) {
            
            check.setInt(1, pnr);

            try (ResultSet rs = check.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Ticket Found! Passenger Name: " + rs.getString("name"));

                    System.out.print("Confirm cancel (yes/no): ");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("yes")) {
                        String deleteQuery = "DELETE FROM reservations WHERE pnr=?";
                        try (PreparedStatement del = con.prepareStatement(deleteQuery)) {
                            del.setInt(1, pnr);
                            del.executeUpdate();
                            System.out.println("Cancelled Successfully!");
                        }
                    } else {
                        System.out.println("Cancellation aborted.");
                    }
                } else {
                    System.out.println("PNR Not Found!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
