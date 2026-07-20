# 🎬 Movie Ticket Booking System using 2D Array and HashMap

A simple console-based Java **Movie Ticket Booking System** developed using **Object-Oriented Programming (OOP)** concepts. This project demonstrates theater seat management using a **2D Array** and customer booking management using a **HashMap**. It is designed as a **Low-Level Design (LLD)** project to showcase clean coding practices, data structures, and modular programming.

---

# 📖 Overview

The application allows users to:

- Display Theater Seats
- Book Movie Tickets
- Cancel Bookings
- Search Customer Booking
- View All Bookings
- Prevent Double Booking
- Exit the Application

The system uses two important data structures:

- **2D Array** – Represents the theater seating layout.
- **HashMap** – Stores customer booking details for fast searching.

---

# ❓ Problem Statement

Develop a console-based Movie Ticket Booking System that models a theater seating arrangement using a **2D Array** and efficiently manages customer bookings using a **HashMap** while following **Object-Oriented Programming (OOP)** principles.

---

# 🎯 Objectives

- Develop a movie ticket booking application in Java.
- Represent theater seats using a 2D Array.
- Store booking details using HashMap.
- Implement seat booking and cancellation.
- Prevent double booking.
- Apply OOP concepts.
- Build a menu-driven console application.

---

# ✨ Features

- Display Theater Seats
- Book Ticket
- Cancel Ticket
- Search Booking
- View All Bookings
- Prevent Double Booking
- Validate Seat Availability
- Menu-Driven Console Interface
- 2D Array Seat Management
- HashMap Booking Management

---

# 🛠 Technologies Used

- **Language:** Java
- **IDE:** Visual Studio Code
- **Data Structures:** 2D Array, HashMap
- **Version Control:** Git
- **Repository:** GitHub

---

# 📚 Data Structures Used

## 1. 2D Array

The theater seating arrangement is represented using a **2D Array**.

Each element represents one seat.

### Example

```text
      1 2 3 4 5

A     A A A A A
B     A A B A A
C     A A A A A
D     A A A A A
E     A A A A A
```

Where:

- **A** = Available Seat
- **B** = Booked Seat

### Purpose

- Display seats
- Book seats
- Cancel seats
- Check seat availability

---

## 2. HashMap

Booking details are stored using **HashMap**.

- **Key:** Customer Name
- **Value:** Booking Object

### Advantages

- Fast searching
- Fast insertion
- Fast deletion
- Average Time Complexity: **O(1)**

---

# 📁 Project Structure

```text
MovieTicketBookingSystem
│
├── README.md
├── .gitignore
│
├── docs
│   ├── ProjectDocumentation.md
│   └── FlowDiagram.png
│
├── output
│   └── SampleOutput.txt
│
└── src
    ├── Main.java
    ├── Theater.java
    ├── Booking.java
    └── BookingManager.java
```

---

# 🔄 Flow Diagram

```text
Start
   │
   ▼
Display Menu
   │
   ├───────────────┐
   ▼               ▼
Display Seats   Book Ticket
   │               │
   ▼               ▼
Cancel Ticket  Search Booking
   │               │
   └──────┬────────┘
          ▼
 View All Bookings
          │
          ▼
         Exit
```

---

# 🏗 Classes Used

## Main.java

Responsibilities:

- Displays the menu
- Accepts user input
- Creates objects
- Controls program execution

---

## Theater.java

Responsibilities:

- Initialize theater seats
- Display seating layout
- Book seats
- Cancel seats
- Validate seat availability

---

## Booking.java

Stores booking information.

Attributes:

- Customer Name
- Seat Number

---

## BookingManager.java

Responsible for booking management.

Methods:

- addBooking()
- removeBooking()
- getBooking()
- displayBookings()
- containsCustomer()

---

# ⚙ Algorithm

1. Start the application.
2. Create Theater object.
3. Create BookingManager object.
4. Initialize theater seats.
5. Display menu.
6. Read user choice.
7. Display seats.
8. Book ticket.
9. Cancel booking.
10. Search booking.
11. Display all bookings.
12. Repeat until Exit.

---

# 💻 Sample Output

```text
=========================================
      MOVIE TICKET BOOKING SYSTEM
=========================================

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

### Seat Layout

```text
      1 2 3 4 5

A     A A A A A
B     A A B A A
C     A A A A A
D     A A A A A
E     A A A A A
```

---

# 📌 OOP Concepts Used

- Classes and Objects
- Encapsulation
- Constructors
- Method Calling
- Abstraction
- Modularity

---

# ⏱ Time Complexity

| Operation | Complexity |
|-----------|------------|
| Display Seats | O(R × C) |
| Book Seat | O(1) |
| Cancel Seat | O(1) |
| Search Booking | O(1) |
| Add Booking | O(1) |
| Remove Booking | O(1) |

---

# 📚 Learning Outcomes

- Understanding of 2D Arrays
- Practical implementation of HashMap
- Java Object-Oriented Programming
- Low-Level Design (LLD)
- Menu-Driven Application Development
- Git & GitHub Version Control

---

# 🚀 Future Enhancements

- Multiple Movies
- Multiple Screens
- Show Timings
- Ticket Price Calculation
- Booking ID Generation
- User Authentication
- Database Integration (MySQL)
- Spring Boot REST API
- React Frontend

---

# 👨‍💻 Author

**Rajesh Kumar R**

**Department:** Electrical and Electronics Engineering

**GitHub:** https://github.com/rajeshkumarr0930-png

---

# 📄 License

This project is developed for educational and learning purposes.

---

⭐ **If you found this project useful, consider giving it a Star on GitHub!**