package scientific.cal;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class GeometryCalculator {
    
    public VBox createGeometryPane() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f8ff;");
        
        Label title = new Label("📐 Geometry Calculator");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        title.setTextFill(Color.DARKBLUE);
        
        // Area Calculator
        VBox areaBox = createAreaCalculator();
        
        // Volume Calculator
        VBox volumeBox = createVolumeCalculator();
        
        // Perimeter Calculator
        VBox perimeterBox = createPerimeterCalculator();
        
        root.getChildren().addAll(title, areaBox, volumeBox, perimeterBox);
        return root;
    }
    
    private VBox createAreaCalculator() {
        VBox box = new VBox(10);
        box.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #4caf50; -fx-border-width: 2; -fx-border-radius: 10;");
        
        Label title = new Label("📐 Area Calculator");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        title.setTextFill(Color.DARKGREEN);
        
        // Shape selection
        HBox shapeBox = new HBox(10);
        shapeBox.setAlignment(Pos.CENTER);
        
        Label shapeLabel = new Label("Shape:");
        ComboBox<String> shapeChoice = new ComboBox<>();
        shapeChoice.getItems().addAll("Rectangle", "Square", "Circle", "Triangle");
        shapeChoice.setValue("Rectangle");
        
        shapeBox.getChildren().addAll(shapeLabel, shapeChoice);
        
        // Input fields
        HBox inputBox = new HBox(10);
        inputBox.setAlignment(Pos.CENTER);
        
        TextField field1 = new TextField();
        TextField field2 = new TextField();
        field1.setPromptText("Length");
        field2.setPromptText("Width");
        field1.setPrefWidth(80);
        field2.setPrefWidth(80);
        
        Button calcBtn = new Button("Calculate");
        calcBtn.setStyle("-fx-background-color: #4caf50; -fx-text-fill: white;");
        
        Label resultLabel = new Label("Area: ");
        
        // Update fields based on shape selection
        shapeChoice.setOnAction(e -> {
            String shape = shapeChoice.getValue();
            switch (shape) {
                case "Rectangle":
                    field1.setPromptText("Length");
                    field2.setPromptText("Width");
                    field2.setVisible(true);
                    break;
                case "Square":
                    field1.setPromptText("Side");
                    field2.setVisible(false);
                    break;
                case "Circle":
                    field1.setPromptText("Radius");
                    field2.setVisible(false);
                    break;
                case "Triangle":
                    field1.setPromptText("Base");
                    field2.setPromptText("Height");
                    field2.setVisible(true);
                    break;
            }
        });
        
        calcBtn.setOnAction(e -> {
            try {
                double val1 = Double.parseDouble(field1.getText());
                double val2 = field2.isVisible() ? Double.parseDouble(field2.getText()) : 0;
                double area = calculateArea(shapeChoice.getValue(), val1, val2);
                resultLabel.setText("Area: " + String.format("%.4f", area));
            } catch (Exception ex) {
                resultLabel.setText("Invalid input!");
            }
        });
        
        inputBox.getChildren().addAll(field1, field2, calcBtn);
        box.getChildren().addAll(title, shapeBox, inputBox, resultLabel);
        
        return box;
    }
    
    private VBox createVolumeCalculator() {
        VBox box = new VBox(10);
        box.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #2196f3; -fx-border-width: 2; -fx-border-radius: 10;");
        
        Label title = new Label("📦 Volume Calculator");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        title.setTextFill(Color.DARKBLUE);
        
        // Shape selection
        HBox shapeBox = new HBox(10);
        shapeBox.setAlignment(Pos.CENTER);
        
        Label shapeLabel = new Label("3D Shape:");
        ComboBox<String> shapeChoice = new ComboBox<>();
        shapeChoice.getItems().addAll("Cube", "Rectangular Prism", "Cylinder", "Sphere");
        shapeChoice.setValue("Cube");
        
        shapeBox.getChildren().addAll(shapeLabel, shapeChoice);
        
        // Input fields
        HBox inputBox = new HBox(10);
        inputBox.setAlignment(Pos.CENTER);
        
        TextField field1 = new TextField();
        TextField field2 = new TextField();
        TextField field3 = new TextField();
        field1.setPromptText("Side");
        field1.setPrefWidth(70);
        field2.setPrefWidth(70);
        field3.setPrefWidth(70);
        
        Button calcBtn = new Button("Calculate");
        calcBtn.setStyle("-fx-background-color: #2196f3; -fx-text-fill: white;");
        
        Label resultLabel = new Label("Volume: ");
        
        // Update fields based on shape selection
        shapeChoice.setOnAction(e -> {
            String shape = shapeChoice.getValue();
            switch (shape) {
                case "Cube":
                    field1.setPromptText("Side");
                    field2.setVisible(false);
                    field3.setVisible(false);
                    break;
                case "Rectangular Prism":
                    field1.setPromptText("Length");
                    field2.setPromptText("Width");
                    field3.setPromptText("Height");
                    field2.setVisible(true);
                    field3.setVisible(true);
                    break;
                case "Cylinder":
                    field1.setPromptText("Radius");
                    field2.setPromptText("Height");
                    field2.setVisible(true);
                    field3.setVisible(false);
                    break;
                case "Sphere":
                    field1.setPromptText("Radius");
                    field2.setVisible(false);
                    field3.setVisible(false);
                    break;
            }
        });
        
        calcBtn.setOnAction(e -> {
            try {
                double val1 = Double.parseDouble(field1.getText());
                double val2 = field2.isVisible() ? Double.parseDouble(field2.getText()) : 0;
                double val3 = field3.isVisible() ? Double.parseDouble(field3.getText()) : 0;
                double volume = calculateVolume(shapeChoice.getValue(), val1, val2, val3);
                resultLabel.setText("Volume: " + String.format("%.4f", volume));
            } catch (Exception ex) {
                resultLabel.setText("Invalid input!");
            }
        });
        
        inputBox.getChildren().addAll(field1, field2, field3, calcBtn);
        box.getChildren().addAll(title, shapeBox, inputBox, resultLabel);
        
        return box;
    }
    
    private VBox createPerimeterCalculator() {
        VBox box = new VBox(10);
        box.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #9c27b0; -fx-border-width: 2; -fx-border-radius: 10;");
        
        Label title = new Label("📏 Perimeter Calculator");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        title.setTextFill(Color.PURPLE);
        
        // Shape selection
        HBox shapeBox = new HBox(10);
        shapeBox.setAlignment(Pos.CENTER);
        
        Label shapeLabel = new Label("Shape:");
        ComboBox<String> shapeChoice = new ComboBox<>();
        shapeChoice.getItems().addAll("Rectangle", "Square", "Circle", "Triangle");
        shapeChoice.setValue("Rectangle");
        
        shapeBox.getChildren().addAll(shapeLabel, shapeChoice);
        
        // Input fields
        HBox inputBox = new HBox(10);
        inputBox.setAlignment(Pos.CENTER);
        
        TextField field1 = new TextField();
        TextField field2 = new TextField();
        TextField field3 = new TextField();
        field1.setPromptText("Length");
        field2.setPromptText("Width");
        field1.setPrefWidth(70);
        field2.setPrefWidth(70);
        field3.setPrefWidth(70);
        
        Button calcBtn = new Button("Calculate");
        calcBtn.setStyle("-fx-background-color: #9c27b0; -fx-text-fill: white;");
        
        Label resultLabel = new Label("Perimeter: ");
        
        // Update fields based on shape selection
        shapeChoice.setOnAction(e -> {
            String shape = shapeChoice.getValue();
            switch (shape) {
                case "Rectangle":
                    field1.setPromptText("Length");
                    field2.setPromptText("Width");
                    field2.setVisible(true);
                    field3.setVisible(false);
                    break;
                case "Square":
                    field1.setPromptText("Side");
                    field2.setVisible(false);
                    field3.setVisible(false);
                    break;
                case "Circle":
                    field1.setPromptText("Radius");
                    field2.setVisible(false);
                    field3.setVisible(false);
                    break;
                case "Triangle":
                    field1.setPromptText("Side 1");
                    field2.setPromptText("Side 2");
                    field3.setPromptText("Side 3");
                    field2.setVisible(true);
                    field3.setVisible(true);
                    break;
            }
        });
        
        calcBtn.setOnAction(e -> {
            try {
                double val1 = Double.parseDouble(field1.getText());
                double val2 = field2.isVisible() ? Double.parseDouble(field2.getText()) : 0;
                double val3 = field3.isVisible() ? Double.parseDouble(field3.getText()) : 0;
                double perimeter = calculatePerimeter(shapeChoice.getValue(), val1, val2, val3);
                resultLabel.setText("Perimeter: " + String.format("%.4f", perimeter));
            } catch (Exception ex) {
                resultLabel.setText("Invalid input!");
            }
        });
        
        inputBox.getChildren().addAll(field1, field2, field3, calcBtn);
        box.getChildren().addAll(title, shapeBox, inputBox, resultLabel);
        
        return box;
    }
    
    private double calculateArea(String shape, double val1, double val2) {
        switch (shape) {
            case "Rectangle": return val1 * val2;
            case "Square": return val1 * val1;
            case "Circle": return Math.PI * val1 * val1;
            case "Triangle": return 0.5 * val1 * val2;
            default: return 0;
        }
    }
    
    private double calculateVolume(String shape, double val1, double val2, double val3) {
        switch (shape) {
            case "Cube": return val1 * val1 * val1;
            case "Rectangular Prism": return val1 * val2 * val3;
            case "Cylinder": return Math.PI * val1 * val1 * val2;
            case "Sphere": return (4.0/3.0) * Math.PI * val1 * val1 * val1;
            default: return 0;
        }
    }
    
    private double calculatePerimeter(String shape, double val1, double val2, double val3) {
        switch (shape) {
            case "Rectangle": return 2 * (val1 + val2);
            case "Square": return 4 * val1;
            case "Circle": return 2 * Math.PI * val1;
            case "Triangle": return val1 + val2 + val3;
            default: return 0;
        }
    }
}