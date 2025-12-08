DeadlineGuardian

DeadlineGuardian is a simple Java-based deadline reminder application that helps users create, manage, search, and track their tasks efficiently. This project is designed for academic purposes and demonstrates key Java OOP concepts such as inheritance, interfaces, encapsulation, recursion, and binary search.

⭐ Features

Add new tasks with title, description, and due date

View all tasks in a clean, organized list

Search tasks using Binary Search through the Searchable interface

View deadlines through a simple calendar-style page

Recursion included for calculations such as days remaining

Clean and modular Java code across multiple classes

Console-based interactive menu

🧱 Project Structure DeadlineGuardian/ │── MainMenu.java │── TaskManagerPage.java │── CalendarPage.java │── InputPage.java │── AppPage.java │── Deadline.java │── Searchable.java │── README.md

📌 Class Overview

MainMenu.java

Entry point of the program

Handles main navigation and menu display

TaskManagerPage.java

Add, delete, view, and manage tasks

Stores tasks in an ArrayList

CalendarPage.java

Displays deadlines by date

Helps users quickly see upcoming tasks

InputPage.java

Handles user input and basic validation

AppPage.java

Superclass for different pages (inheritance)

Deadline.java

Model class for tasks

Contains recursion for calculating days left

Searchable.java

Interface enabling binary search functionality

🧠 Concepts Implemented

This project fully covers important Java concepts:

Inheritance (AppPage → all page classes)

Interfaces (Searchable)

Encapsulation (private fields, getters, setters)

Recursion (e.g., days-left calculation)

Binary Search (search tasks efficiently)

ArrayList and modular design

Menu-driven program
