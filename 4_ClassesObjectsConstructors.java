/*
===========================================================
CLASSES + OBJECTS + CONSTRUCTORS + THIS KEYWORD
===========================================================


// ========================================================
// NOTES
// ========================================================


// ========================================================
// 1. CLASS
// ========================================================

// A class is a blueprint/template for creating objects.

// A class contains:
// 1. Data -> variables/fields
// 2. Behaviour -> methods

// SYNTAX:
//
// class ClassName {
//     // variables
//     // methods
// }


// Example:

class Student {

    String name;
    int age;

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}


// ========================================================
// 2. OBJECT
// ========================================================

// An object is an instance of a class.

// Syntax:
//
// ClassName objectName = new ClassName();


// Example:
//
// Student s1 = new Student();


// Here:
// Student -> class
// s1      -> reference variable
// new     -> creates object
// Student() -> constructor call


// Multiple objects can be created from the same class.

//
// Student s1 = new Student();
// Student s2 = new Student();


// Each object has its own instance variables.


// ========================================================
// 3. INSTANCE VARIABLES
// ========================================================

// Variables declared inside a class but outside methods
// are called instance variables.

// Each object gets its own copy.

// Example:

class Car {

    String color;
    int speed;
}


// Objects:
//
// Car c1 = new Car();
// Car c2 = new Car();
//
// c1.color = "Red";
// c2.color = "Blue";
//
// Both objects have separate color values.


// ========================================================
// 4. CREATING AND ACCESSING OBJECTS
// ========================================================

class Student2 {

    String name;
    int marks;

    void display() {
        System.out.println(name);
        System.out.println(marks);
    }
}

// main:
//
// Student2 s = new Student2();
//
// s.name = "Rahul";
// s.marks = 90;
//
// s.display();


// ========================================================
// 5. CONSTRUCTOR
// ========================================================

// A constructor is a special member of a class used to
// initialize objects.

// IMPORTANT PROPERTIES:
//
// 1. Constructor name must be same as class name.
// 2. Constructor has NO return type.
// 3. Constructor is called automatically when object is created.
// 4. Constructors initialize object data.
// 5. A class can have multiple constructors.


class Student3 {

    String name;
    int age;

    Student3() {
        name = "Unknown";
        age = 0;
    }
}


// Creating object:
//
// Student3 s = new Student3();
//
// Constructor automatically executes.


// ========================================================
// 6. DEFAULT CONSTRUCTOR
// ========================================================

// If you do NOT write any constructor,
// Java provides a default constructor automatically.

// Example:

class Demo {

    int x;
}


// Java provides something conceptually like:
//
// Demo() {
//     super();
// }


// Therefore:
//
// Demo d = new Demo();


// IMPORTANT:
// If you write ANY constructor yourself,
// Java does NOT automatically provide the no-argument
// default constructor.


// ========================================================
// 7. PARAMETERIZED CONSTRUCTOR
// ========================================================

// Constructor that accepts parameters.

class Student4 {

    String name;
    int marks;

    Student4(String name, int marks) {

        this.name = name;
        this.marks = marks;
    }
}


// Creating object:
//
// Student4 s = new Student4("Aman", 90);


// ========================================================
// 8. this KEYWORD
// ========================================================

// this refers to the CURRENT OBJECT.

// Most commonly used when parameter names and
// instance variable names are the same.

class Student5 {

    String name;
    int age;

    Student5(String name, int age) {

        this.name = name;
        this.age = age;
    }
}


// Here:
//
// this.name -> instance variable
// name      -> constructor parameter
//
// this.age  -> instance variable
// age       -> constructor parameter


// Without this:
//
// Student5(String name, int age) {
//     name = name;
//     age = age;
// }
//
// This does NOT correctly assign values to instance variables.


// ========================================================
// 9. this WITH METHODS
// ========================================================

// this can also be used to refer to the current object's
// instance variables or methods.

class Person {

    String name;

    void display() {
        System.out.println(this.name);
    }
}


// ========================================================
// 10. this() CONSTRUCTOR CALL
// ========================================================

// this() is used to call another constructor
// of the SAME CLASS.

// Example:

class Student6 {

    String name;
    int age;

    Student6() {
        this("Unknown", 0);
    }

    Student6(String name, int age) {
        this.name = name;
        this.age = age;
    }
}


// IMPORTANT:
// this() must be the FIRST statement inside a constructor.


// ========================================================
// 11. CONSTRUCTOR OVERLOADING
// ========================================================

// Multiple constructors with different parameter lists.

class Employee {

    String name;
    int salary;

    Employee() {
        name = "Unknown";
        salary = 0;
    }

    Employee(String name) {
        this.name = name;
        salary = 0;
    }

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}


// All three constructors have the same name,
// but different parameters.


// ========================================================
// 12. CLASS + OBJECT + CONSTRUCTOR COMPLETE EXAMPLE
// ========================================================

class Student7 {

    String name;
    int rollNo;
    double marks;

    // Parameterized constructor
    Student7(String name, int rollNo, double marks) {

        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}


// main:
//
// Student7 s1 = new Student7("Aman", 101, 85.5);
// Student7 s2 = new Student7("Riya", 102, 92.0);
//
// s1.display();
// s2.display();


// ========================================================
// 13. OBJECTS HAVE SEPARATE DATA
// ========================================================

class Car2 {

    String color;
    int speed;

    Car2(String color, int speed) {

        this.color = color;
        this.speed = speed;
    }

    void display() {

        System.out.println(color + " " + speed);
    }
}


// main:
//
// Car2 c1 = new Car2("Red", 100);
// Car2 c2 = new Car2("Blue", 150);
//
// c1.display();
// c2.display();
//
// Output:
// Red 100
// Blue 150


// ========================================================
// 14. OBJECT AS METHOD PARAMETER
// ========================================================

// An object can be passed to a method.

class Box {

    int length;

    Box(int length) {
        this.length = length;
    }
}


static void printBox(Box b) {

    System.out.println(b.length);
}


// main:
//
// Box b1 = new Box(20);
// printBox(b1);


// ========================================================
// 15. RETURNING AN OBJECT FROM METHOD
// ========================================================

static Box createBox() {

    return new Box(50);
}


// main:
//
// Box b = createBox();
// System.out.println(b.length);


// ========================================================
// 16. NULL REFERENCE
// ========================================================

// A reference variable can contain null.

// Example:
//
// Student s = null;


// No object is associated with s.

// Calling:
//
// s.display();
//
// causes:
//
// NullPointerException


// ========================================================
// 17. STATIC VS INSTANCE
// ========================================================

// Instance variable:
// Each object has its own copy.

// Static variable:
// One shared copy belongs to the class.

class Counter {

    int instanceCount = 0;
    static int staticCount = 0;

    Counter() {

        instanceCount++;
        staticCount++;
    }
}


// If three objects are created:
//
// Counter c1 = new Counter();
// Counter c2 = new Counter();
// Counter c3 = new Counter();
//
// Each object has:
// instanceCount = 1
//
// Shared staticCount:
// staticCount = 3


// ========================================================
// QUESTIONS
// ========================================================


// Q1. Create a class Student with name and age.
// Create an object and display the values.
//
// SOLUTION:

class StudentQ1 {

    String name;
    int age;

    void display() {

        System.out.println(name);
        System.out.println(age);
    }
}


// main:
//
// StudentQ1 s = new StudentQ1();
// s.name = "Aman";
// s.age = 20;
// s.display();


// ========================================================
// Q2. Create a Student class with a constructor that
// initializes name and marks.
//
// SOLUTION:

class StudentQ2 {

    String name;
    int marks;

    StudentQ2(String name, int marks) {

        this.name = name;
        this.marks = marks;
    }

    void display() {

        System.out.println(name);
        System.out.println(marks);
    }
}


// ========================================================
// Q3. Create a parameterized constructor for Employee
// containing name and salary.
//
// SOLUTION:

class EmployeeQ3 {

    String name;
    double salary;

    EmployeeQ3(String name, double salary) {

        this.name = name;
        this.salary = salary;
    }
}


// ========================================================
// Q4. Demonstrate constructor overloading.
//
// SOLUTION:

class StudentQ4 {

    String name;
    int age;

    StudentQ4() {
        name = "Unknown";
        age = 0;
    }

    StudentQ4(String name) {
        this.name = name;
        age = 0;
    }

    StudentQ4(String name, int age) {
        this.name = name;
        this.age = age;
    }
}


// ========================================================
// Q5. Use this keyword to distinguish instance variables
// from constructor parameters.
//
// SOLUTION:

class PersonQ5 {

    String name;
    int age;

    PersonQ5(String name, int age) {

        this.name = name;
        this.age = age;
    }
}


// ========================================================
// Q6. Use this() to call another constructor.
//
// SOLUTION:

class StudentQ6 {

    String name;
    int age;

    StudentQ6() {

        this("Unknown", 0);
    }

    StudentQ6(String name, int age) {

        this.name = name;
        this.age = age;
    }
}


// ========================================================
// Q7. Create a BankAccount class with account number,
// holder name and balance. Initialize using constructor.
//
// SOLUTION:

class BankAccount {

    String accountNumber;
    String holderName;
    double balance;

    BankAccount(String accountNumber,
                String holderName,
                double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void display() {

        System.out.println("Account: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.println("Balance: " + balance);
    }
}


// ========================================================
// Q8. Create a Rectangle class with length and breadth.
// Use a constructor and calculate area.
//
// SOLUTION:

class Rectangle {

    int length;
    int breadth;

    Rectangle(int length, int breadth) {

        this.length = length;
        this.breadth = breadth;
    }

    int area() {

        return length * breadth;
    }
}


// ========================================================
// Q9. Create a Car class with brand, model and price.
// Initialize using a constructor and display details.
//
// SOLUTION:

class CarQ9 {

    String brand;
    String model;
    double price;

    CarQ9(String brand, String model, double price) {

        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    void display() {

        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
}


// ========================================================
// Q10. What is the output?

class TestQ10 {

    int x;

    TestQ10(int x) {

        this.x = x;
    }
}

// main:
//
// TestQ10 t = new TestQ10(50);
// System.out.println(t.x);
//
// ANSWER:
// 50


// ========================================================
// Q11. What is the output?

class TestQ11 {

    int x = 10;

    void display() {

        int x = 20;

        System.out.println(x);
        System.out.println(this.x);
    }
}

// main:
//
// TestQ11 t = new TestQ11();
// t.display();
//
// ANSWER:
//
// 20
// 10
//
// REASON:
// x -> local variable
// this.x -> instance variable


// ========================================================
// Q12. Create a class Student that stores 5 marks in an
// array and calculates the average.
//
// SOLUTION:

class StudentQ12 {

    String name;
    int[] marks;

    StudentQ12(String name, int[] marks) {

        this.name = name;
        this.marks = marks;
    }

    double average() {

        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }

        return (double) sum / marks.length;
    }
}


// ========================================================
// Q13. Create a class Circle with radius and a method
// to calculate area.
//
// SOLUTION:

class Circle {

    double radius;

    Circle(double radius) {

        this.radius = radius;
    }

    double area() {

        return Math.PI * radius * radius;
    }
}


// ========================================================
// Q14. Create a class Book with a default constructor
// and a parameterized constructor.
//
// SOLUTION:

class Book {

    String title;
    double price;

    Book() {

        title = "Unknown";
        price = 0;
    }

    Book(String title, double price) {

        this.title = title;
        this.price = price;
    }
}


// ========================================================
// Q15. Create a class Product and use this keyword
// inside a method to display its details.
//
// SOLUTION:

class Product {

    String name;
    double price;

    Product(String name, double price) {

        this.name = name;
        this.price = price;
    }

    void display() {

        System.out.println(this.name);
        System.out.println(this.price);
    }
}


// ========================================================
// IMPORTANT EXAM POINTS
// ========================================================

// 1. Class = blueprint/template.
// 2. Object = instance of a class.
// 3. Object is created using new.
// 4. Instance variables belong to objects.
// 5. Each object has its own instance data.
// 6. Constructor initializes an object.
// 7. Constructor name = class name.
// 8. Constructor has NO return type.
// 9. Constructor is automatically called when object is created.
// 10. Constructors can be overloaded.
// 11. If no constructor is written, Java provides a default
//     no-argument constructor.
// 12. If you write a constructor, the compiler does not
//     automatically provide that default constructor.
// 13. this refers to the current object.
// 14. this.variable refers to the current object's variable.
// 15. this() calls another constructor of the same class.
// 16. this() must be the FIRST statement in a constructor.
// 17. this and this() are different:
//         this  -> current object
//         this() -> calls another constructor
// 18. == between object references checks whether they refer
//     to the same object.
// 19. null means a reference does not currently refer to an object.
// 20. Accessing a member through a null reference causes
//     NullPointerException.


// ========================================================
// 🔥 MOST IMPORTANT FOR EXAM
// ========================================================

/*

CLASS
    ↓
Blueprint

OBJECT
    ↓
Instance of class
    ↓
ClassName obj = new ClassName();

CONSTRUCTOR
    ↓
Initializes object
    ↓
Same name as class
    ↓
No return type
    ↓
Called automatically

THIS
    ↓
Refers to current object

this.name = name;
     ↑       ↑
 instance   parameter


this()
    ↓
Calls another constructor
of the SAME CLASS
    ↓
Must be FIRST statement


CONSTRUCTOR TYPES
    ↓
Default / No-argument
Parameterized
Overloaded


VERY COMMON EXAM QUESTION:

class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

Student s = new Student("Aman", 20);


name -> parameter
age  -> parameter

this.name -> object's instance variable
this.age  -> object's instance variable

===========================================================
*/