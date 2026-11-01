Java Programming Practice
This repository contains Java programs developed as part of academic practicals and programming practice. It covers core Java concepts, object-oriented programming, packages, inheritance, interfaces, exception handling, file handling, GUI development, event handling, and legacy applets.

📚 Topics Covered
1. Date, Time and Command-Line Arguments
• Display the system date and time in various formats using java.util.Date and java.text.SimpleDateFormat.
• Implement a MyNumber class to check whether a number is negative, positive, zero, odd, or even.
• Use command-line arguments to pass values to Java programs.
• Add Javadoc comments and generate HTML documentation.
2. Arrays of Objects and Packages
• Student Class: Create Student objects using default and parameterized constructors.
• Object Counting: Count the number of Student objects using static members and methods.
• Student Sorting: Accept student details and sort an array of students by percentage.
• Series Package: Generate prime numbers, Fibonacci series, and squares of numbers.
• SY and TY Marks Packages: Create packages SY and TY, calculate the combined computer marks, determine the grade, and display student results.
3. Inheritance and Interfaces
• Employee and Manager: Calculate total salary, including bonus, and display the manager with the highest total salary.
• Shape: Use an abstract class and method overriding to calculate the area and volume of spheres, cones, cylinders, and boxes.
• Vehicle: Implement Vehicle, LightMotorVehicle, and HeavyMotorVehicle classes.
• Staff: Use an abstract Staff class with FullTimeStaff and PartTimeStaff subclasses.
• Credit Card Interface: Implement CreditCardInterface, SilverCardCustomer, and GoldCardCustomer with credit limits, payments, transactions, and limit-increase restrictions.
4. Exception Handling
• CricketPlayer: Calculate batting averages, handle exceptions, and sort players by average.
• SavingAccount: Implement deposits, withdrawals, balance checking, minimum-balance restrictions, and a custom InsufficientFundsException.
• MyDate: Validate dates and throw a custom InvalidDateException for invalid dates.
5. I/O and File Handling
• File and Directory Operations: Check whether a command-line path refers to a file or directory, display file information, list directory contents, and optionally delete .txt files.
• Phone Directory: Search for phone numbers and add name-number pairs using a menu-driven program and phone.txt.
• Item Management: Use item.dat and RandomAccessFile to search for items, find the costliest item, display all items, and calculate the total cost.
6. GUI Designing, Event Handling and Applets
• TextField GUI: Create a graphical interface and modify text in a text field.
• User Details Form: Accept the user's name, class, and hobbies using GUI components and layout managers.
• Event Handling Applet: Display mouse and keyboard events using MouseListener, KeyListener, MouseEvent, KeyEvent, and repaint().
• Arithmetic Calculator: Implement a simple calculator with appropriate input validation.
• Integer Operations: Generate 50 random two-digit integers, save them to numbers.txt, search, sort, and compute results through a GUI.
• User Registration Form: Validate password strength, confirm-password matching, and a CAPTCHA based on the sum of two random two-digit numbers.

🛠️ Technologies Used
• Programming Language: Java
• Core Concepts: OOP, classes, objects, inheritance, polymorphism, abstraction, and interfaces
• Collections and Data Structures: Arrays and arrays of objects
• Exception Handling: Built-in and user-defined exceptions
• File Handling: Java I/O, File, and RandomAccessFile
• GUI: Java AWT and Swing
• Documentation: Javadoc
• Version Control: Git and GitHub

⚙️ Requirements
• JDK installed on your system.
• A Java-compatible editor or IDE, such as Visual Studio Code, IntelliJ IDEA, or Eclipse.
• A terminal or command prompt.

⚠️ Compatibility Note
Some programs use older Java technologies:
• java.util.Date and SimpleDateFormat are available in modern Java, although newer date/time APIs are generally preferred for new applications.
• Java Applets are deprecated and unsupported in modern browsers. The applet program may require an older JDK or a compatible educational environment.

📁 Repository Structure

1. Arrays of Objects and Packages
• SY:
           1.SYMarks.java
• Series: 
           1.fibonacci.java
           2.prime.java
           3.square.java
• TY:
           1.TYMarks.java
• Student.java
• Student2.java
• series.java
• sytypackage.java

2. Exception Handling
• CricketPlayers.java
• InvalidDateException.java
• SavingAccount1.java

3. GUI Designing, Event Handling and Applets
• FontGUI.java
• NumberOperationsGUI.java
• RegistrationFormGUI.java
• SimpleCalculatorGUI.java
• StudentGUI.java
• mousepositionGUI.java

4. I/O and File Handling
• FileDirectory.java
• Item1.java
• PhoneBook.java
• phone.txt

5. Inheritance and Interfaces
• CreditCard.java
• Employee.java
• Shape1.java
• staff.java
• vehicle1.java

6. Simple Programs
• Assignvalue.java
• Hello_World.java
• Mynumber.java
• display_system_datetime.java

🎯 Learning Objectives
The purpose of this repository is to practise:
• Java syntax and command-line arguments.
• Classes, constructors, static members, and arrays of objects.
• Packages, inheritance, abstract classes, interfaces, and method overriding.
• Exception handling and custom exceptions.
• File operations and random-access files.
• GUI development, event handling, and input validation.
• Generating documentation with Javadoc.