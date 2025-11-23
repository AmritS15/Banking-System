package com.amrit.bank;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class BankUI extends Application {

	private Bank bank = new Bank();

	@Override
	public void start(Stage primaryStage) {
		bank.addAccount(new Savings("S001", 1000, 0.02));
		bank.addAccount(new Current("C001", 500, 200));

		Label title = new Label("Banking System");
		title.setFont(Font.font("System", FontWeight.SEMI_BOLD, 24));
		title.setTextFill(Color.DARKBLUE);

		Button btnDeposit = createStyledButton("Deposit", "#2E8B57");
		Button btnWithdraw = createStyledButton("Withdraw", "#FF6B6B");
		Button btnShowBalance = createStyledButton("Show Balance", "#4A90E2");
		Button btnShowAll = createStyledButton("Show All Accounts", "#9B59B6");
		Button btnInterest = createStyledButton("Add Monthly Interest", "#F39C12");
		Button btnTransactions = createStyledButton("Show Transactions", "#16A085");
		Button btnExit = createStyledButton("Exit", "#95A5A6");

		TextArea outputArea = new TextArea();
		outputArea.setEditable(false);
		outputArea.setPrefHeight(300);
		outputArea.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 12px;");

		ScrollPane scrollPane = new ScrollPane(outputArea);
		scrollPane.setFitToWidth(true);

		VBox buttonBox = new VBox(10, btnDeposit, btnWithdraw, btnShowBalance, btnShowAll, btnInterest, btnTransactions,
				btnExit);
		buttonBox.setAlignment(Pos.CENTER);
		buttonBox.setPadding(new Insets(20));

		VBox root = new VBox(20, title, buttonBox, scrollPane);
		root.setPadding(new Insets(20));
		root.setAlignment(Pos.TOP_CENTER);
		root.setStyle("-fx-background-color: #F8F9FA;");

		btnDeposit.setOnAction(e -> deposit(outputArea));
		btnWithdraw.setOnAction(e -> withdraw(outputArea));
		btnShowBalance.setOnAction(e -> showBalance(outputArea));
		btnShowAll.setOnAction(e -> showAllAccounts(outputArea));
		btnInterest.setOnAction(e -> addMonthlyInterest(outputArea));
		btnTransactions.setOnAction(e -> showTransactions(outputArea));
		btnExit.setOnAction(e -> primaryStage.close());

		Scene scene = new Scene(root, 500, 650);
		primaryStage.setTitle("Banking System");
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	private Button createStyledButton(String text, String color) {
		Button button = new Button(text);
		button.setPrefWidth(200);
		button.setPrefHeight(35);
		button.setStyle("-fx-background-color: " + color + "; " + "-fx-text-fill: white; " + "-fx-font-weight: bold; "
				+ "-fx-font-size: 14px; " + "-fx-background-radius: 5;");

		button.setOnMouseEntered(
				e -> button.setStyle("-fx-background-color: derive(" + color + ", -20%); " + "-fx-text-fill: white; "
						+ "-fx-font-weight: bold; " + "-fx-font-size: 14px; " + "-fx-background-radius: 5;"));
		button.setOnMouseExited(e -> button.setStyle("-fx-background-color: " + color + "; " + "-fx-text-fill: white; "
				+ "-fx-font-weight: bold; " + "-fx-font-size: 14px; " + "-fx-background-radius: 5;"));
		return button;
	}

	private void deposit(TextArea output) {
		TextInputDialog accDialog = new TextInputDialog();
		accDialog.setTitle("Deposit");
		accDialog.setHeaderText("Deposit Money");
		accDialog.setContentText("Enter account number:");

		accDialog.showAndWait().ifPresent(accNo -> {
			Account acc = bank.findAccount(accNo);
			if (acc != null) {
				TextInputDialog amountDialog = new TextInputDialog();
				amountDialog.setTitle("Deposit Amount");
				amountDialog.setHeaderText("Deposit into account: " + accNo);
				amountDialog.setContentText("Enter amount to deposit:");

				amountDialog.showAndWait().ifPresent(amountStr -> {
					try {
						double amount = Double.parseDouble(amountStr);
						acc.deposit(amount);
						output.setText("SUCCESS: Deposited " + amount + " into account " + accNo + "\nNew balance: "
								+ acc.getBalance());
					} catch (NumberFormatException e) {
						output.setText("ERROR: Invalid amount entered.");
					}
				});
			} else {
				output.setText("ERROR: Account not found: " + accNo);
			}
		});
	}

	private void withdraw(TextArea output) {
		TextInputDialog accDialog = new TextInputDialog();
		accDialog.setTitle("Withdraw");
		accDialog.setHeaderText("Withdraw Money");
		accDialog.setContentText("Enter account number:");

		accDialog.showAndWait().ifPresent(accNo -> {
			Account acc = bank.findAccount(accNo);
			if (acc != null) {
				TextInputDialog amountDialog = new TextInputDialog();
				amountDialog.setTitle("Withdraw Amount");
				amountDialog.setHeaderText("Withdraw from account: " + accNo);
				amountDialog.setContentText("Enter amount to withdraw:");

				amountDialog.showAndWait().ifPresent(amountStr -> {
					try {
						double amount = Double.parseDouble(amountStr);
						if (acc.withdraw(amount)) {
							output.setText("SUCCESS: Withdrawn " + amount + " from account " + accNo + "\nNew balance: "
									+ acc.getBalance());
						} else {
							output.setText(
									"ERROR: Withdrawal failed - Insufficient funds or overdraft limit exceeded.");
						}
					} catch (NumberFormatException e) {
						output.setText("ERROR: Invalid amount entered.");
					}
				});
			} else {
				output.setText("ERROR: Account not found: " + accNo);
			}
		});
	}

	private void showBalance(TextArea output) {
		TextInputDialog dialog = new TextInputDialog();
		dialog.setTitle("Show Balance");
		dialog.setHeaderText("Check Account Balance");
		dialog.setContentText("Enter account number:");

		dialog.showAndWait().ifPresent(accNo -> {
			Account acc = bank.findAccount(accNo);
			if (acc != null) {
				output.setText("Account: " + accNo + "\nBalance: " + acc.getBalance());
			} else {
				output.setText("ERROR: Account not found: " + accNo);
			}
		});
	}

	private void showAllAccounts(TextArea output) {
		StringBuilder sb = new StringBuilder("ALL ACCOUNTS\n");
		sb.append("====================\n");
		for (Account acc : bank.getAccounts()) {
			sb.append(acc).append("\n");
		}
		output.setText(sb.toString());
	}

	private void addMonthlyInterest(TextArea output) {
		StringBuilder sb = new StringBuilder("MONTHLY INTEREST\n");
		sb.append("====================\n");
		for (Account acc : bank.getAccounts()) {
			if (acc instanceof Savings) {
				double oldBalance = acc.getBalance();
				((Savings) acc).addMonthlyInterest();
				sb.append("Interest added to " + acc.getAccountNumber() + " | Old: " + oldBalance + " | New: "
						+ acc.getBalance() + "\n");
			}
		}
		output.setText(sb.toString());
	}

	private void showTransactions(TextArea output) {
		TextInputDialog dialog = new TextInputDialog();
		dialog.setTitle("Show Transactions");
		dialog.setHeaderText("View Transaction History");
		dialog.setContentText("Enter account number:");

		dialog.showAndWait().ifPresent(accNo -> {
			Account acc = bank.findAccount(accNo);
			if (acc != null) {
				StringBuilder sb = new StringBuilder("TRANSACTIONS FOR " + accNo + "\n");
				sb.append("====================\n");
				for (String transaction : acc.getTransactions()) {
					sb.append(transaction).append("\n");
				}
				output.setText(sb.toString());
			} else {
				output.setText("ERROR: Account not found: " + accNo);
			}
		});
	}

	public static void main(String[] args) {
		launch(args);
	}
}