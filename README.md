# Stock Trading Platform

A Java-based Stock Trading Platform developed as part of my **CodeAlpha Java Programming Internship**.

## 📌 Project Overview

The Stock Trading Platform is a console-based Java application that simulates a basic stock trading environment. Users can view market data, buy and sell stocks, manage their portfolio, and view transaction and performance history.

The project demonstrates **Object-Oriented Programming (OOP)** concepts using separate classes for stocks, users, and transactions.

## ✨ Features

* View available stock market data
* Buy stocks
* Sell stocks
* Track portfolio holdings
* View portfolio value
* View available balance
* View total account value
* View transaction history
* Track portfolio performance history
* Validate stock quantity and balance
* Case-insensitive stock symbol search

## 📊 Available Stocks

| Symbol   | Company             |    Price |
| -------- | ------------------- | -------: |
| TCS      | Tata Consultancy    | Rs. 3500 |
| INFY     | Infosys             | Rs. 1800 |
| RELIANCE | Reliance Industries | Rs. 2900 |
| HDFC     | HDFC Bank           | Rs. 1650 |
| WIPRO    | Wipro               |  Rs. 550 |

> The stock prices in this project are simulated values for educational purposes.

## 🛠️ Technologies Used

* **Java**
* **Object-Oriented Programming (OOP)**
* **ArrayList**
* **HashMap**
* **Git & GitHub**

## 📂 Project Structure

```text
Stock Trading Platform/
│
├── Stock.java
├── User.java
├── Transaction.java
├── StockTradingPlatform.java
├── README.md
└── .gitignore
```

## 🧱 OOP Classes

### Stock

Stores stock information such as:

* Stock symbol
* Company name
* Stock price

### User

Manages:

* User name
* Account balance
* Stock portfolio
* Buy and sell operations
* Performance history

### Transaction

Stores:

* Transaction type
* Stock symbol
* Quantity
* Price
* Total transaction value

### StockTradingPlatform

Contains the main program and menu system for interacting with the platform.

## ▶️ How to Run

### 1. Compile the program

```bash
javac *.java
```

### 2. Run the program

```bash
java StockTradingPlatform
```

## 💻 Main Menu

```text
========== MAIN MENU ==========
1. View Market Data
2. Buy Stock
3. Sell Stock
4. View Portfolio
5. View Transaction History
6. View Balance
7. View Performance History
8. Exit
```

## 📈 Example

```text
Enter stock symbol to buy: Hdfc
Enter quantity: 5

Stock purchased successfully!
Stock: HDFC
Quantity: 5
Total Cost: Rs.8250.00
```

Portfolio:

```text
===== YOUR PORTFOLIO =====

Symbol     Quantity        Value
HDFC       3               Rs.4950.00

Portfolio Value: Rs.4950.00
Available Balance: Rs.95050.00
Total Account Value: Rs.100000.00
```

## 🎯 Internship Task

This project was developed for **CodeAlpha Java Programming — Task 2: Stock Trading Platform**.

The project implements the required stock market simulation, market data display, buy/sell operations, portfolio tracking, and OOP-based management of stocks, users, and transactions.

## 👨‍💻 Author

**Radheshyam Wayal**

## 📜 Internship

**CodeAlpha — Java Programming Internship**
