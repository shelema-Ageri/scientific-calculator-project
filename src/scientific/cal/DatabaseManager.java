package scientific.cal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private Connection connection;
    
    public void initDatabase() {
        try {
            // Try to create SQLite database - if driver not available, skip database features
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:calculator.db");
            createTables();
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            System.out.println("Database not available (SQLite driver missing) - continuing without database features");
            connection = null;
        }
    }
    
    private void createTables() throws SQLException {
        String createHistoryTable = "CREATE TABLE IF NOT EXISTS calculation_history (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "expression TEXT NOT NULL," +
            "result REAL NOT NULL," +
            "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP" +
            ")";
        
        Statement stmt = connection.createStatement();
        stmt.execute(createHistoryTable);
        stmt.close();
    }
    
    public void saveCalculation(String expression, double result) {
        if (connection == null) return; // Skip if no database
        
        try {
            String sql = "INSERT INTO calculation_history (expression, result) VALUES (?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, expression);
            pstmt.setDouble(2, result);
            pstmt.executeUpdate();
            pstmt.close();
        } catch (SQLException e) {
            System.out.println("Failed to save calculation: " + e.getMessage());
        }
    }
    
    public List<String> getHistory() {
        List<String> history = new ArrayList<>();
        
        if (connection == null) {
            history.add("Database not available - SQLite driver missing");
            history.add("Install SQLite JDBC driver to enable history");
            return history;
        }
        
        try {
            String sql = "SELECT expression, result, timestamp FROM calculation_history ORDER BY timestamp DESC LIMIT 10";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                String entry = rs.getString("expression") + " = " + rs.getDouble("result") + 
                              " (" + rs.getString("timestamp") + ")";
                history.add(entry);
            }
            
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Failed to get history: " + e.getMessage());
            history.add("Error loading history: " + e.getMessage());
        }
        return history;
    }
    
    public void clearHistory() {
        if (connection == null) return; // Skip if no database
        
        try {
            String sql = "DELETE FROM calculation_history";
            Statement stmt = connection.createStatement();
            stmt.execute(sql);
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Failed to clear history: " + e.getMessage());
        }
    }
    
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.out.println("Failed to close connection: " + e.getMessage());
        }
    }
}