# Movie Ticket Booking System Documentation

# 1. Introduction

The Movie Ticket Booking System is a console-based Java application developed using Object-Oriented Programming (OOP) principles. The project simulates a simple movie theater booking process where users can view available seats, book tickets, cancel bookings, search customer bookings, and display all booking information.

The application is designed as a Low-Level Design (LLD) project to demonstrate the practical implementation of Java programming concepts, 2D Arrays, HashMap, and modular software design.

---

# 2. Problem Statement

Develop a console-based Movie Ticket Booking System that manages theater seat bookings efficiently using a 2D Array and HashMap while preventing duplicate bookings and following Object-Oriented Programming principles.

---

# 3. Objectives

- Develop a menu-driven Java application.
- Represent theater seating using a 2D Array.
- Store booking information using HashMap.
- Implement ticket booking functionality.
- Implement ticket cancellation.
- Display seat availability.
- Search customer bookings.
- Prevent double booking.
- Apply Object-Oriented Programming concepts.
- Improve understanding of Java collections.

---

# 4. Scope of the Project

The system provides a simple solution for managing movie ticket bookings in a theater.

The project allows users to

- View seat availability
- Book tickets
- Cancel bookings
- Search bookings
- View all bookings

The project is intended for educational purposes and demonstrates the implementation of basic backend functionality.

---

# 5. Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Visual Studio Code | IDE |
| Git | Version Control |
| GitHub | Repository Hosting |
| HashMap | Booking Management |
| 2D Array | Seat Representation |

---

# 6. Data Structures Used

## 6.1 Two-Dimensional Array

The theater seating arrangement is represented using a 2D Array.

Example

```
      1 2 3 4 5

A     A A A A A
B     A A B A A
C     A A A A A
D     A A A A A
E     A A A A A
```

Where

A = Available

B = Booked

The 2D Array is used for

- Displaying seats
- Booking seats
- Cancelling seats
- Checking availability

---

## 6.2 HashMap

Booking information is stored using a HashMap.

Key

Customer Name

Value

Booking Object

Advantages

- Fast Searching
- Fast Insertion
- Fast Deletion

Average Time Complexity

O(1)

---

# 7. Object-Oriented Programming Concepts

The project implements the following OOP concepts.

## Classes and Objects

Each entity is represented as a class.

Examples

- Booking
- Theater
- BookingManager
- Main

---

## Encapsulation

The Booking class stores data using private variables and provides access through methods.

---

## Abstraction

Each class performs a specific responsibility.

Examples

Theater

- Seat Management

BookingManager

- Booking Operations

Main

- User Interaction

---

## Modularity

The project is divided into multiple classes, making the code easier to maintain and understand.

---

# 8. Project Structure

```
MovieTicketBookingSystem
│
├── docs
│   ├── FlowDiagram.png
│   └── ProjectDocumentation.md
│
├── output
│   └── SampleOutput.txt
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

# 9. Description of Classes

## Main.java

Responsibilities

- Displays menu
- Reads user input
- Controls application execution
- Calls required methods

---

## Theater.java

Responsibilities

- Creates theater seating
- Displays seats
- Books seats
- Cancels seats
- Validates seat availability

---

## Booking.java

Stores booking information.

Attributes

- Customer Name
- Seat Number

---

## BookingManager.java

Responsibilities

- Add booking
- Remove booking
- Search booking
- Display all bookings

Uses HashMap for efficient searching.

---

# 10. Algorithm

Step 1

Start the application.

Step 2

Initialize Theater object.

Step 3

Initialize BookingManager object.

Step 4

Display the main menu.

Step 5

Read user choice.

Step 6

If Display Seats

Display all seats.

Step 7

If Book Ticket

Read customer details.

Check seat availability.

Book seat.

Store booking in HashMap.

Step 8

If Cancel Ticket

Search booking.

Cancel seat.

Remove booking.

Step 9

If Search Booking

Search customer in HashMap.

Display booking.

Step 10

If View All Bookings

Display every booking.

Step 11

Repeat until Exit.

---

# 11. Flow of Execution

```
Start

↓

Display Menu

↓

Display Seats

↓

Book Ticket

↓

Cancel Ticket

↓

Search Booking

↓

View All Bookings

↓

Exit
```

---

# 12. Sample Output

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

Enter your choice:
```

Booking Example

```
Enter Customer Name

Rajesh

Enter Row

B

Enter Column

3

Ticket Booked Successfully.
```

Seat Layout

```
      1 2 3 4 5

A     A A A A A
B     A A B A A
C     A A A A A
D     A A A A A
E     A A A A A
```

---

# 13. Advantages

- Easy to understand
- Fast booking search
- Prevents duplicate booking
- Modular design
- Simple console interface
- Demonstrates Java collections

---

# 14. Limitations

- Console-based application
- No database
- Single theater
- Single show
- No payment gateway

---

# 15. Future Enhancements

- Multiple Movies
- Multiple Screens
- Online Payment
- User Login
- Admin Panel
- Database Integration
- Spring Boot REST API
- React Frontend
- Seat Categories
- Booking ID Generation

---

# 16. Learning Outcomes

- Java Programming
- Object-Oriented Programming
- 2D Array
- HashMap
- Low-Level Design
- Git
- GitHub
- Console Application Development

---

# 17. Conclusion

The Movie Ticket Booking System successfully demonstrates the implementation of Object-Oriented Programming concepts using Java. The project efficiently manages theater seating through a 2D Array and stores booking information using HashMap. It provides a modular and maintainable structure suitable for learning Java backend development and Low-Level Design concepts.

---

# Author

**Rajesh Kumar R**

Electrical and Electronics Engineering

GitHub

https://github.com/rajeshkumarr0930-png