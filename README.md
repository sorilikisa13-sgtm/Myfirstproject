Smart Dining Reservation System
Project Overview

The Smart Dining Reservation System is a Java GUI-based application developed using Java Swing. The system provides a simple digital platform that allows students to reserve meals and dining tables electronically instead of using manual reservation methods.

Students can enter their ID, name, select a preferred meal, choose a dining table, and submit their reservation. All reservation information is immediately displayed in a tabular format, making it easy to manage and monitor dining requests.

Objectives
Digitize the food ordering and reservation process for students.
Reduce manual paperwork in dining services.
Provide a user-friendly graphical interface.
Display reservation records in an organized table format.
Improve efficiency in managing student meal reservations.
Features
Student Information Entry

Students can enter:

Student ID
Student Name
Meal Selection

Students can choose from available meals:
Example food
Pizza
Burger
Pasta
Salad
Sandwich
Table Reservation

Students can reserve available dining tables:
Exampes table

Table 1
Table 2
Table 3
Table 4
Table 5
Reservation Management
Stores reservation details.
Displays reservations in a JTable.
Automatically clears input fields after successful reservation.
Input Validation

The system checks whether:

Student ID is entered.
Student Name is entered.

If any field is empty, a warning message is displayed.

Technologies Used
Java
Java Swing (GUI Development)
JTable
DefaultTableModel
Event Handling (ActionListener)
User Interface Components
Component	Purpose
JTextField	Enter Student ID and Name
JComboBox	Select Meal and Table
JButton	Submit Reservation
JTable	Display Reservation Records
JOptionPane	Show Validation Messages
JScrollPane	Display Scrollable Table
How the System Works
Launch the application.
Enter Student ID.
Enter Student Name.
Select a meal from the dropdown menu.
Select a dining table.
Click the Reserve button.
The reservation is added to the reservation table.
Input fields are cleared for the next reservation.
Sample Output
Student ID	Student Name	Meal	Table
1234	John	Pizza	Table 1
5678	Sarah	Pasta	Table 3
