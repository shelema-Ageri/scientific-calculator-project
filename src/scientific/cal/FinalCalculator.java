package scientific.cal;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * THE ONLY CALCULATOR - ONE MAIN FUNCTION
 * Complete calculator with navigation buttons between all features
 */
public class FinalCalculator extends Application {
    
    private TextField display = new TextField("0");
    private double result = 0;
    private String operator = "";
    private boolean newNumber = true;
    private boolean shiftMode = false;
    private java.util.List<String> calculationHistory = new java.util.ArrayList<>();
    
    // Connected components
    private UnitConverter unitConverter = new UnitConverter();
    private GraphPlotter graphPlotter = new GraphPlotter();
    private GeometryCalculator geometryCalculator = new GeometryCalculator();
    
    // Main stage and scene management
    private Stage primaryStage;
    private VBox currentView;
    
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        showCalculatorView();
        
        Scene scene = new Scene(currentView, 500, 700);
        stage.setTitle("THE ONLY CALCULATOR - All Features");
        stage.setScene(scene);
        stage.show();
    }
    
    private void showCalculatorView() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background: linear-gradient(to bottom, #667eea 0%, #764ba2 100%);");
        
        // Beautiful Title with shadow
        Label title = new Label("✨ THE ONLY CALCULATOR ✨");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 10, 0, 2, 2);");
        
        // Beautiful Display with modern styling
        display.setEditable(false);
        display.setPrefHeight(60);
        display.setStyle("-fx-font-size: 20px; -fx-alignment: center-right; " +
                        "-fx-background-color: linear-gradient(to bottom, #ffffff, #f8f9fa); " +
                        "-fx-border-color: #dee2e6; -fx-border-width: 2; -fx-border-radius: 10; " +
                        "-fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);");
        
        // Beautiful Calculator Buttons with modern grid
        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(15));
        grid.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15; " +
                     "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 3);");
        
        String[][] buttons = {
            {"C", "CE", "⌫", "÷"},
            {"sin", "cos", "tan", "×"},
            {"7", "8", "9", "-"},
            {"4", "5", "6", "+"},
            {"1", "2", "3", "="},
            {"0", ".", "x²", "√"}
        };
        
        for (int row = 0; row < buttons.length; row++) {
            for (int col = 0; col < buttons[row].length; col++) {
                String text = buttons[row][col];
                Button btn = new Button(text);
                btn.setPrefSize(75, 55);
                btn.setFont(Font.font("Arial", FontWeight.BOLD, 16));
                
                // Beautiful color coding with gradients and shadows
                if (text.matches("[0-9.]")) {
                    btn.setStyle("-fx-background-color: linear-gradient(to bottom, #e3f2fd, #bbdefb); " +
                               "-fx-text-fill: #1976d2; -fx-border-radius: 12; -fx-background-radius: 12; " +
                               "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 3, 0, 0, 1);");
                } else if (text.matches("[+\\-×÷=]")) {
                    btn.setStyle("-fx-background-color: linear-gradient(to bottom, #ff9800, #f57c00); " +
                               "-fx-text-fill: white; -fx-border-radius: 12; -fx-background-radius: 12; " +
                               "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 4, 0, 0, 2);");
                } else if (text.matches("C|CE|⌫")) {
                    btn.setStyle("-fx-background-color: linear-gradient(to bottom, #f44336, #d32f2f); " +
                               "-fx-text-fill: white; -fx-border-radius: 12; -fx-background-radius: 12; " +
                               "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 4, 0, 0, 2);");
                } else {
                    btn.setStyle("-fx-background-color: linear-gradient(to bottom, #4caf50, #388e3c); " +
                               "-fx-text-fill: white; -fx-border-radius: 12; -fx-background-radius: 12; " +
                               "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 4, 0, 0, 2);");
                }
                
                // Hover effects
                btn.setOnMouseEntered(e -> btn.setStyle(btn.getStyle() + "-fx-scale-x: 1.05; -fx-scale-y: 1.05;"));
                btn.setOnMouseExited(e -> btn.setStyle(btn.getStyle().replace("-fx-scale-x: 1.05; -fx-scale-y: 1.05;", "")));
                
                btn.setOnAction(e -> handleButton(text));
                grid.add(btn, col, row);
            }
        }
        
        // Beautiful Scientific Functions Row
        HBox scienceButtons = new HBox(8);
        scienceButtons.setAlignment(Pos.CENTER);
        scienceButtons.setPadding(new Insets(10));
        scienceButtons.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15; " +
                              "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0, 0, 2);");
        
        Button shiftBtn = new Button("SHIFT");
        Button logBtn = new Button("log");
        Button lnBtn = new Button("ln");
        Button piBtn = new Button("π");
        Button eBtn = new Button("e");
        Button meanBtn = new Button("MEAN");
        
        shiftBtn.setPrefSize(75, 45);
        logBtn.setPrefSize(65, 45);
        lnBtn.setPrefSize(65, 45);
        piBtn.setPrefSize(65, 45);
        eBtn.setPrefSize(65, 45);
        meanBtn.setPrefSize(80, 45);
        
        String shiftStyle = shiftMode ? 
            "-fx-background-color: linear-gradient(to bottom, #ffeb3b, #fbc02d); -fx-text-fill: black; -fx-font-weight: bold; -fx-border-radius: 10; " +
            "-fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 3, 0, 0, 1);" :
            "-fx-background-color: linear-gradient(to bottom, #e91e63, #c2185b); -fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; " +
            "-fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 3, 0, 0, 1);";
        String extraStyle = "-fx-background-color: linear-gradient(to bottom, #9c27b0, #7b1fa2); " +
                           "-fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; " +
                           "-fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 3, 0, 0, 1);";
        String meanStyle = "-fx-background-color: linear-gradient(to bottom, #e91e63, #c2185b); " +
                          "-fx-text-fill: white; -fx-font-weight: bold; -fx-border-radius: 10; " +
                          "-fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 3, 0, 0, 1);";
        
        shiftBtn.setStyle(shiftStyle);
        logBtn.setStyle(extraStyle);
        lnBtn.setStyle(extraStyle);
        piBtn.setStyle(extraStyle);
        eBtn.setStyle(extraStyle);
        meanBtn.setStyle(meanStyle);
        
        // Add hover effects to science buttons
        Button[] scienceBtns = {shiftBtn, logBtn, lnBtn, piBtn, eBtn, meanBtn};
        for (Button btn : scienceBtns) {
            btn.setOnMouseEntered(e -> btn.setStyle(btn.getStyle() + "-fx-scale-x: 1.1; -fx-scale-y: 1.1;"));
            btn.setOnMouseExited(e -> btn.setStyle(btn.getStyle().replace("-fx-scale-x: 1.1; -fx-scale-y: 1.1;", "")));
        }
        
        shiftBtn.setOnAction(e -> handleButton("SHIFT"));
        logBtn.setOnAction(e -> handleButton("log"));
        lnBtn.setOnAction(e -> handleButton("ln"));
        piBtn.setOnAction(e -> handleButton("π"));
        eBtn.setOnAction(e -> handleButton("e"));
        meanBtn.setOnAction(e -> showMeanCalculator());
        
        scienceButtons.getChildren().addAll(shiftBtn, logBtn, lnBtn, piBtn, eBtn, meanBtn);
        
        // BEAUTIFUL ALL FEATURES BUTTON
        Button allFeaturesBtn = new Button("🔧 ✨ ALL FEATURES ✨ 🔧");
        allFeaturesBtn.setPrefSize(380, 70);
        allFeaturesBtn.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        allFeaturesBtn.setStyle("-fx-background-color: linear-gradient(45deg, #ff6b6b 0%, #4ecdc4 25%, #45b7d1 50%, #96ceb4 75%, #feca57 100%); " +
                               "-fx-text-fill: white; -fx-border-radius: 20; -fx-background-radius: 20; " +
                               "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 4); " +
                               "-fx-font-weight: bold;");
        
        // Animated hover effect for main button
        allFeaturesBtn.setOnMouseEntered(e -> {
            allFeaturesBtn.setStyle(allFeaturesBtn.getStyle() + "-fx-scale-x: 1.05; -fx-scale-y: 1.05;");
        });
        allFeaturesBtn.setOnMouseExited(e -> {
            allFeaturesBtn.setStyle(allFeaturesBtn.getStyle().replace("-fx-scale-x: 1.05; -fx-scale-y: 1.05;", ""));
        });
        
        allFeaturesBtn.setOnAction(e -> showAllFeaturesMenu());
        
        currentView = root;
        root.getChildren().addAll(title, display, grid, scienceButtons, allFeaturesBtn);
        
        if (primaryStage != null && primaryStage.getScene() != null) {
            primaryStage.getScene().setRoot(currentView);
        }
    }
    
    private void showConverterView() {
        VBox converterView = unitConverter.createConverterPane();
        
        // Add back button to ALL FEATURES menu
        VBox fullView = new VBox(10);
        
        Button backBtn = new Button("⬅ Back to ALL FEATURES");
        backBtn.setPrefSize(200, 40);
        backBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white; -fx-font-weight: bold;");
        backBtn.setOnAction(e -> showAllFeaturesMenu());
        
        HBox backBox = new HBox();
        backBox.setAlignment(Pos.CENTER);
        backBox.setPadding(new Insets(10));
        backBox.getChildren().add(backBtn);
        
        fullView.getChildren().addAll(backBox, converterView);
        currentView = fullView;
        primaryStage.getScene().setRoot(currentView);
    }
    
    private void showGraphView() {
        VBox graphView = graphPlotter.createGraphPane();
        
        // Add back button to ALL FEATURES menu
        VBox fullView = new VBox(10);
        
        Button backBtn = new Button("⬅ Back to ALL FEATURES");
        backBtn.setPrefSize(200, 40);
        backBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white; -fx-font-weight: bold;");
        backBtn.setOnAction(e -> showAllFeaturesMenu());
        
        HBox backBox = new HBox();
        backBox.setAlignment(Pos.CENTER);
        backBox.setPadding(new Insets(10));
        backBox.getChildren().add(backBtn);
        
        fullView.getChildren().addAll(backBox, graphView);
        currentView = fullView;
        primaryStage.getScene().setRoot(currentView);
    }
    
    private void showGeometryView() {
        VBox geometryView = geometryCalculator.createGeometryPane();
        
        // Add back button to ALL FEATURES menu
        VBox fullView = new VBox(10);
        
        Button backBtn = new Button("⬅ Back to ALL FEATURES");
        backBtn.setPrefSize(200, 40);
        backBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white; -fx-font-weight: bold;");
        backBtn.setOnAction(e -> showAllFeaturesMenu());
        
        HBox backBox = new HBox();
        backBox.setAlignment(Pos.CENTER);
        backBox.setPadding(new Insets(10));
        backBox.getChildren().add(backBtn);
        
        fullView.getChildren().addAll(backBox, geometryView);
        currentView = fullView;
        primaryStage.getScene().setRoot(currentView);
    }
    
    private void showHistoryView() {
        VBox historyView = createHistoryPane();
        
        // Add back button to ALL FEATURES menu
        VBox fullView = new VBox(10);
        
        Button backBtn = new Button("⬅ Back to ALL FEATURES");
        backBtn.setPrefSize(200, 40);
        backBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white; -fx-font-weight: bold;");
        backBtn.setOnAction(e -> showAllFeaturesMenu());
        
        HBox backBox = new HBox();
        backBox.setAlignment(Pos.CENTER);
        backBox.setPadding(new Insets(10));
        backBox.getChildren().add(backBtn);
        
        fullView.getChildren().addAll(backBox, historyView);
        currentView = fullView;
        primaryStage.getScene().setRoot(currentView);
    }
    
    private VBox createHistoryPane() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #fff3e0;");
        
        Label title = new Label("📝 Calculation History");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        title.setTextFill(Color.DARKORANGE);
        
        ListView<String> historyList = new ListView<>();
        historyList.setPrefHeight(400);
        historyList.setStyle("-fx-background-color: white;");
        
        // Load actual history
        if (calculationHistory.isEmpty()) {
            historyList.getItems().addAll(
                "No calculations yet in this session",
                "Perform some calculations to see history here",
                "History is saved during this session only"
            );
        } else {
            historyList.getItems().addAll(calculationHistory);
        }
        
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button clearBtn = new Button("Clear History");
        Button refreshBtn = new Button("Refresh");
        
        clearBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white;");
        refreshBtn.setStyle("-fx-background-color: #2196f3; -fx-text-fill: white;");
        
        clearBtn.setOnAction(e -> {
            calculationHistory.clear();
            historyList.getItems().clear();
            historyList.getItems().add("History cleared!");
        });
        
        refreshBtn.setOnAction(e -> {
            historyList.getItems().clear();
            if (calculationHistory.isEmpty()) {
                historyList.getItems().add("No calculations in this session");
            } else {
                historyList.getItems().addAll(calculationHistory);
            }
        });
        
        buttonBox.getChildren().addAll(clearBtn, refreshBtn);
        root.getChildren().addAll(title, historyList, buttonBox);
        
        return root;
    }
    
    private void showAllFeaturesMenu() {
        Stage menuStage = new Stage();
        menuStage.setTitle("Choose Feature");
        
        VBox menuRoot = new VBox(20);
        menuRoot.setPadding(new Insets(30));
        menuRoot.setAlignment(Pos.CENTER);
        menuRoot.setStyle("-fx-background-color: linear-gradient(to bottom, #667eea, #764ba2);");
        
        Label menuTitle = new Label("🔧 ALL FEATURES MENU 🔧");
        menuTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        menuTitle.setTextFill(Color.WHITE);
        
        // Feature Buttons
        Button converterBtn = new Button("🔄 Unit Converter");
        Button graphBtn = new Button("📊 Graph Plotter");
        Button geometryBtn = new Button("📐 Geometry Calculator");
        Button historyBtn = new Button("📝 Calculation History");
        
        // Style all buttons
        String btnStyle = "-fx-pref-width: 250; -fx-pref-height: 50; -fx-font-size: 14; " +
                         "-fx-font-weight: bold; -fx-text-fill: white; -fx-border-radius: 10; -fx-background-radius: 10;";
        
        converterBtn.setStyle(btnStyle + "-fx-background-color: #4caf50;");
        graphBtn.setStyle(btnStyle + "-fx-background-color: #2196f3;");
        geometryBtn.setStyle(btnStyle + "-fx-background-color: #ff9800;");
        historyBtn.setStyle(btnStyle + "-fx-background-color: #9c27b0;");
        
        // Button Actions - All go to same window with back to ALL FEATURES
        converterBtn.setOnAction(e -> {
            showConverterView();
            menuStage.close();
        });
        
        graphBtn.setOnAction(e -> {
            showGraphView();
            menuStage.close();
        });
        
        geometryBtn.setOnAction(e -> {
            showGeometryView();
            menuStage.close();
        });
        
        historyBtn.setOnAction(e -> {
            showHistoryView();
            menuStage.close();
        });
        
        Button closeBtn = new Button("❌ Close");
        closeBtn.setStyle("-fx-pref-width: 100; -fx-pref-height: 30; -fx-background-color: #f44336; -fx-text-fill: white;");
        closeBtn.setOnAction(e -> menuStage.close());
        
        menuRoot.getChildren().addAll(menuTitle, converterBtn, graphBtn, geometryBtn, historyBtn, closeBtn);
        
        Scene menuScene = new Scene(menuRoot, 350, 450);
        menuStage.setScene(menuScene);
        menuStage.show();
    }
    
    private void saveToHistory(String calculation, double result) {
        String entry = calculation + " = " + result;
        calculationHistory.add(0, entry); // Add to beginning
        if (calculationHistory.size() > 50) { // Keep only last 50
            calculationHistory.remove(calculationHistory.size() - 1);
        }
    }
    
    private void showMeanCalculator() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Mean Calculator");
        dialog.setHeaderText("Calculate Mean (Average)");
        dialog.setContentText("Enter numbers separated by commas:");
        
        dialog.showAndWait().ifPresent(input -> {
            try {
                String[] numbers = input.split(",");
                double sum = 0;
                for (String num : numbers) {
                    sum += Double.parseDouble(num.trim());
                }
                double mean = sum / numbers.length;
                display.setText(String.valueOf(mean));
                newNumber = true;
                
                // Save to history
                saveToHistory("Mean of " + input, mean);
            } catch (Exception e) {
                display.setText("Error");
            }
        });
    }
    
    private void handleButton(String text) {
        switch (text) {
            case "SHIFT":
                shiftMode = !shiftMode;
                // Visual feedback for shift mode
                if (shiftMode) {
                    display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: #ffecb3;");
                } else {
                    display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: white;");
                }
                break;
            case "C":
                display.setText("0");
                result = 0;
                operator = "";
                newNumber = true;
                shiftMode = false;
                display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: white;");
                break;
            case "CE":
                display.setText("0");
                newNumber = true;
                break;
            case "⌫":
                String current = display.getText();
                if (current.length() > 1) {
                    display.setText(current.substring(0, current.length() - 1));
                } else {
                    display.setText("0");
                }
                break;
            case "=":
                if (!operator.isEmpty()) {
                    calculate();
                    operator = "";
                    newNumber = true;
                }
                break;
            case "+": case "-": case "×": case "÷":
                if (!newNumber && !operator.isEmpty()) {
                    calculate();
                }
                result = Double.parseDouble(display.getText());
                operator = text;
                newNumber = true;
                break;
            case "sin":
                double val = Double.parseDouble(display.getText());
                if (shiftMode) {
                    // asin (inverse sine)
                    display.setText(String.valueOf(Math.toDegrees(Math.asin(val))));
                    saveToHistory("asin(" + val + ")", Math.toDegrees(Math.asin(val)));
                } else {
                    display.setText(String.valueOf(Math.sin(Math.toRadians(val))));
                    saveToHistory("sin(" + val + ")", Math.sin(Math.toRadians(val)));
                }
                newNumber = true;
                shiftMode = false;
                display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: white;");
                break;
            case "cos":
                val = Double.parseDouble(display.getText());
                if (shiftMode) {
                    // acos (inverse cosine)
                    display.setText(String.valueOf(Math.toDegrees(Math.acos(val))));
                    saveToHistory("acos(" + val + ")", Math.toDegrees(Math.acos(val)));
                } else {
                    display.setText(String.valueOf(Math.cos(Math.toRadians(val))));
                    saveToHistory("cos(" + val + ")", Math.cos(Math.toRadians(val)));
                }
                newNumber = true;
                shiftMode = false;
                display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: white;");
                break;
            case "tan":
                val = Double.parseDouble(display.getText());
                if (shiftMode) {
                    // atan (inverse tangent)
                    display.setText(String.valueOf(Math.toDegrees(Math.atan(val))));
                    saveToHistory("atan(" + val + ")", Math.toDegrees(Math.atan(val)));
                } else {
                    display.setText(String.valueOf(Math.tan(Math.toRadians(val))));
                    saveToHistory("tan(" + val + ")", Math.tan(Math.toRadians(val)));
                }
                newNumber = true;
                shiftMode = false;
                display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: white;");
                break;
            case "√":
                val = Double.parseDouble(display.getText());
                if (shiftMode) {
                    // Cube root
                    double cubeRoot = Math.cbrt(val);
                    display.setText(String.valueOf(cubeRoot));
                    saveToHistory("∛(" + val + ")", cubeRoot);
                } else {
                    double sqrtResult = Math.sqrt(val);
                    display.setText(String.valueOf(sqrtResult));
                    saveToHistory("√(" + val + ")", sqrtResult);
                }
                newNumber = true;
                shiftMode = false;
                display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: white;");
                break;
            case "x²":
                val = Double.parseDouble(display.getText());
                if (shiftMode) {
                    // Power function - for now just x^3
                    double cubed = val * val * val;
                    display.setText(String.valueOf(cubed));
                    saveToHistory(val + "³", cubed);
                } else {
                    double squared = val * val;
                    display.setText(String.valueOf(squared));
                    saveToHistory(val + "²", squared);
                }
                newNumber = true;
                shiftMode = false;
                display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: white;");
                break;
            case "log":
                val = Double.parseDouble(display.getText());
                if (shiftMode) {
                    // 10^x
                    double result10x = Math.pow(10, val);
                    display.setText(String.valueOf(result10x));
                    saveToHistory("10^" + val, result10x);
                } else {
                    double logResult = Math.log10(val);
                    display.setText(String.valueOf(logResult));
                    saveToHistory("log(" + val + ")", logResult);
                }
                newNumber = true;
                shiftMode = false;
                display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: white;");
                break;
            case "ln":
                val = Double.parseDouble(display.getText());
                if (shiftMode) {
                    // e^x
                    double resultEx = Math.exp(val);
                    display.setText(String.valueOf(resultEx));
                    saveToHistory("e^" + val, resultEx);
                } else {
                    double lnResult = Math.log(val);
                    display.setText(String.valueOf(lnResult));
                    saveToHistory("ln(" + val + ")", lnResult);
                }
                newNumber = true;
                shiftMode = false;
                display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right; -fx-background-color: white;");
                break;
            case "π":
                display.setText(String.valueOf(Math.PI));
                newNumber = true;
                break;
            case "e":
                display.setText(String.valueOf(Math.E));
                newNumber = true;
                break;
            default:
                if (text.matches("[0-9.]")) {
                    if (newNumber) {
                        display.setText(text);
                        newNumber = false;
                    } else {
                        String curr = display.getText();
                        if (text.equals(".") && curr.contains(".")) return;
                        if (curr.equals("0") && !text.equals(".")) {
                            display.setText(text);
                        } else {
                            display.setText(curr + text);
                        }
                    }
                }
                break;
        }
    }
    
    private void calculate() {
        try {
            double operand = Double.parseDouble(display.getText());
            double prevResult = result;
            
            switch (operator) {
                case "+": result += operand; break;
                case "-": result -= operand; break;
                case "×": result *= operand; break;
                case "÷": 
                    if (operand != 0) result /= operand;
                    else { display.setText("Error"); return; }
                    break;
            }
            
            display.setText(String.valueOf(result));
            
            // Save to history
            String calculation = prevResult + " " + operator + " " + operand;
            saveToHistory(calculation, result);
            
        } catch (Exception e) {
            display.setText("Error");
        }
    }
}