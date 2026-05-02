import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class Assignment9JDBC {
    private static final String URL = "jdbc:mysql://localhost:3306/assignmentdb";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        System.out.println("ASSIGNMENT-9");
        System.out.println("JDBC CRUD OPERATIONS ON RESTAURANT AND MENUITEM TABLES");

        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
            createTables(connection);
            insertRecords(connection);
            selectItemsByPrice(connection, 100);
            selectItemsByRestaurant(connection, "Cafe Java");
            updateItemsByPrice(connection, 100, 200);
            deleteItemsStartingWith(connection, "P");
            displayAllMenuItems(connection);
        } catch (SQLException exception) {
            System.out.println("Database error: " + exception.getMessage());
        }
    }

    private static void createTables(Connection connection) throws SQLException {
        String createRestaurantTable = """
            CREATE TABLE IF NOT EXISTS Restaurant (
                Id INT PRIMARY KEY,
                Name VARCHAR(100) NOT NULL,
                Address VARCHAR(150) NOT NULL
            )
            """;

        String createMenuItemTable = """
            CREATE TABLE IF NOT EXISTS MenuItem (
                Id INT PRIMARY KEY,
                Name VARCHAR(100) NOT NULL,
                Price DOUBLE NOT NULL,
                ResId INT,
                FOREIGN KEY (ResId) REFERENCES Restaurant(Id)
            )
            """;

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(createRestaurantTable);
            statement.executeUpdate(createMenuItemTable);
            statement.executeUpdate("DELETE FROM MenuItem");
            statement.executeUpdate("DELETE FROM Restaurant");
            System.out.println("\nTables created successfully.");
        }
    }

    private static void insertRecords(Connection connection) throws SQLException {
        String insertRestaurant = "INSERT INTO Restaurant (Id, Name, Address) VALUES (?, ?, ?)";
        String insertMenuItem = "INSERT INTO MenuItem (Id, Name, Price, ResId) VALUES (?, ?, ?, ?)";

        Object[][] restaurants = {
            {1, "Cafe Java", "MG Road"},
            {2, "Spice Villa", "Brigade Road"},
            {3, "Ocean Grill", "Beach Street"},
            {4, "Green Bowl", "Park Avenue"},
            {5, "Urban Tadka", "City Center"},
            {6, "Food Lounge", "Market Road"},
            {7, "Royal Dine", "Palace Road"},
            {8, "Bistro Hub", "Lake View"},
            {9, "Snack Spot", "Hill Road"},
            {10, "Taste Town", "River Side"}
        };

        Object[][] menuItems = {
            {1, "Pasta", 150.0, 1},
            {2, "Pizza", 95.0, 1},
            {3, "Pancake", 90.0, 1},
            {4, "Burger", 120.0, 2},
            {5, "Coffee", 80.0, 1},
            {6, "Sandwich", 99.0, 3},
            {7, "Noodles", 110.0, 4},
            {8, "Pastry", 70.0, 5},
            {9, "Tea", 60.0, 6},
            {10, "Brownie", 130.0, 2}
        };

        try (PreparedStatement restaurantStatement = connection.prepareStatement(insertRestaurant);
             PreparedStatement menuItemStatement = connection.prepareStatement(insertMenuItem)) {

            for (Object[] restaurant : restaurants) {
                restaurantStatement.setInt(1, (Integer) restaurant[0]);
                restaurantStatement.setString(2, (String) restaurant[1]);
                restaurantStatement.setString(3, (String) restaurant[2]);
                restaurantStatement.executeUpdate();
            }

            for (Object[] item : menuItems) {
                menuItemStatement.setInt(1, (Integer) item[0]);
                menuItemStatement.setString(2, (String) item[1]);
                menuItemStatement.setDouble(3, (Double) item[2]);
                menuItemStatement.setInt(4, (Integer) item[3]);
                menuItemStatement.executeUpdate();
            }
        }

        System.out.println("10 records inserted into Restaurant and MenuItem tables.");
    }

    private static void selectItemsByPrice(Connection connection, double maxPrice) throws SQLException {
        String query = "SELECT * FROM MenuItem WHERE Price <= ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setDouble(1, maxPrice);
            try (ResultSet resultSet = statement.executeQuery()) {
                System.out.println("\nMenu items with price <= " + maxPrice);
                printResultSet(resultSet);
            }
        }
    }

    private static void selectItemsByRestaurant(Connection connection, String restaurantName) throws SQLException {
        String query = """
            SELECT m.Id, m.Name, m.Price, m.ResId
            FROM MenuItem m
            INNER JOIN Restaurant r ON m.ResId = r.Id
            WHERE r.Name = ?
            """;

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, restaurantName);
            try (ResultSet resultSet = statement.executeQuery()) {
                System.out.println("\nMenu items available in restaurant: " + restaurantName);
                printResultSet(resultSet);
            }
        }
    }

    private static void updateItemsByPrice(Connection connection, double currentPriceLimit, double newPrice)
        throws SQLException {
        String updateQuery = "UPDATE MenuItem SET Price = ? WHERE Price <= ?";
        String selectQuery = "SELECT * FROM MenuItem WHERE Price = ?";

        try (PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
             PreparedStatement selectStatement = connection.prepareStatement(selectQuery)) {
            updateStatement.setDouble(1, newPrice);
            updateStatement.setDouble(2, currentPriceLimit);
            int rowsUpdated = updateStatement.executeUpdate();
            System.out.println("\nRows updated where price <= " + currentPriceLimit + ": " + rowsUpdated);

            selectStatement.setDouble(1, newPrice);
            try (ResultSet resultSet = selectStatement.executeQuery()) {
                System.out.println("Updated records with new price = " + newPrice);
                printResultSet(resultSet);
            }
        }
    }

    private static void deleteItemsStartingWith(Connection connection, String prefix) throws SQLException {
        String selectQuery = "SELECT * FROM MenuItem WHERE Name LIKE ?";
        String deleteQuery = "DELETE FROM MenuItem WHERE Name LIKE ?";

        try (PreparedStatement selectStatement = connection.prepareStatement(selectQuery);
             PreparedStatement deleteStatement = connection.prepareStatement(deleteQuery)) {
            selectStatement.setString(1, prefix + "%");
            try (ResultSet resultSet = selectStatement.executeQuery()) {
                System.out.println("\nRecords to be deleted where name starts with " + prefix);
                printResultSet(resultSet);
            }

            deleteStatement.setString(1, prefix + "%");
            int rowsDeleted = deleteStatement.executeUpdate();
            System.out.println("Rows deleted: " + rowsDeleted);
        }
    }

    private static void displayAllMenuItems(Connection connection) throws SQLException {
        String query = "SELECT * FROM MenuItem";
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            System.out.println("\nFinal MenuItem table after CRUD operations");
            printResultSet(resultSet);
        }
    }

    private static void printResultSet(ResultSet resultSet) throws SQLException {
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();

        for (int column = 1; column <= columnCount; column++) {
            System.out.printf("%-15s", metaData.getColumnName(column));
        }
        System.out.println();

        while (resultSet.next()) {
            for (int column = 1; column <= columnCount; column++) {
                System.out.printf("%-15s", resultSet.getString(column));
            }
            System.out.println();
        }
    }
}
