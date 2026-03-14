package com.mybudg;

import java.time.LocalDate;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddTransactionController {

    @FXML private RadioButton incomeRadio;
    @FXML private RadioButton expenseRadio;
    @FXML private TextField amountField;
    @FXML private ComboBox<String> categoryCombo;
    @FXML private DatePicker datePicker;
    @FXML private TextArea descriptionArea;

    private TransactionDAO transactionDAO = new TransactionDAO();
    private MainController mainController;

    private final String[] incomeCategories = {"Salary", "Business", "Freelancing", "Interest", "Other"};
    private final String[] expenseCategories = {"Food", "Rent", "Travel", "Shopping", "Electricity", "Entertainment", "Other"};

    @FXML
    public void initialize() {
        datePicker.setValue(LocalDate.now());
        updateCategories();

        incomeRadio.setOnAction(e -> updateCategories());
        expenseRadio.setOnAction(e -> updateCategories());

        // Amount field validation - only numbers and dot
        amountField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*(\\.\\d*)?")) {
                amountField.setText(oldValue);
            }
        });
    }

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }

    private void updateCategories() {
        if (incomeRadio.isSelected()) {
            categoryCombo.setItems(FXCollections.observableArrayList(incomeCategories));
        } else {
            categoryCombo.setItems(FXCollections.observableArrayList(expenseCategories));
        }
    }

    @FXML
    private void handleSave(ActionEvent event) {
        String amountText = amountField.getText();
        String category = categoryCombo.getValue();
        LocalDate date = datePicker.getValue();

        if (amountText.isEmpty() || category == null || date == null) {
            showAlert(Alert.AlertType.ERROR, "Error", "Please fill in all required fields.");
            return;
        }

        double amount = Double.parseDouble(amountText);
        String type = incomeRadio.isSelected() ? "INCOME" : "EXPENSE";
        String description = descriptionArea.getText();

        Transaction transaction = new Transaction(
            UserSession.getInstance().getUsername(),
            amount,
            category,
            description,
            type,
            date
        );

        if (transactionDAO.saveTransaction(transaction)) {
            if (mainController != null) {
                mainController.refreshDashboard();
            }
            closeWindow(event);
        } else {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to save transaction.");
        }
    }

    @FXML
    private void handleCancel(ActionEvent event) {
        closeWindow(event);
    }

    @FXML
    private void closeWindow(ActionEvent event) {
        Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    private void minimizeWindow(ActionEvent event) {
        Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        stage.setIconified(true);
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
