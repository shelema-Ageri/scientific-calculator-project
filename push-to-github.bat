@echo off
echo ========================================
echo    🚀 PUSHING TO GITHUB REPOSITORY
echo ========================================
echo.
echo Repository: https://github.com/shelema-Ageri/scientific-calculator-project.git
echo.

echo 📁 Initializing Git repository...
git init

echo 📝 Adding all files...
git add .

echo 💬 Committing changes...
git commit -m "Initial commit: Complete Scientific Calculator with JavaFX"

echo 🔗 Adding remote repository...
git remote add origin https://github.com/shelema-Ageri/scientific-calculator-project.git

echo 🚀 Pushing to GitHub...
git branch -M main
git push -u origin main

echo.
echo ✅ Successfully pushed to GitHub!
echo 🌐 View your repository at: https://github.com/shelema-Ageri/scientific-calculator-project
echo.
pause