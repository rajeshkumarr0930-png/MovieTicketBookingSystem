# 🎬 Movie Ticket Booking System

A Java console-based Movie Ticket Booking System developed using Object-Oriented Programming (OOP) concepts. This project demonstrates a backend implementation of seat booking, cancellation, booking management, and seat availability using a 2D Array and HashMap.

---

## 📌 Features

- Display Theater Seating Layout
- Book Movie Tickets
- Cancel Booked Tickets
- Search Customer Booking
- View All Bookings
- Prevent Double Booking
- Menu-Driven Console Application

---

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- 2D Array
- HashMap
- VS Code
- Git
- GitHub

---

## 📂 Project Structure

```
MovieTicketBookingSystem
│
├── src
│   ├── Booking.java
│   ├── BookingManager.java
│   ├── Theater.java
│   └── Main.java
│
├── README.md
└── .gitignore
```

---

## 🚀 How to Run

### Clone the Repository

```bash
git clone https://github.com/rajeshkumarr0930-png/MovieTicketBookingSystem.git
```

### Open the Project

Open the project in Visual Studio Code.

### Compile

```bash
javac src/*.java
```

### Run

```bash
java -cp src Main
```

---

## 📋 Menu

```
========== Movie Ticket Booking System ==========

1. Display Seats
2. Book Ticket
3. Cancel Ticket
4. View All Bookings
5. Search Booking
6. Exit
```

---

## 💺 Seat Representation

| Symbol | Meaning |
|--------|---------|
| A | Available Seat |
| B | Booked Seat |

---

## 📸 Sample Output

```
========== Movie Ticket Booking System ==========

1. Display Seats
2. Book Ticket
3. Cancel Ticket
4. View All Bookings
5. Search Booking
6. Exit

Enter your choice: 2

Enter Customer Name: Rajesh

Enter Row (A-E): B

Enter Column (1-5): 3

Ticket Booked Successfully.
```

Display Seats

```
   1 2 3 4 5

A  A A A A A
B  A A B A A
C  A A A A A
D  A A A A A
E  A A A A A
```

---

## 📖 Classes Used

### Booking.java
- Stores customer details
- Stores seat number
- Uses constructor, getters, setters, and `toString()`

### Theater.java
- Manages theater seats using a 2D Array
- Displays seats
- Books seats
- Cancels seats
- Prevents double booking

### BookingManager.java
- Uses HashMap to manage bookings
- Stores customer booking details
- Searches bookings
- Removes bookings
- Displays all bookings

### Main.java
- Menu-driven application
- Accepts user input
- Connects all classes
- Controls program flow

---

## 🎯 Learning Outcomes

- Object-Oriented Programming
- Classes and Objects
- Constructors
- Encapsulation
- Arrays
- 2D Arrays
- HashMap
- Scanner
- Loops
- Conditional Statements
- Git & GitHub

---

## 👨‍💻 Author

**Rajesh Kumar R**

GitHub: https://github.com/rajeshkumarr0930-png

---

## ⭐ Future Enhancements

- Multiple Movies
- Multiple Screens
- Show Timings
- Ticket Price Calculation
- Booking ID Generation
- User Login
- Admin Panel
- Database Integration (MySQL)
- Spring Boot REST API
- React Frontend

---

### ⭐ If you like this project, consider giving it a Star on GitHub.