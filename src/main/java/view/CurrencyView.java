package view;

import controller.CurrencyController;
import entity.Currency;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.SQLException;

public class CurrencyView extends Application {

    @Override
    public void start(Stage stage) {

        CurrencyController controller = new CurrencyController();

        Label title = new Label("Currency Converter");
        title.getStyleClass().add("title");

        Label instructions = new Label(
                "Enter an amount, select currencies and click Convert.");
        instructions.setWrapText(true);

        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");

        ComboBox<Currency> fromBox = new ComboBox<>();
        ComboBox<Currency> toBox = new ComboBox<>();

        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error");
        errorLabel.setWrapText(true);

        try {
            fromBox.getItems().addAll(controller.getCurrencies());
            toBox.getItems().addAll(fromBox.getItems());

            fromBox.getSelectionModel().selectFirst();
            toBox.getSelectionModel().select(1);

        } catch (SQLException e) {
            errorLabel.setText("Database connection failed.");
        }

        fromBox.setMaxWidth(Double.MAX_VALUE);
        toBox.setMaxWidth(Double.MAX_VALUE);

        VBox fromLayout = new VBox(5,
                new Label("From currency"), fromBox);

        VBox toLayout = new VBox(5,
                new Label("To currency"), toBox);

        HBox currencyLayout = new HBox(10,
                fromLayout, toLayout);

        HBox.setHgrow(fromLayout, Priority.ALWAYS);
        HBox.setHgrow(toLayout, Priority.ALWAYS);

        Button convertButton = new Button("Convert");
        convertButton.setMaxWidth(Double.MAX_VALUE);

        TextField resultField = new TextField();
        resultField.setEditable(false);

        convertButton.setOnAction(event -> {
            try {
                double result = controller.convert(
                        amountField.getText(),
                        fromBox.getValue(),
                        toBox.getValue());

                resultField.setText(String.format("%.2f", result));
                errorLabel.setText("");

            } catch (SQLException e) {
                resultField.clear();
                errorLabel.setText("Database connection failed.");

            } catch (IllegalArgumentException e) {
                resultField.clear();
                errorLabel.setText(e.getMessage());
            }
        });

        VBox root = new VBox(12,
                title,
                instructions,
                new Label("Amount"),
                amountField,
                currencyLayout,
                convertButton,
                new Label("Converted amount"),
                resultField,
                errorLabel);

        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 500, 400);

        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("Currency Converter - JDBC");
        stage.setScene(scene);
        stage.show();
    }
}