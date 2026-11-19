# 🍔 Food Delivery Management System

A Java-based console application that simulates a food delivery service, featuring customer authentication, food ordering, order management, and delivery route estimation using fundamental data structures and graph algorithms.

## 📌 Overview

The Food Delivery Management System allows customers to create accounts, log in, browse a predefined restaurant menu, select food items with quantities, and place orders.

The application also simulates a geographical delivery network and calculates the shortest delivery route using **Dijkstra's Algorithm**. Customer details, order records, and network information are stored locally using Java File Handling and Object Serialization.

## ✨ Features

- **Customer Authentication:** Customer registration and login with input validation.
- **Restaurant Menu:** Browse predefined food items and their prices.
- **Order Management:** Select food items, specify quantities, and generate order summaries.
- **Delivery Route Estimation:** Calculate the shortest travel-time route to a delivery destination.
- **Data Persistence:** Store and retrieve customer and order information using file handling.
- **Input Validation:** Handle invalid inputs and application-specific errors.

## 🛠️ Technologies Used

- **Language:** Java
- **Data Structures:** LinkedList, HashMap, ArrayList, PriorityQueue
- **Algorithms:** Dijkstra's Shortest Path Algorithm
- **Concepts:** Graphs, Min Heap, File Handling, Object Serialization, Exception Handling

## 🧠 Data Structures in Action

| Data Structure | Application |
|---|---|
| LinkedList | Managing customer and order records |
| HashMap | Key-value storage and efficient lookups |
| Graph | Representing geographical locations and delivery connections |
| PriorityQueue | Processing locations based on minimum tentative travel time in Dijkstra's algorithm |
| ArrayList | Managing restaurant menu items and selected food items |

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK)
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/gopikrishnamahalingam/Food-Delivery-Management-System.git
   ```

2. Navigate to the project directory:

   ```bash
   cd Food-Delivery-Management-System
   ```

3. Open the project in your preferred Java IDE.

4. Locate and execute the main application class.

## 💾 Data Storage

The application uses Java File Handling and Object Serialization to maintain persistent records.

The stored information includes:
- Customer details
- Order information
- Geographical network data

This allows previously saved information to be retrieved across application executions without requiring an external database.

## ⚠️ Limitations

- Supports one predefined restaurant.
- Uses a simulated geographical network.
- Does not include live GPS tracking or real-time traffic information.
- Does not support online payments.
- Uses local file-based storage instead of a database.

## 🔮 Future Improvements

- Integration with MySQL for database management.
- Secure password hashing.
- Support for multiple restaurants.
- Order tracking and delivery status management.
- Improved delivery route optimization.
- Graphical interface using Java Swing or a web-based frontend.

