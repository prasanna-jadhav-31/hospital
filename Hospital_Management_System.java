package practice;
import java.sql.*;
import java.util.Scanner;

public class Hospital_Management_System {

    static final String url  = "jdbc:mysql://localhost:3306/hospital_db?useSSL=false";
    static final String user = "root";
    static final String password = "root123";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(url, user, password);
             Scanner sc = new Scanner(System.in)) {

            while (true) {
                System.out.println("\n1. Add Doctor ");
                System.out.println("2. View Doctors ");
                System.out.println("3. Add Patient ");
                System.out.println("4. View Patients ");
                System.out.println("5. Book Appt ");
                System.out.println("6. View Appts ");
                System.out.println("7. Admit Ward ");
                System.out.println("8. View Ward ");
                System.out.println("9. Create Bill ");
                System.out.println("10. View Bills ");
                System.out.print("0. Exit ");
                System.out.print("\n Choice: ");
                int ch = Integer.parseInt(sc.nextLine().trim());

                switch (ch) {
                    case 1 -> addDoctor(con, sc);
                    case 2 -> viewTable(con, "SELECT * FROM doctor");
                    case 3 -> addPatient(con, sc);
                    case 4 -> viewTable(con, "SELECT * FROM patient");
                    case 5 -> bookAppointment(con, sc);
                    case 6 -> viewTable(con, "SELECT * FROM appointment");
                    case 7 -> admitWard(con, sc);
                    case 8 -> viewTable(con, "SELECT * FROM emergency_ward");
                    case 9 -> createBill(con, sc);
                    case 10 -> viewTable(con, "SELECT * FROM billing");
                    case 0 -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addDoctor(Connection con, Scanner sc) throws SQLException {
        System.out.print("Doctor name: ");
        String name = sc.nextLine();
        System.out.print("Specialization: ");
        String spec = sc.nextLine();
        System.out.print("Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        PreparedStatement ps = con.prepareStatement("INSERT INTO doctor(name, specialization, fee) VALUES(?, ?, ?)");
        ps.setString(1, name);
        ps.setString(2, spec);
        ps.setDouble(3, fee);
        ps.executeUpdate();
        System.out.println("Doctor added.");
    }

    static void addPatient(Connection con, Scanner sc) throws SQLException {
        System.out.print("Patient name: ");
        String name = sc.nextLine();
        System.out.print("Age: ");
        int age = Integer.parseInt(sc.nextLine());
        System.out.print("Diagnosis: ");
        String diag = sc.nextLine();

        PreparedStatement ps = con.prepareStatement("INSERT INTO patient(name, age, diagnosis) VALUES(?, ?, ?)");
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, diag);
        ps.executeUpdate();
        System.out.println("Patient added.");
    }

    static void bookAppointment(Connection con, Scanner sc) throws SQLException {
        System.out.print("Patient ID: ");
        int pid = Integer.parseInt(sc.nextLine());
        System.out.print("Doctor ID: ");
        int did = Integer.parseInt(sc.nextLine());
        System.out.print("Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        PreparedStatement ps = con.prepareStatement("INSERT INTO appointment(patient_id, doctor_id, appt_date) VALUES(?, ?, ?)");
        ps.setInt(1, pid);
        ps.setInt(2, did);
        ps.setString(3, date);
        ps.executeUpdate();
        System.out.println("Appointment booked.");
    }

    static void admitWard(Connection con, Scanner sc) throws SQLException {
        System.out.print("Patient ID: ");
        int pid = Integer.parseInt(sc.nextLine());
        System.out.print("Bed No: ");
        String bed = sc.nextLine();
        System.out.print("Severity: ");
        String sev = sc.nextLine();

        PreparedStatement ps = con.prepareStatement("INSERT INTO emergency_ward(patient_id, bed_no, severity) VALUES(?, ?, ?)");
        ps.setInt(1, pid);
        ps.setString(2, bed);
        ps.setString(3, sev);
        ps.executeUpdate();
        System.out.println("Admitted to emergency ward.");
    }

    static void createBill(Connection con, Scanner sc) throws SQLException {
        System.out.print("Patient ID: ");
        int pid = Integer.parseInt(sc.nextLine());
        System.out.print("Total Amount: ");
        double amt = Double.parseDouble(sc.nextLine());

        PreparedStatement ps = con.prepareStatement("INSERT INTO billing(patient_id, amount) VALUES(?, ?)");
        ps.setInt(1, pid);
        ps.setDouble(2, amt);
        ps.executeUpdate();
        System.out.println("Bill created.");
    }

    static void viewTable(Connection con, String sql) throws SQLException {
        ResultSet rs = con.createStatement().executeQuery(sql);
        ResultSetMetaData meta = rs.getMetaData();
        int cols = meta.getColumnCount();

        while (rs.next()) {
            for (int i = 1; i <= cols; i++) {
                System.out.print(meta.getColumnName(i) + ": " + rs.getString(i) + (i < cols ? " | " : ""));
            }
            System.out.println();
        }
    }
}