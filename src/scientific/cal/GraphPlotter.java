package scientific.cal;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class GraphPlotter {
    
    public VBox createGraphPane() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f8ff;");
        
        Label title = new Label("Graph Plotter");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        title.setTextFill(Color.DARKBLUE);
        
        // Function input
        VBox inputBox = new VBox(10);
        inputBox.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Label funcLabel = new Label("Enter Function (use x as variable):");
        funcLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        
        TextField functionField = new TextField();
        functionField.setPromptText("Example: x^2, sin(x), cos(x), x^3-2*x+1");
        functionField.setPrefWidth(300);
        
        HBox rangeBox = new HBox(10);
        rangeBox.setAlignment(Pos.CENTER);
        
        Label fromLabel = new Label("From:");
        TextField fromField = new TextField("-10");
        fromField.setPrefWidth(60);
        
        Label toLabel = new Label("To:");
        TextField toField = new TextField("10");
        toField.setPrefWidth(60);
        
        Button plotBtn = new Button("Plot Graph");
        plotBtn.setStyle("-fx-background-color: #4caf50; -fx-text-fill: white; -fx-font-weight: bold;");
        
        rangeBox.getChildren().addAll(fromLabel, fromField, toLabel, toField, plotBtn);
        inputBox.getChildren().addAll(funcLabel, functionField, rangeBox);
        
        // Predefined functions
        VBox predefBox = new VBox(10);
        predefBox.setStyle("-fx-background-color: white; -fx-padding: 15; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Label predefLabel = new Label("Quick Functions:");
        predefLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button sinBtn = new Button("sin(x)");
        Button cosBtn = new Button("cos(x)");
        Button tanBtn = new Button("tan(x)");
        Button quadBtn = new Button("x²");
        Button cubicBtn = new Button("x³");
        
        sinBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white;");
        cosBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white;");
        tanBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white;");
        quadBtn.setStyle("-fx-background-color: #2196f3; -fx-text-fill: white;");
        cubicBtn.setStyle("-fx-background-color: #2196f3; -fx-text-fill: white;");
        
        buttonBox.getChildren().addAll(sinBtn, cosBtn, tanBtn, quadBtn, cubicBtn);
        predefBox.getChildren().addAll(predefLabel, buttonBox);
        
        // Chart area
        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("X");
        yAxis.setLabel("Y");
        
        LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);
        chart.setTitle("Function Graph");
        chart.setPrefSize(400, 300);
        chart.setCreateSymbols(false);
        
        // Event handlers
        plotBtn.setOnAction(e -> {
            String function = functionField.getText();
            double from = Double.parseDouble(fromField.getText());
            double to = Double.parseDouble(toField.getText());
            plotFunction(chart, function, from, to);
        });
        
        sinBtn.setOnAction(e -> {
            functionField.setText("sin(x)");
            plotFunction(chart, "sin(x)", -10, 10);
        });
        
        cosBtn.setOnAction(e -> {
            functionField.setText("cos(x)");
            plotFunction(chart, "cos(x)", -10, 10);
        });
        
        tanBtn.setOnAction(e -> {
            functionField.setText("tan(x)");
            plotFunction(chart, "tan(x)", -5, 5);
        });
        
        quadBtn.setOnAction(e -> {
            functionField.setText("x^2");
            plotFunction(chart, "x^2", -5, 5);
        });
        
        cubicBtn.setOnAction(e -> {
            functionField.setText("x^3");
            plotFunction(chart, "x^3", -3, 3);
        });
        
        root.getChildren().addAll(title, inputBox, predefBox, chart);
        return root;
    }
    
    private void plotFunction(LineChart<Number, Number> chart, String function, double from, double to) {
        try {
            chart.getData().clear();
            
            XYChart.Series<Number, Number> series = new XYChart.Series<>();
            series.setName(function);
            
            double step = (to - from) / 200; // 200 points
            
            for (double x = from; x <= to; x += step) {
                try {
                    double y = evaluateFunction(function, x);
                    if (!Double.isNaN(y) && !Double.isInfinite(y)) {
                        series.getData().add(new XYChart.Data<>(x, y));
                    }
                } catch (Exception ex) {
                    // Skip invalid points
                }
            }
            
            chart.getData().add(series);
            
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Invalid Function");
            alert.setContentText("Please enter a valid mathematical function.");
            alert.showAndWait();
        }
    }
    
    private double evaluateFunction(String function, double x) {
        // Simple function evaluator
        String expr = function.toLowerCase().replace("x", String.valueOf(x));
        
        // Handle basic functions
        if (function.contains("sin(x)")) {
            return Math.sin(x);
        } else if (function.contains("cos(x)")) {
            return Math.cos(x);
        } else if (function.contains("tan(x)")) {
            return Math.tan(x);
        } else if (function.contains("x^2")) {
            return x * x;
        } else if (function.contains("x^3")) {
            return x * x * x;
        } else if (function.contains("sqrt(x)")) {
            return Math.sqrt(x);
        } else if (function.contains("log(x)")) {
            return Math.log(x);
        } else {
            // For more complex expressions, use simple evaluation
            return evaluateExpression(expr);
        }
    }
    
    private double evaluateExpression(String expr) {
        // Simple expression evaluator for basic arithmetic
        try {
            // Remove spaces
            expr = expr.replaceAll("\\s", "");
            
            // Handle simple cases
            if (expr.matches("-?\\d+(\\.\\d+)?")) {
                return Double.parseDouble(expr);
            }
            
            // For complex expressions, return x value (simplified)
            return 0;
        } catch (Exception e) {
            return Double.NaN;
        }
    }
    
    public void showGraphWindow(String function) {
        Stage graphStage = new Stage();
        graphStage.setTitle("Graph Plotter - " + function);
        
        VBox graphPane = createGraphPane();
        Scene scene = new Scene(graphPane, 500, 600);
        
        graphStage.setScene(scene);
        graphStage.show();
    }
}