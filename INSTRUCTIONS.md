# How to Run the Enhanced Scientific Calculator

## Quick Start - Basic Version (Recommended)

The `BasicCalculator.java` is a simplified version that works without FXML and should run immediately:

1. **In NetBeans:**
   - Right-click on `BasicCalculator.java` in the project explorer
   - Select "Run File" (Shift+F6)

2. **From Command Line:**
   ```
   javac -cp . src/scientific/cal/*.java
   java -cp . scientific.cal.BasicCalculator
   ```

## Full Version with FXML

If you want to run the full FXML version (`ScientificCal.java`):

1. **Clean and Rebuild:**
   - In NetBeans: Build → Clean and Build Project
   - Or delete the `build` folder and rebuild

2. **Run the Main Class:**
   - Right-click on `ScientificCal.java`
   - Select "Run File"

## Features Available

### Basic Calculator Features:
- ✅ Basic arithmetic (+, -, ×, ÷)
- ✅ Scientific functions (sin, cos, tan, √, x²)
- ✅ Clear and clear entry functions
- ✅ Decimal point support

### Physics Calculations:
- ✅ Speed calculations (v = d/t)
- ✅ Distance calculations (d = v×t)
- ✅ Volume calculations (sphere, cylinder, cone, cube)
- ✅ Energy calculations (kinetic, potential)
- ✅ Force calculations (F = ma)
- ✅ Projectile motion

### Graph Plotting:
- ✅ Mathematical function plotting
- ✅ Physics data visualization
- ✅ Interactive JavaFX charts

### Database Features (Optional):
- Calculation history storage
- Physics data persistence
- Requires SQLite JDBC driver

## Troubleshooting

### If you get FXML errors:
1. Try running `BasicCalculator.java` instead
2. Clean and rebuild the project
3. Check that JavaFX is properly configured

### If you get compilation errors:
1. Make sure you're using Java 17 or higher
2. Verify JavaFX is in your module path
3. Check that all source files are in the correct package structure

### If database features don't work:
1. Download `sqlite-jdbc-3.44.1.0.jar`
2. Add it to your project's classpath
3. The calculator will work without database (history disabled)

## Project Structure

```
src/scientific/cal/
├── BasicCalculator.java        ← Start here (simple version)
├── ScientificCal.java         ← Full FXML version
├── FXMLDocumentController.java ← FXML controller
├── FXMLDocument.fxml          ← UI layout
├── PhysicsCalculator.java     ← Physics formulas
├── GraphPlotter.java          ← Graph utilities
├── DatabaseManager.java       ← Database operations
└── SimpleCalculatorTest.java  ← Alternative test version
```

## Success Indicators

When the calculator runs successfully, you should see:
1. A window with tabbed interface
2. Calculator tab with number buttons and scientific functions
3. Physics tab with dropdown for calculation types
4. All buttons respond to clicks
5. Calculations display results correctly

## Next Steps

Once you have the basic version running:
1. Test basic arithmetic operations
2. Try scientific functions (sin, cos, etc.)
3. Switch to Physics tab and test calculations
4. Try the graph plotting feature
5. If needed, add SQLite JDBC for database features