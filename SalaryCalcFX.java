package com.example.surrattfx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SalaryCalcFX extends Application {
    @Override
    public void start(Stage stage) {
        TextField wageField = new TextField("55");

        //add a new hours worked
        TextField hoursField = new TextField();

        TextField salaryField = new TextField();
        salaryField.setEditable(false);
        Button calc = new Button("Calculate Salary");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Hourly wage:"), 0, 0);
        grid.add(wageField, 1, 0);

        //add the label for the hours worked
        grid.add(new Label("Hours worked:"), 0,1);
        grid.add(hoursField, 1,1);

        grid.add(new Label("Yearly salary:"), 0, 2);
        grid.add(salaryField, 1, 2);
        grid.add(calc, 0, 3);

        calc.setOnAction(e -> {
            try {
                int wage = Integer.parseInt(wageField.getText().trim());
                if (wage < 0) throw new IllegalArgumentException("Enter a positive number.");
                salaryField.setText(String.valueOf(wage * 40 * 50));
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Please enter a whole number.").showAndWait();
            } catch (IllegalArgumentException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            }
        });

        stage.setScene(new Scene(grid, 360, 180));
        stage.setTitle("Salary Calculator");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}