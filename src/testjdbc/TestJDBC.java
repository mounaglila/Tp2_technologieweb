package testjdbc;

import java.sql.*;

public class TestJDBC {

    private static final String URL = "jdbc:mysql://localhost:3306/isimm_lab2";
    private static final String USER = "root";
    private static final String PASSWORD = "Root123@mm";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("Connexion reussie !");

            System.out.println("\n--- Tous les etudiants ---");
            afficherTous(con);

            System.out.println("\n--- Etudiants de la section GL ---");
            afficherParSection(con, "GL");

            System.out.println("\n--- INSERT ---");
            inserer(con, "Hamza", "GL", 13.5);

            System.out.println("\n--- UPDATE ---");
            modifierNote(con, "Ali", 16.0);

            System.out.println("\n--- DELETE ---");
            supprimer(con, "Hamza");

            System.out.println("\n--- Contenu final ---");
            afficherTous(con);

        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
            e.printStackTrace();
        }
    }

    static void afficherTous(Connection con) throws SQLException {
        String sql = "SELECT * FROM students";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name")
                        + " | " + rs.getString("section") + " | " + rs.getDouble("grade"));
            }
        }
    }

    static void afficherParSection(Connection con, String section) throws SQLException {
        String sql = "SELECT * FROM students WHERE section = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, section);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " | " + rs.getString("name")
                            + " | " + rs.getString("section") + " | " + rs.getDouble("grade"));
                }
            }
        }
    }

    static void inserer(Connection con, String name, String section, double grade) throws SQLException {
        String sql = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, section);
            ps.setDouble(3, grade);
            System.out.println(ps.executeUpdate() + " ligne(s) inseree(s)");
        }
    }

    static void modifierNote(Connection con, String name, double newGrade) throws SQLException {
        String sql = "UPDATE students SET grade = ? WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newGrade);
            ps.setString(2, name);
            System.out.println(ps.executeUpdate() + " ligne(s) modifiee(s)");
        }
    }

    static void supprimer(Connection con, String name) throws SQLException {
        String sql = "DELETE FROM students WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            System.out.println(ps.executeUpdate() + " ligne(s) supprimee(s)");
        }
    }
}