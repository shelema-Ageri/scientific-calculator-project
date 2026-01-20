package scientific.cal;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class UnitConverter {
    
    public VBox createConverterPane() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        Label title = new Label("Unit Converter");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        title.setTextFill(Color.DARKGREEN);
        
        // Length Converter
        VBox lengthBox = createLengthConverter();
        
        // Weight Converter
        VBox weightBox = createWeightConverter();
        
        // Temperature Converter
        VBox tempBox = createTemperatureConverter();
        
        root.getChildren().addAll(title, lengthBox, weightBox, tempBox);
        return root;
    }
    
    private VBox createLengthConverter() {
        VBox box = new VBox(10);
        box.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Label title = new Label("Length Converter");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        HBox inputBox = new HBox(10);
        inputBox.setAlignment(Pos.CENTER);
        
        TextField inputField = new TextField();
        inputField.setPromptText("Enter value");
        inputField.setPrefWidth(100);
        
        ComboBox<String> fromUnit = new ComboBox<>();
        fromUnit.getItems().addAll("Meters", "Kilometers", "Centimeters", "Millimeters", "Inches", "Feet", "Yards", "Miles");
        fromUnit.setValue("Meters");
        
        Label toLabel = new Label("to");
        
        ComboBox<String> toUnit = new ComboBox<>();
        toUnit.getItems().addAll("Meters", "Kilometers", "Centimeters", "Millimeters", "Inches", "Feet", "Yards", "Miles");
        toUnit.setValue("Kilometers");
        
        Button convertBtn = new Button("Convert");
        convertBtn.setStyle("-fx-background-color: #4caf50; -fx-text-fill: white;");
        
        Label resultLabel = new Label("Result: ");
        resultLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        
        convertBtn.setOnAction(e -> {
            try {
                double value = Double.parseDouble(inputField.getText());
                double result = convertLength(value, fromUnit.getValue(), toUnit.getValue());
                resultLabel.setText("Result: " + String.format("%.6f", result) + " " + toUnit.getValue());
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input!");
            }
        });
        
        inputBox.getChildren().addAll(inputField, fromUnit, toLabel, toUnit, convertBtn);
        box.getChildren().addAll(title, inputBox, resultLabel);
        
        return box;
    }
    
    private VBox createWeightConverter() {
        VBox box = new VBox(10);
        box.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Label title = new Label("Weight Converter");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        HBox inputBox = new HBox(10);
        inputBox.setAlignment(Pos.CENTER);
        
        TextField inputField = new TextField();
        inputField.setPromptText("Enter value");
        inputField.setPrefWidth(100);
        
        ComboBox<String> fromUnit = new ComboBox<>();
        fromUnit.getItems().addAll("Kilograms", "Grams", "Pounds", "Ounces", "Tons");
        fromUnit.setValue("Kilograms");
        
        Label toLabel = new Label("to");
        
        ComboBox<String> toUnit = new ComboBox<>();
        toUnit.getItems().addAll("Kilograms", "Grams", "Pounds", "Ounces", "Tons");
        toUnit.setValue("Pounds");
        
        Button convertBtn = new Button("Convert");
        convertBtn.setStyle("-fx-background-color: #2196f3; -fx-text-fill: white;");
        
        Label resultLabel = new Label("Result: ");
        resultLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        
        convertBtn.setOnAction(e -> {
            try {
                double value = Double.parseDouble(inputField.getText());
                double result = convertWeight(value, fromUnit.getValue(), toUnit.getValue());
                resultLabel.setText("Result: " + String.format("%.6f", result) + " " + toUnit.getValue());
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input!");
            }
        });
        
        inputBox.getChildren().addAll(inputField, fromUnit, toLabel, toUnit, convertBtn);
        box.getChildren().addAll(title, inputBox, resultLabel);
        
        return box;
    }
    
    private VBox createTemperatureConverter() {
        VBox box = new VBox(10);
        box.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Label title = new Label("Temperature Converter");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        HBox inputBox = new HBox(10);
        inputBox.setAlignment(Pos.CENTER);
        
        TextField inputField = new TextField();
        inputField.setPromptText("Enter value");
        inputField.setPrefWidth(100);
        
        ComboBox<String> fromUnit = new ComboBox<>();
        fromUnit.getItems().addAll("Celsius", "Fahrenheit", "Kelvin");
        fromUnit.setValue("Celsius");
        
        Label toLabel = new Label("to");
        
        ComboBox<String> toUnit = new ComboBox<>();
        toUnit.getItems().addAll("Celsius", "Fahrenheit", "Kelvin");
        toUnit.setValue("Fahrenheit");
        
        Button convertBtn = new Button("Convert");
        convertBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white;");
        
        Label resultLabel = new Label("Result: ");
        resultLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        
        convertBtn.setOnAction(e -> {
            try {
                double value = Double.parseDouble(inputField.getText());
                double result = convertTemperature(value, fromUnit.getValue(), toUnit.getValue());
                resultLabel.setText("Result: " + String.format("%.2f", result) + "° " + toUnit.getValue());
            } catch (NumberFormatException ex) {
                resultLabel.setText("Invalid input!");
            }
        });
        
        inputBox.getChildren().addAll(inputField, fromUnit, toLabel, toUnit, convertBtn);
        box.getChildren().addAll(title, inputBox, resultLabel);
        
        return box;
    }
    
    private double convertLength(double value, String from, String to) {
        // Convert to meters first
        double meters;
        switch (from) {
            case "Kilometers": meters = value * 1000; break;
            case "Centimeters": meters = value / 100; break;
            case "Millimeters": meters = value / 1000; break;
            case "Inches": meters = value * 0.0254; break;
            case "Feet": meters = value * 0.3048; break;
            case "Yards": meters = value * 0.9144; break;
            case "Miles": meters = value * 1609.34; break;
            default: meters = value; // Meters
        }
        
        // Convert from meters to target unit
        switch (to) {
            case "Kilometers": return meters / 1000;
            case "Centimeters": return meters * 100;
            case "Millimeters": return meters * 1000;
            case "Inches": return meters / 0.0254;
            case "Feet": return meters / 0.3048;
            case "Yards": return meters / 0.9144;
            case "Miles": return meters / 1609.34;
            default: return meters; // Meters
        }
    }
    
    private double convertWeight(double value, String from, String to) {
        // Convert to kilograms first
        double kg;
        switch (from) {
            case "Grams": kg = value / 1000; break;
            case "Pounds": kg = value * 0.453592; break;
            case "Ounces": kg = value * 0.0283495; break;
            case "Tons": kg = value * 1000; break;
            default: kg = value; // Kilograms
        }
        
        // Convert from kg to target unit
        switch (to) {
            case "Grams": return kg * 1000;
            case "Pounds": return kg / 0.453592;
            case "Ounces": return kg / 0.0283495;
            case "Tons": return kg / 1000;
            default: return kg; // Kilograms
        }
    }
    
    private double convertTemperature(double value, String from, String to) {
        // Convert to Celsius first
        double celsius;
        switch (from) {
            case "Fahrenheit": celsius = (value - 32) * 5/9; break;
            case "Kelvin": celsius = value - 273.15; break;
            default: celsius = value; // Celsius
        }
        
        // Convert from Celsius to target unit
        switch (to) {
            case "Fahrenheit": return celsius * 9/5 + 32;
            case "Kelvin": return celsius + 273.15;
            default: return celsius; // Celsius
        }
    }
}