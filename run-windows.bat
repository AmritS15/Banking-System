@echo off
cd /d "%~dp0"
echo Starting Banking System...
java --module-path ".\javafxwin-sdk-21.0.9\lib" --add-modules javafx.controls,javafx.fxml -cp "bin" com.amrit.bank.BankUI
echo.
echo Application closed.
pause