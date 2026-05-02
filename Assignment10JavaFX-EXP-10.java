import javafx.application.Application;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Assignment10JavaFX extends Application {
    private final JdbcService jdbcService = new JdbcService();

    private final TextField restaurantIdField = new TextField();
    private final TextField restaurantNameField = new TextField();
    private final TextField restaurantAddressField = new TextField();

    private final TextField menuIdField = new TextField();
    private final TextField menuNameField = new TextField();
    private final TextField menuPriceField = new TextField();
    private final TextField menuResIdField = new TextField();

    private final TableView<RestaurantRow> restaurantTable = new TableView<>();
    private final TableView<MenuItemRow> menuItemTable = new TableView<>();

    @Override
    public void start(Stage stage) {
        jdbcService.createTablesIfNeeded();

        BorderPane root = new BorderPane();
        root.setTop(buildMenuBar());
        root.setLeft(buildFormPanel());
        root.setCenter(buildTablePanel());
        root.setPadding(new Insets(12));

        refreshRestaurants();
        refreshMenuItems();

        Scene scene = new Scene(root, 1100, 650);
        stage.setTitle("Assignment 10 - JavaFX JDBC CRUD");
        stage.setScene(scene);
        stage.show();
    }

    private MenuBar buildMenuBar() {
        Menu restaurantMenu = new Menu("Restaurant");
        MenuItem insertRestaurant = new MenuItem("Insert");
        MenuItem selectRestaurant = new MenuItem("Select");
        MenuItem updateRestaurant = new MenuItem("Update");
        MenuItem deleteRestaurant = new MenuItem("Delete");

        insertRestaurant.setOnAction(event -> insertRestaurant());
        selectRestaurant.setOnAction(event -> refreshRestaurants());
        updateRestaurant.setOnAction(event -> updateRestaurant());
        deleteRestaurant.setOnAction(event -> deleteRestaurant());
        restaurantMenu.getItems().addAll(insertRestaurant, selectRestaurant, updateRestaurant, deleteRestaurant);

        Menu menuItemMenu = new Menu("MenuItem");
        MenuItem insertMenuItem = new MenuItem("Insert");
        MenuItem selectMenuItem = new MenuItem("Select");
        MenuItem updateMenuItem = new MenuItem("Update");
        MenuItem deleteMenuItem = new MenuItem("Delete");

        insertMenuItem.setOnAction(event -> insertMenuItem());
        selectMenuItem.setOnAction(event -> refreshMenuItems());
        updateMenuItem.setOnAction(event -> updateMenuItem());
        deleteMenuItem.setOnAction(event -> deleteMenuItem());
        menuItemMenu.getItems().addAll(insertMenuItem, selectMenuItem, updateMenuItem, deleteMenuItem);

        return new MenuBar(restaurantMenu, menuItemMenu);
    }

    private VBox buildFormPanel() {
        VBox container = new VBox(18);
        container.setPadding(new Insets(12));
        container.setPrefWidth(330);

        GridPane restaurantForm = new GridPane();
        restaurantForm.setHgap(10);
        restaurantForm.setVgap(10);
        restaurantForm.add(new Label("Restaurant ID"), 0, 0);
        restaurantForm.add(restaurantIdField, 1, 0);
        restaurantForm.add(new Label("Name"), 0, 1);
        restaurantForm.add(restaurantNameField, 1, 1);
        restaurantForm.add(new Label("Address"), 0, 2);
        restaurantForm.add(restaurantAddressField, 1, 2);

        GridPane menuItemForm = new GridPane();
        menuItemForm.setHgap(10);
        menuItemForm.setVgap(10);
        menuItemForm.add(new Label("Menu ID"), 0, 0);
        menuItemForm.add(menuIdField, 1, 0);
        menuItemForm.add(new Label("Item Name"), 0, 1);
        menuItemForm.add(menuNameField, 1, 1);
        menuItemForm.add(new Label("Price"), 0, 2);
        menuItemForm.add(menuPriceField, 1, 2);
        menuItemForm.add(new Label("Restaurant ID"), 0, 3);
        menuItemForm.add(menuResIdField, 1, 3);

        HBox quickActions = new HBox(10);
        quickActions.setAlignment(Pos.CENTER_LEFT);
        Button refreshButton = new Button("Refresh Tables");
        Button seedButton = new Button("Insert Sample Data");
        refreshButton.setOnAction(event -> {
            refreshRestaurants();
            refreshMenuItems();
        });
        seedButton.setOnAction(event -> {
            jdbcService.insertSampleData();
            refreshRestaurants();
            refreshMenuItems();
            showInfo("Sample records inserted.");
        });
        quickActions.getChildren().addAll(refreshButton, seedButton);

        container.getChildren().addAll(
            new Label("Restaurant Form"),
            restaurantForm,
            new Label("Menu Item Form"),
            menuItemForm,
            quickActions
        );
        return container;
    }

    private VBox buildTablePanel() {
        configureRestaurantTable();
        configureMenuItemTable();

        VBox tables = new VBox(12,
            new Label("Restaurant Records"),
            restaurantTable,
            new Label("MenuItem Records"),
            menuItemTable
        );
        tables.setPadding(new Insets(10));
        return tables;
    }

    private void configureRestaurantTable() {
        TableColumn<RestaurantRow, Number> idColumn = new TableColumn<>("Id");
        idColumn.setCellValueFactory(data -> data.getValue().idProperty());

        TableColumn<RestaurantRow, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(data -> data.getValue().nameProperty());

        TableColumn<RestaurantRow, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(data -> data.getValue().addressProperty());

        restaurantTable.getColumns().setAll(idColumn, nameColumn, addressColumn);
        restaurantTable.setPrefHeight(230);
    }

    private void configureMenuItemTable() {
        TableColumn<MenuItemRow, Number> idColumn = new TableColumn<>("Id");
        idColumn.setCellValueFactory(data -> data.getValue().idProperty());

        TableColumn<MenuItemRow, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(data -> data.getValue().nameProperty());

        TableColumn<MenuItemRow, Number> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(data -> data.getValue().priceProperty());

        TableColumn<MenuItemRow, Number> resIdColumn = new TableColumn<>("ResId");
        resIdColumn.setCellValueFactory(data -> data.getValue().resIdProperty());

        menuItemTable.getColumns().setAll(idColumn, nameColumn, priceColumn, resIdColumn);
        menuItemTable.setPrefHeight(230);
    }

    private void insertRestaurant() {
        try {
            jdbcService.insertRestaurant(
                Integer.parseInt(restaurantIdField.getText()),
                restaurantNameField.getText(),
                restaurantAddressField.getText()
            );
            refreshRestaurants();
            showInfo("Restaurant inserted successfully.");
        } catch (Exception exception) {
            showError(exception.getMessage());
        }
    }

    private void updateRestaurant() {
        try {
            jdbcService.updateRestaurant(
                Integer.parseInt(restaurantIdField.getText()),
                restaurantNameField.getText(),
                restaurantAddressField.getText()
            );
            refreshRestaurants();
            showInfo("Restaurant updated successfully.");
        } catch (Exception exception) {
            showError(exception.getMessage());
        }
    }

    private void deleteRestaurant() {
        try {
            jdbcService.deleteRestaurant(Integer.parseInt(restaurantIdField.getText()));
            refreshRestaurants();
            showInfo("Restaurant deleted successfully.");
        } catch (Exception exception) {
            showError(exception.getMessage());
        }
    }

    private void insertMenuItem() {
        try {
            jdbcService.insertMenuItem(
                Integer.parseInt(menuIdField.getText()),
                menuNameField.getText(),
                Double.parseDouble(menuPriceField.getText()),
                Integer.parseInt(menuResIdField.getText())
            );
            refreshMenuItems();
            showInfo("Menu item inserted successfully.");
        } catch (Exception exception) {
            showError(exception.getMessage());
        }
    }

    private void updateMenuItem() {
        try {
            jdbcService.updateMenuItem(
                Integer.parseInt(menuIdField.getText()),
                menuNameField.getText(),
                Double.parseDouble(menuPriceField.getText()),
                Integer.parseInt(menuResIdField.getText())
            );
            refreshMenuItems();
            showInfo("Menu item updated successfully.");
        } catch (Exception exception) {
            showError(exception.getMessage());
        }
    }

    private void deleteMenuItem() {
        try {
            jdbcService.deleteMenuItem(Integer.parseInt(menuIdField.getText()));
            refreshMenuItems();
            showInfo("Menu item deleted successfully.");
        } catch (Exception exception) {
            showError(exception.getMessage());
        }
    }

    private void refreshRestaurants() {
        restaurantTable.setItems(jdbcService.getRestaurants());
    }

    private void refreshMenuItems() {
        menuItemTable.setItems(jdbcService.getMenuItems());
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText("Assignment 10");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Operation Failed");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

class JdbcService {
    private static final String URL = "jdbc:mysql://localhost:3306/assignmentdb";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    void createTablesIfNeeded() {
        String restaurantSql = """
            CREATE TABLE IF NOT EXISTS Restaurant (
                Id INT PRIMARY KEY,
                Name VARCHAR(100) NOT NULL,
                Address VARCHAR(150) NOT NULL
            )
            """;

        String menuItemSql = """
            CREATE TABLE IF NOT EXISTS MenuItem (
                Id INT PRIMARY KEY,
                Name VARCHAR(100) NOT NULL,
                Price DOUBLE NOT NULL,
                ResId INT,
                FOREIGN KEY (ResId) REFERENCES Restaurant(Id)
            )
            """;

        try (Connection connection = getConnection();
             PreparedStatement restaurantStatement = connection.prepareStatement(restaurantSql);
             PreparedStatement menuItemStatement = connection.prepareStatement(menuItemSql)) {
            restaurantStatement.executeUpdate();
            menuItemStatement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }

    void insertSampleData() {
        insertRestaurant(1, "Cafe Java", "MG Road");
        insertRestaurant(2, "Spice Villa", "Brigade Road");
        insertMenuItem(1, "Coffee", 80.0, 1);
        insertMenuItem(2, "Pizza", 180.0, 1);
        insertMenuItem(3, "Burger", 120.0, 2);
    }

    void insertRestaurant(int id, String name, String address) {
        String sql = "INSERT INTO Restaurant (Id, Name, Address) VALUES (?, ?, ?)";
        executeRestaurantMutation(sql, id, name, address);
    }

    void updateRestaurant(int id, String name, String address) {
        String sql = "UPDATE Restaurant SET Name = ?, Address = ? WHERE Id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, address);
            statement.setInt(3, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }

    void deleteRestaurant(int id) {
        String sql = "DELETE FROM Restaurant WHERE Id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }

    void insertMenuItem(int id, String name, double price, int resId) {
        String sql = "INSERT INTO MenuItem (Id, Name, Price, ResId) VALUES (?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setString(2, name);
            statement.setDouble(3, price);
            statement.setInt(4, resId);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }

    void updateMenuItem(int id, String name, double price, int resId) {
        String sql = "UPDATE MenuItem SET Name = ?, Price = ?, ResId = ? WHERE Id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setDouble(2, price);
            statement.setInt(3, resId);
            statement.setInt(4, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }

    void deleteMenuItem(int id) {
        String sql = "DELETE FROM MenuItem WHERE Id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }

    ObservableList<RestaurantRow> getRestaurants() {
        ObservableList<RestaurantRow> rows = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Restaurant";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                rows.add(new RestaurantRow(
                    resultSet.getInt("Id"),
                    resultSet.getString("Name"),
                    resultSet.getString("Address")
                ));
            }
        } catch (SQLException exception) {
            throw new RuntimeException(exception.getMessage());
        }
        return rows;
    }

    ObservableList<MenuItemRow> getMenuItems() {
        ObservableList<MenuItemRow> rows = FXCollections.observableArrayList();
        String sql = "SELECT * FROM MenuItem";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                rows.add(new MenuItemRow(
                    resultSet.getInt("Id"),
                    resultSet.getString("Name"),
                    resultSet.getDouble("Price"),
                    resultSet.getInt("ResId")
                ));
            }
        } catch (SQLException exception) {
            throw new RuntimeException(exception.getMessage());
        }
        return rows;
    }

    private void executeRestaurantMutation(String sql, int id, String name, String address) {
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setString(2, name);
            statement.setString(3, address);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

class RestaurantRow {
    private final SimpleIntegerProperty id;
    private final SimpleStringProperty name;
    private final SimpleStringProperty address;

    RestaurantRow(int id, String name, String address) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.address = new SimpleStringProperty(address);
    }

    SimpleIntegerProperty idProperty() {
        return id;
    }

    SimpleStringProperty nameProperty() {
        return name;
    }

    SimpleStringProperty addressProperty() {
        return address;
    }
}

class MenuItemRow {
    private final SimpleIntegerProperty id;
    private final SimpleStringProperty name;
    private final SimpleDoubleProperty price;
    private final SimpleIntegerProperty resId;

    MenuItemRow(int id, String name, double price, int resId) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.price = new SimpleDoubleProperty(price);
        this.resId = new SimpleIntegerProperty(resId);
    }

    SimpleIntegerProperty idProperty() {
        return id;
    }

    SimpleStringProperty nameProperty() {
        return name;
    }

    SimpleDoubleProperty priceProperty() {
        return price;
    }

    SimpleIntegerProperty resIdProperty() {
        return resId;
    }
}
