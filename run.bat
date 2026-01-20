@echo off
echo Enhanced Scientific Calculator
echo =============================

echo Cleaning previous build...
if exist build rmdir /s /q build
mkdir build\classes

echo Compiling Java files...
javac -cp . -d build\classes src\scientific\cal\*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Copying FXML and CSS files...
copy src\scientific\cal\*.fxml build\classes\scientific\cal\
copy src\scientific\cal\*.css build\classes\scientific\cal\ 2>nul

echo Running application...
java -cp build\classes --module-path "C:\Program Files\Java\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml scientific.cal.ScientificCal

pause