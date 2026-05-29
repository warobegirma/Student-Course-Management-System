# Student Course Management System

## Project Overview

The Student Course Management System is a console-based Java application developed as a Minimum Viable Product (MVP) to demonstrate the core principles of Object-Oriented Programming (OOP).

This project simulates a simple university enrollment system where different types of students can enroll in courses and their information can be managed through a centralized enrollment system.

The application was designed using the OOP concepts covered in:

* V1.0: Introduction to OOP in Java
* V2.0: Core OOP Concepts in Java
* V3.0: Java Inheritance
* V4.0: Java Polymorphism

---

# Features

* Create and manage student objects
* Support different student types
* Enroll students into courses
* Display student information
* Scholarship student support
* Runtime polymorphism using superclass references
* Method overloading and method overriding

---

# Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Java ArrayList Collection

---

# Project Structure

```text
Main.java
```

The entire application is implemented inside a single Java file using multiple classes.

Classes included:

* Main
* Person
* Student
* RegularStudent
* ScholarshipStudent
* EnrollmentSystem

---

# OOP Concepts Demonstrated

## 1. Classes and Objects (V1.0 & V2.0)

The project defines multiple classes to represent real-world entities.

Examples:

* Person
* Student
* EnrollmentSystem

Objects are created inside the `main()` method:

```java
RegularStudent student1 = new RegularStudent(...);
ScholarshipStudent student2 = new ScholarshipStudent(...);
```

---

## 2. Encapsulation (V1.0 & V2.0)

Encapsulation is implemented using:

* private instance variables
* public getters and setters
* data validation

Example:

```java
private String name;
private int age;
```

Getter and Setter Example:

```java
public String getName()

public void setAge(int age)
```

Validation Example:

```java
if(age > 0)
```

---

## 3. Inheritance (V3.0)

Inheritance is implemented using the `extends` keyword.

Class hierarchy:

```text
Person
   ↓
Student
   ↓
RegularStudent
ScholarshipStudent
```

Examples:

```java
class Student extends Person
```

```java
class ScholarshipStudent extends Student
```

This demonstrates code reuse and the “is-a” relationship.

---

## 4. Polymorphism (V4.0)

### Method Overloading (Compile-Time Polymorphism)

The `enrollCourse()` method is overloaded:

```java
enrollCourse(String courseName)
```

```java
enrollCourse(String courseName, int duration)
```

---

### Method Overriding (Runtime Polymorphism)

The `displayInfo()` method is overridden in subclasses:

```java
@Override
public void displayInfo()
```

Implemented in:

* RegularStudent
* ScholarshipStudent

---

### Superclass References

The application stores subclass objects using superclass references:

```java
ArrayList<Student> students
```

Example:

```java
students.add(student1);
students.add(student2);
```

This allows dynamic method dispatch during runtime.

---

# How to Compile

Open terminal or command prompt inside the project folder and run:

```bash
javac Main.java
```

---

# How to Run

After compiling, run:

```bash
java Main
```

---

# Sample Output

```text
John enrolled in Java Programming
Sara enrolled in Artificial Intelligence for 6 months

=== Regular Student ===
Name: John
Age: 20
Student ID: 101
Course: Java Programming
----------------------

=== Scholarship Student ===
Name: Sara
Age: 22
Student ID: 102
Course: Artificial Intelligence
Scholarship Amount: $5000.0
----------------------
```

---

# Learning Outcomes

This project demonstrates:

* Java class creation
* Object instantiation
* Encapsulation
* Inheritance
* Method overloading
* Method overriding
* Runtime polymorphism
* Collection handling using ArrayList

---

# Conclusion

The Student Course Management System successfully demonstrates the fundamental Object-Oriented Programming concepts required for the MVP project assignment. The project follows standard Java coding practices and provides a clear example of how OOP principles can be applied in a real-world styled application.
