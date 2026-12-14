# Assignment 1: Object-Oriented Student Management System

**Author:** YESIBOLI 
**Group:** BDA-2602

---

## A. Project Overview
This project implements an Object-Oriented Student Management System in Java. The primary goal is to demonstrate fundamental OOP concepts including encapsulation, data hiding, constructors, object composition, and array manipulation. The system manages individual student academic records (GPA, credits, honors status) and organizes students into a course structure to compute course-wide statistics such as average GPA and maximum earned credits.

## B. Class Descriptions

### 1. `Student` Class
- **Private Fields:** `name` (String), `id` (String), `major` (String), `gpa` (double), and `credits` (int). All fields are declared `private` to enforce encapsulation.
- **Constructor:** `Student(String name, String id, String major)` initializes the student's basic profile while setting default `gpa` to `0.0` and `credits` to `0`.
- **Methods:** Provides full getters and setters with input validation (e.g., GPA must be between `0.0` and `4.0`, credits cannot be negative), `addCredits(int c)`, `updateGPA(double newGPA)`, `isHonors()` (returns `true` if `gpa >= 3.5`), and a formatted `toString()` method.

### 2. `Course` Class
- **Private Fields:** `courseName` (String), `instructor` (String), and `students` (`Student[]` array).
- **Composition Relationship:** `Course` has a **has-a** (composition) relationship with `Student`, as each course object contains and manages an array of `Student` objects.
- **Methods:** Includes `addStudent(Student s, int index)` with array bounds checking, `courseAverageGPA()` to calculate the mean GPA of enrolled students, `highestCreditStudent()` to identify the student with the most credits, and `toString()` for course summary output.

### 3. `Main` Class
- Serves as the driver program that instantiates five `Student` objects, updates their GPAs and credits, enrolls them into a `Course` instance, and executes static utility methods (`getTopStudent`, `countHonors`, and `totalCredits`) on the student array.

## C. Instructions to Compile and Run

1. Open a terminal and navigate to the `src` directory:
   ```bash
   cd src