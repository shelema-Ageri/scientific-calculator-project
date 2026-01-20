#!/bin/bash

echo "========================================"
echo "    COMPLETE SCIENTIFIC CALCULATOR"
echo "    All-in-One: Calculator + Converter + Graph + Database"
echo "========================================"
echo
echo "Starting Complete Calculator..."
echo "Features:"
echo "- Scientific Calculator with all functions"
echo "- Unit Converter (Length, Weight, Temperature)"
echo "- Graph Plotter for mathematical functions"
echo "- Database to save calculation history"
echo

java -cp . scientific.cal.SimpleCalculator

echo
echo "Calculator closed."
read -p "Press Enter to exit..."