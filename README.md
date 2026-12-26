UNIVERSITY OF GHANA

DEPARTMENT OF COMPUTER SCIENCE

DCIT 201 - PROGRAMMING I

ASSIGNMENT 1: OBJECT-ORIENTED PROGRAMMING PRINCIPLES IN JAVA

Student Name: Nicholas
Student ID: 22489222
Academic Year: 2026/2027


1. GitHub Repository

Repository Name: dcit201-assignment1-java-22489222

GitHub Link:
https://github.com/nicho2005/dcit201-assignment1-java-22489222

The repository contains the four questions completed for this assignment.



2. How to Run Each Question

Each question is stored in a separate folder. Open the terminal in the appropriate folder and use the commands below to compile and run the program.

Question 1: Encapsulation - Mobile Money Wallet

javac *.java
java WalletTest

Question 2: Inheritance - Transport Fares

javac *.java
java VehicleTest

Question 3: Polymorphism - Staff Payroll

javac *.java
java PayrollTest

Question 4: Abstraction - Student Notification Service

javac *.java
java NotificationTest



3. Program Outputs

Question 1: Encapsulation

The program tests wallet creation, deposits, withdrawals, transfers, PIN changes and invalid transactions.

Output:

[Paste the actual output from WalletTest here.]

Question 2: Inheritance

The program creates different types of vehicles and displays their details and fares for a 20 km journey.

Output:

[]

Question 3: Polymorphism

The program tests different employee types, their salaries, bonuses and payroll calculations.

Output:

[Paste the actual output from PayrollTest here.]

Question 4: Abstraction

The program tests SMS, email and push notifications, including recipient validation, notification costs and scheduling.

Output:

[]


4. Answers to the README Questions

Question 1: Encapsulation

The class does not have a setBalance() method because the balance should not be changed directly from outside the class. All changes must go through methods such as deposit(), withdraw() and transfer(), which check the rules before updating the balance.

There is no getPin() method because the PIN is private and should remain confidential. If the balance were public, other classes could change it without following the wallet rules. This could lead to incorrect balances and unauthorized transactions.

Question 2: Inheritance

Class Hierarchy:

              Vehicle
             /   |    \
        Trotro  Taxi  IntercityBus
                           |
                         VipBus

The getRegistrationNumber() method cannot be overridden in Taxi because it was declared final in the Vehicle class. Java does not allow a final method to be overridden by a subclass.

Compiler Error:

[]

Question 3: Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the calculateBonus() methods. They have the same name but different parameters.

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. Each subclass provides its own implementation of methods such as calculatePay() and getRole().

Although the array is declared as Employee[], Java executes the overridden method belonging to the actual object stored in the array. This allows each employee to display the correct role and calculate the correct pay.

Question 4: Abstraction

Trying to create an object directly from Notification produces a compiler error because Notification is an abstract class. Abstract classes cannot be instantiated directly.

Compiler Error:

[]

Notification is an abstract class because it provides common properties and methods for all notification types while leaving some methods for subclasses to implement.

Schedulable is an interface because it defines a behaviour that different notification classes can implement. SMS and email notifications can support scheduling without requiring every notification type to do so.


5. Use of AI

AI tools were used to explain programming concepts and help understand error messages during the assignment. The implementation and testing of the programs were carried out by the student.



6. Conclusion

This assignment helped me understand and apply the four main principles of Object-Oriented Programming in Java: encapsulation, inheritance, polymorphism and abstraction. It also improved my understanding of classes, objects, constructors, method overriding and method overloading.