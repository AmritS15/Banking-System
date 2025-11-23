#!/bin/bash
cd "$(dirname "$0")"
echo "=== Starting Banking System ==="
echo "Working directory: $(pwd)"
echo "Java version:"
/opt/homebrew/opt/openjdk@21/bin/java -version
echo "Starting application..."
/opt/homebrew/opt/openjdk@21/bin/java --module-path "/Users/amrit/javafx-sdk-21.0.9/lib" --add-modules javafx.controls,javafx.fxml -cp "bin" com.amrit.bank.BankUI
echo "=== Application closed ==="
read -p "Press Enter to close this window..."