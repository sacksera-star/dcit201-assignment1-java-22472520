# DCIT 201 Assignment 1: OOP in Java

- Name: Agumbillah Ted Sacksera
- Student ID: 22472520
- Repository: https://github.com/sacksera-star/dcit201-assignment1-java-22472520

Requires JDK 17 or later.

## Question 1: Encapsulation

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Deposit 10000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Ama breaks daily limit: false
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Change PIN: true
Old PIN after change: false
Caught: Phone number must be 10 digits starting with 0.
Caught: PIN must be exactly 4 digits.
Ama Mensah transactions: 3
Kofi Boateng transactions: 1
Ama Mensah (024****567): GHS 9200.00
Kofi Boateng (020****543): GHS 300.00
```

### Explanation

There is no `setBalance()` because the balance must only change through `deposit()`, `withdraw()` and `transfer()`, which check the rules. There is no `getPin()` because the PIN is secret: the class only compares it.

If `balance` were public, any code could set it to any value, including a negative one, skipping the PIN, the daily limit and the transaction count.

## Question 2: Inheritance

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Explanation

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Overriding `getRegistrationNumber()` in `Taxi` gives:

```
Taxi.java:12: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
1 error
```

The method is `final` in `Vehicle`, so no subclass may override it. The compiler rejects the code before it can run.

## Question 3: Polymorphism

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Ama Mensah | Salaried | GHS 4000.00
H001 | Kofi Boateng | Hourly | GHS 3500.00
C001 | Esi Owusu | Commission | GHS 2750.00
I001 | Yaw Asante | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Bonus (10%): GHS 400.00
Bonus (15%): GHS 600.00
Ama Mensah is on a fixed amount.
Kofi Boateng worked 170.0 hours.
Esi Owusu sold GHS 15000.00.
Yaw Asante is on a fixed amount.
```

### Explanation

Compile-time polymorphism is the two `calculateBonus` methods (overloading): the compiler chooses one by the arguments. Run-time polymorphism is the overriding of `calculatePay()` and `getRole()`.

The array type is `Employee[]`, but each element still refers to an object of its real class. Java picks the overridden method from the object at run time, so `toString()` shows the correct role and pay.

## Question 4: Abstraction

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lab moved to Friday. (GHS 0.05)
Email to student@st.ug.edu.gh: Your DCIT 201 results are read... (GHS 0.00)
Push to tok_abc12345: Lecture starts soon. (GHS 0.00)
FAILED: invalid SMS recipient 12345
SMS to 0209876543: Reminder: submit your work. Re... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
```

### Explanation

Writing `new Notification("a", "b")` in `main` gives:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract: some of its methods have no body, so Java cannot create an object of it.

`Notification` is an abstract class because all channels share fields, a constructor, getters and `send()`. `Schedulable` is an interface because it is only an ability that some channels have. SMS and email implement it, push does not, and a class can extend only one class but implement interfaces too.

## AI use statement

Claude (AI) wrote and tested the code and wrote the README explanations from the assignment sheet.
