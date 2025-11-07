package org.example3.progfx;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class MainController  implements Initializable {
    @FXML private TabPane mainTabPane;
    @FXML private Label welcomeLabel;
    @FXML private Label roleLabel;
    
    // Books Tab
    @FXML private TableView<Book> booksTable;
    @FXML private TableColumn<Book, Integer> bookIdColumn;
    @FXML private TableColumn<Book, String> bookTitleColumn;
    @FXML private TableColumn<Book, String> bookCategoryColumn;
    @FXML private TableColumn<Book, String> bookTypeColumn;
    @FXML private TableColumn<Book, Double> bookPriceColumn;
    @FXML private TableColumn<Book, Boolean> bookAvailableColumn;
    @FXML private TextField bookSearchField;
    
    // Authors Tab
    @FXML private TableView<Author> authorsTable;
    @FXML private TableColumn<Author, Integer> authorIdColumn;
    @FXML private TableColumn<Author, String> authorFirstNameColumn;
    @FXML private TableColumn<Author, String> authorLastNameColumn;
    @FXML private TableColumn<Author, String> authorCountryColumn;
    
    // Reports Tab
    @FXML private ComboBox<String> reportsComboBox;
    @FXML private TableView reportsTable;
    @FXML private TextArea reportQueryTextArea;
    
    private User currentUser;
    private Stage stage;
    
    public void setUser(User user) {
        this.currentUser = user;
        welcomeLabel.setText("Welcome, " + user.getUsername());
        roleLabel.setText("Role: " + user.getRole().toUpperCase());
        setupPermissions();
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initializeBooksTable();
        initializeAuthorsTable();
        initializeReports();
        loadBooksData();
        loadAuthorsData();
    }
    
    private void setupPermissions() {
        boolean isAdmin = "admin".equals(currentUser.getRole());
        
        // Disable edit tabs for non-admin users
        if (!isAdmin) {
            // Remove or disable edit tabs
            Tab booksTab = mainTabPane.getTabs().stream()
                .filter(tab -> "Books Management".equals(tab.getText()))
                .findFirst().orElse(null);
            if (booksTab != null) {
                mainTabPane.getTabs().remove(booksTab);
            }
        }
    }
    
    private void initializeBooksTable() {
        bookIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        bookTitleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        bookCategoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        bookTypeColumn.setCellValueFactory(new PropertyValueFactory<>("bookType"));
        bookPriceColumn.setCellValueFactory(new PropertyValueFactory<>("originalPrice"));
        bookAvailableColumn.setCellValueFactory(new PropertyValueFactory<>("available"));
    }
    
    private void initializeAuthorsTable() {
        authorIdColumn.setCellValueFactory(new PropertyValueFactory<>("authorId"));
        authorFirstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        authorLastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        authorCountryColumn.setCellValueFactory(new PropertyValueFactory<>("country"));
    }
    
    private void initializeReports() {
        reportsComboBox.getItems().addAll(
            "Total Value of All Books",
            "Books by Author",
            "Current Loans and Due Dates",
            "Books Published by Country",
            "Borrowers Who Never Borrowed",
            "Books with Multiple Authors",
            "Books Sold",
            "Available Books",
            "Loan History by Borrower",
            "Books by Category"
        );
        
        reportsComboBox.setOnAction(e -> generateReport());
    }
    
    private void loadBooksData() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM book";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            ObservableList<Book> books = FXCollections.observableArrayList();
            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getInt("publisher_id"),
                    rs.getString("category"),
                    rs.getString("book_type"),
                    rs.getBigDecimal("original_price"),
                    rs.getBoolean("available")
                );
                books.add(book);
            }
            booksTable.setItems(books);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void loadAuthorsData() {
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM author";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            
            ObservableList<Author> authors = FXCollections.observableArrayList();
            while (rs.next()) {
                Author author = new Author(
                    rs.getInt("author_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("country"),
                    rs.getString("bio")
                );
                authors.add(author);
            }
            authorsTable.setItems(authors);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleBookSearch() {
        String searchTerm = bookSearchField.getText().toLowerCase();
        if (searchTerm.isEmpty()) {
            loadBooksData();
            return;
        }
        
        ObservableList<Book> filteredBooks = FXCollections.observableArrayList();
        for (Book book : booksTable.getItems()) {
            if (book.getTitle().toLowerCase().contains(searchTerm) ||
                book.getCategory().toLowerCase().contains(searchTerm)) {
                filteredBooks.add(book);
            }
        }
        booksTable.setItems(filteredBooks);
    }
    
    @FXML
    private void generateReport() {
        String selectedReport = reportsComboBox.getValue();
        if (selectedReport == null) return;
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "";
            
            switch (selectedReport) {
                case "Total Value of All Books":
                    sql = "SELECT SUM(original_price) as total_value FROM book";
                    break;
                case "Available Books":
                    sql = "SELECT * FROM book WHERE available = TRUE";
                    break;
                case "Books by Category":
                    sql = "SELECT category, COUNT(*) as book_count FROM book GROUP BY category";
                    break;
                case "Current Loans and Due Dates":
                    sql = "SELECT l.loan_id, b.title, br.first_name, br.last_name, l.due_date " +
                          "FROM loan l JOIN book b ON l.book_id = b.book_id " +
                          "JOIN borrower br ON l.borrower_id = br.borrower_id " +
                          "WHERE l.return_date IS NULL";
                    break;
                // Add more reports as needed
            }
            
            reportQueryTextArea.setText(sql);
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            ResultSetMetaData metaData = rs.getMetaData();
            
            // Clear table
            reportsTable.getColumns().clear();
            reportsTable.getItems().clear();
            
            // Create columns based on result set
            int columnCount = metaData.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                TableColumn<ObservableList, String> column = new TableColumn<>(metaData.getColumnName(i));
                final int columnIndex = i - 1;
                column.setCellValueFactory(cellData -> 
                    new javafx.beans.property.SimpleStringProperty(cellData.getValue().get(columnIndex).toString()));
                reportsTable.getColumns().add(column);
            }
            
            // Add data
            ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();
            while (rs.next()) {
                ObservableList<String> row = FXCollections.observableArrayList();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getString(i));
                }
                data.add(row);
            }
            reportsTable.setItems(data);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(org.example3.progfx.LoginController.class.getResource("/view/LoginView.fxml"));
            Parent root = loader.load();


            org.example3.progfx.LoginController controller = loader.getController();
            controller.setStage(stage);
            
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Login - Library Management System");
            stage.setMaximized(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About Developer");
        alert.setHeaderText("Library Management System");
        alert.setContentText("Developed by: [Your Name]\n" +
                           "Contact: [your.email@university.edu]\n" +
                           "Bethlehem University\n" +
                           "Database Management Systems SWER351 Assignment");
        alert.showAndWait();
    }
}