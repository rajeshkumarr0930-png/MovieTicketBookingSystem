# Movie Ticket Booking System using 2D Array and HashMap

A simple console-based Java Movie Ticket Booking System that demonstrates theater seat management using a **2D Array** and efficient booking management using a **HashMap**. The project is designed as a **Low-Level Design (LLD)** implementation showcasing Object-Oriented Programming (OOP) concepts such as classes, objects, encapsulation, abstraction, and modular programming.

---

## Overview

The application allows users to:

- Display Theater Seats
- Book Movie Tickets
- Cancel Ticket Bookings
- Search Customer Bookings
- View All Bookings
- Prevent Double Booking
- Exit the Application

The system uses two important data structures:

- **2D Array** – Represents the theater seating arrangement.
- **HashMap** – Stores customer booking information for fast searching.

---

## Problem Statement

Develop a console-based Movie Ticket Booking System that models theater seating using a **2D Array** and efficiently manages customer bookings using a **HashMap** while following Object-Oriented Programming principles.

---

## Objectives

- Develop a movie ticket booking application in Java.
- Represent theater seats using a 2D Array.
- Store booking information using HashMap.
- Implement seat booking and cancellation.
- Prevent double booking.
- Apply Object-Oriented Programming concepts.
- Build a menu-driven console application.

---

## Features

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

## Technologies Used

| Technology | Description |
|------------|-------------|
| Language | Java |
| IDE | Visual Studio Code |
| Data Structures | 2D Array, HashMap |
| Version Control | Git |
| Repository | GitHub |

---

## Data Structures Used

## 1. 2D Array

The theater seating arrangement is represented using a **2D Array**.

Each element represents one seat.

Example:

```text
        1 2 3 4 5

A       A A A A A
B       A A B A A
C       A A A A A
D       A A A A A
E       A A A A A
```

Where:

- **A** = Available Seat
- **B** = Booked Seat

The 2D Array is used for:

- Displaying seats
- Booking seats
- Cancelling seats
- Checking seat availability

---

## 2. HashMap

Booking information is stored using a **HashMap**.

Structure:

```
HashMap<String, Booking>
```

- **Key:** Customer Name
- **Value:** Booking Object

Advantages:

- Fast searching
- Fast insertion
- Fast deletion
- Average Time Complexity: O(1)

---

# Project Structure

```text
MovieTicketBookingSystem
│
├── README.md
├── .gitignore
│
├── docs
│   ├── FlowDiagram.png
│   └── ProjectDocumentation.md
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

# Flow Diagram

![Flow Diagram](docs/FlowDiagram.png)

---

# Classes Used

The project contains four Java classes.

---

## Main.java

### Responsibilities

- Displays the menu.
- Reads user input.
- Controls program execution.
- Creates required objects.
- Calls methods based on user choice.

---

## Theater.java

### Purpose

Manages the theater seating arrangement using a **2D Array**.

### Responsibilities

- Initialize seats.
- Display seat layout.
- Check seat availability.
- Book seats.
- Cancel seats.

### Data Structure Used

- 2D Array

---

## Booking.java

### Purpose

Stores customer booking information.

### Attributes

- Customer Name
- Seat Number

### Responsibilities

- Store booking details.
- Return booking information.

---

## BookingManager.java

### Purpose

Manages all booking operations using HashMap.

### Responsibilities

- Add booking.
- Remove booking.
- Search booking.
- Display all bookings.
- Check existing bookings.

### Data Structure Used

- HashMap

---

# Algorithm

1. Start the application.
2. Create Theater object.
3. Create BookingManager object.
4. Initialize theater seats.
5. Display the menu.
6. Read user choice.
7. Display seats.
8. Book ticket.
9. Cancel ticket.
10. Search booking.
11. Display all bookings.
12. Repeat until Exit option is selected.

---

# Sample Output

```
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

Seat Layout:

```text
        1 2 3 4 5

A       A A A A A
B       A A B A A
C       A A A A A
D       A A A A A
E       A A A A A
```

---

# OOP Concepts Used

## Classes and Objects

Used to represent different entities:

- Theater
- Booking
- BookingManager

## Encapsulation

Data is protected using classes and methods.

## Abstraction

Each class performs a specific responsibility.

## Modularity

The application is divided into multiple classes for better maintenance.

---

# Time Complexity

| Operation | Complexity |
|-----------|------------|
| Display Seats | O(R × C) |
| Book Seat | O(1) |
| Cancel Seat | O(1) |
| Search Booking | O(1) |
| Add Booking | O(1) |
| Remove Booking | O(1) |

---

# Learning Outcomes

- Understanding of 2D Arrays.
- Practical implementation of HashMap.
- Java Object-Oriented Programming.
- Low-Level Design principles.
- Menu-driven application development.
- Git and GitHub workflow.

---

# Future Enhancements

- Multiple Movies
- Multiple Screens
- Different Show Timings
- Ticket Price Calculation
- Booking ID Generation
- User Authentication
- Database Integration
- Spring Boot Backend API
- React Frontend Application

---

# Author

**Rajesh Kumar R**

Electrical and Electronics Engineering

GitHub:

https://github.com/rajeshkumarr0930-png

---

# License

This project is developed for educational and learning purposes.