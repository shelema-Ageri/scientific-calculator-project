# 🧮 Scientific Calculator Project

A comprehensive JavaFX-based scientific calculator with advanced features including unit conversion, graph plotting, geometry calculations, and calculation history.

## ✨ Features

### 🔢 Core Calculator
- **Beautiful gradient interface** with modern styling and hover effects
- **Basic arithmetic operations**: +, -, ×, ÷
- **Scientific functions**: sin, cos, tan, log, ln, √, x², π, e
- **SHIFT mode** for inverse functions (asin, acos, atan, 10^x, e^x, ∛, x³)
- **Mean calculator** for statistical calculations
- **Visual feedback** for SHIFT mode and operations

### 🔧 All Features Menu
- **One-click access** to all calculator features
- **Seamless navigation** between different tools
- **Back to ALL FEATURES** from every feature

### 🔄 Unit Converter
- **Length conversion**: Meters, Kilometers, Centimeters, Millimeters, Inches, Feet, Yards, Miles
- **Weight conversion**: Kilograms, Grams, Pounds, Ounces, Tons
- **Temperature conversion**: Celsius, Fahrenheit, Kelvin

### 📊 Graph Plotter
- **Function plotting** with customizable ranges
- **Predefined functions**: sin(x), cos(x), tan(x), x², x³
- **Interactive charts** with zoom and pan capabilities
- **Custom function input** support

### 📐 Geometry Calculator
- **Area calculations**: Rectangle, Square, Circle, Triangle
- **Volume calculations**: Cube, Rectangular Prism, Cylinder, Sphere
- **Perimeter calculations**: Rectangle, Square, Circle, Triangle
- **Dropdown shape selection** for easy use

### 📝 Calculation History
- **Session-based history** tracking
- **Clear and refresh** functionality
- **Detailed calculation records**

## 🚀 Getting Started

### Prerequisites
- **Java 11 or higher**
- **JavaFX SDK** (if not included with your JDK)
- **NetBeans IDE** (recommended) or any Java IDE

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/shelema-Ageri/scientific-calculator-project.git
   cd scientific-calculator-project
   ```

2. **Open in NetBeans**
   - Open NetBeans IDE
   - File → Open Project
   - Select the cloned project folder

3. **Run the application**
   - Right-click on the project → Run (F6)
   - Or right-click `Main.java` → Run File
   - Or double-click `FinalCalculator.bat`

### Alternative Running Methods

#### Command Line
```bash
# Compile
javac -cp . src/scientific/cal/*.java

# Run
java -cp . Main
```

#### Direct JavaFX
```bash
java -cp . scientific.cal.FinalCalculator
```

## 🏗️ Project Structure

```
scientific-calculator-project/
├── src/
│   └── scientific/
│       └── cal/
│           ├── FinalCalculator.java      # Main calculator class
│           ├── UnitConverter.java        # Unit conversion functionality
│           ├── GraphPlotter.java         # Graph plotting features
│           ├── GeometryCalculator.java   # Geometry calculations
│           └── DatabaseManager.java      # History management
├── Main.java                             # Entry point
├── FinalCalculator.bat                   # Windows batch file
├── nbproject/                            # NetBeans project files
└── README.md                             # This file
```

## 🎯 Usage

### Basic Calculator
1. **Launch the application**
2. **Use number buttons** for input
3. **Click operators** (+, -, ×, ÷) for calculations
4. **Press = or Enter** for results

### Scientific Functions
1. **Enter a number**
2. **Click scientific function buttons** (sin, cos, tan, etc.)
3. **Use SHIFT button** for inverse functions
4. **Results appear instantly**

### All Features
1. **Click "✨ ALL FEATURES ✨" button**
2. **Select desired feature** from the menu
3. **Use the feature** with intuitive interface
4. **Click "⬅ Back to ALL FEATURES"** to return

### Unit Converter
1. **Access via ALL FEATURES menu**
2. **Enter value** to convert
3. **Select source and target units**
4. **Click Convert** for instant results

### Graph Plotter
1. **Access via ALL FEATURES menu**
2. **Enter mathematical function** (e.g., x^2, sin(x))
3. **Set range** (from/to values)
4. **Click Plot Graph** to visualize

### Geometry Calculator
1. **Access via ALL FEATURES menu**
2. **Select calculation type** (Area, Volume, Perimeter)
3. **Choose shape** from dropdown
4. **Enter dimensions** and calculate

## 🎨 Interface Highlights

- **Gradient backgrounds** with professional styling
- **Hover animations** on all interactive elements
- **Color-coded buttons**: Numbers (blue), Operators (orange), Functions (green)
- **Visual SHIFT feedback** with color changes
- **Modern shadows and rounded corners**
- **Responsive layout** that adapts to content

## 🔧 Technical Details

### Built With
- **JavaFX** - UI framework
- **Java 11+** - Programming language
- **NetBeans** - IDE and project structure

### Key Classes
- `FinalCalculator` - Main application class extending JavaFX Application
- `UnitConverter` - Handles all unit conversion logic
- `GraphPlotter` - Mathematical function plotting with JavaFX charts
- `GeometryCalculator` - Geometric calculations with shape selection
- `DatabaseManager` - Optional SQLite integration for persistent history

### Architecture
- **Single main function** in `Main.java` for easy execution
- **Modular design** with separate classes for each feature
- **JavaFX Application lifecycle** management
- **Event-driven UI** with lambda expressions

## 🤝 Contributing

1. **Fork the repository**
2. **Create a feature branch** (`git checkout -b feature/AmazingFeature`)
3. **Commit your changes** (`git commit -m 'Add some AmazingFeature'`)
4. **Push to the branch** (`git push origin feature/AmazingFeature`)
5. **Open a Pull Request**

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Shelema Ageri**
- GitHub: [@shelema-Ageri](https://github.com/shelema-Ageri)

## 🙏 Acknowledgments

- JavaFX community for excellent documentation
- NetBeans team for the robust IDE
- Mathematical function libraries for accurate calculations

## 📸 Screenshots

### Main Calculator Interface
Beautiful gradient interface with scientific functions and ALL FEATURES button.

### Unit Converter
Comprehensive unit conversion for length, weight, and temperature.

### Graph Plotter
Interactive mathematical function plotting with customizable ranges.

### Geometry Calculator
Shape-based calculations with dropdown selection and instant results.

---

**⭐ Star this repository if you found it helpful!**

**🐛 Found a bug? Please open an issue.**

**💡 Have a feature request? We'd love to hear it!**
