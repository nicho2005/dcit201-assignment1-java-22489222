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

[### Q1 — WalletTest
```
=== Valid deposit ===
Deposit 1200: true

=== Invalid deposit (0 or less) ===
Deposit -50: false
Deposit 0: false

=== Withdrawal with wrong PIN ===
Withdraw 100 with wrong PIN: false

=== Successful withdrawal ===
Withdraw 200 with correct PIN: true

=== Transfer between wallets ===
Transfer 300 from Ama to Kofi: true

=== Withdrawal larger than balance ===
Withdraw 5000 from Ama (balance 700.0): false

=== Withdrawal that breaks daily limit ===
Withdraw 4600 from Ama: false

=== PIN change ===
Change PIN with wrong old PIN: false
Change PIN with invalid new PIN: false
Change PIN correctly: true
Withdraw with new PIN: true

=== Invalid phone number caught ===
Caught: Phone number must be 10 digits starting with 0

=== Final wallets ===
Ama Mensah (024****567): GHS 600.00
Kofi Boateng (055****543): GHS 300.00
Ama transactions: 4
Kofi transactions: 1
```]

Question 2: Inheritance

The program creates different types of vehicles and displays their details and fares for a 20 km journey.

Output:

[### Q2 — VehicleTest
```
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
Fare for 20 km: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 45.60

Reg: GR-9012-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GR-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 82.50
```]

Question 3: Polymorphism

The program tests different employee types, their salaries, bonuses and payroll calculations.

Output:

[### Q3 — PayrollTest
```
=== Staff ===
E001 | Ama Mensah | Salaried | GHS 4000.00
E002 | Kofi Boateng | Hourly | GHS 4750.00
E003 | Yaw Asante | Commission | GHS 4500.00
E004 | Esi Owusu | Intern | GHS 1200.00

Total payroll: GHS 14450.00

Bonus for Kofi Boateng (default 10%): GHS 475.00
Bonus for Kofi Boateng (15%): GHS 712.50

=== Descriptions ===
Ama Mensah is on a fixed amount.
Kofi Boateng worked 180.0 hours.
Yaw Asante sold GHS 50000.00.
Esi Owusu is on a fixed amount.
```]

Question 4: Abstraction

The program tests SMS, email and push notifications, including recipient validation, notification costs and scheduling.

Output:

[### Q4 — NotificationTest
```
=== Sending all ===
[SMS] to 0241234567: Your results are ready. Please ... | Cost: GHS 0.05
[Email] to ama@ug.edu.gh: Welcome to DCIT 201. | Cost: GHS 0.00
[Push] to tok_abcdef123456: New notice posted. | Cost: GHS 0.00
FAILED: invalid recipient for Email (not-an-email)
[SMS] to 0559876543: This is a very long SMS message ... | Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

=== Scheduling all ===
SMS to 0241234567 scheduled for 2026-12-01 09:00
Email to ama@ug.edu.gh scheduled for 2026-12-01 09:00
SMS to 0559876543 scheduled for 2026-12-01 09:00
```]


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

[NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                        ^
1 error]

Notification is an abstract class because it provides common properties and methods for all notification types while leaving some methods for subclasses to implement.

Schedulable is an interface because it defines a behaviour that different notification classes can implement. SMS and email notifications can support scheduling without requiring every notification type to do so.


5. Use of AI

AI tools were used to explain programming concepts and help understand error messages during the assignment. The implementation and testing of the programs were carried out by the student.



6. Conclusion

This assignment helped me understand and apply the four main principles of Object-Oriented Programming in Java: encapsulation, inheritance, polymorphism and abstraction. It also improved my understanding of classes, objects, constructors, method overriding and method overloading.