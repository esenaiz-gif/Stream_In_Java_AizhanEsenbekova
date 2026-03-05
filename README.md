# Java Streams Tasks

## Overview

This project demonstrates the use of **Java Stream API** to perform common operations on collections such as filtering, mapping, sorting, grouping, and calculating statistics.

The program contains **11 tasks**, each showing a different Stream operation using lists of numbers, strings, and custom `Student` objects.

---

## Technologies Used

* Java
* Java Stream API
* Collections Framework (`List`, `ArrayList`, `Map`)
* `Collectors`

---

## Tasks Description

### Task 1 – Filter Even Numbers

Filters a list of integers and returns only **even numbers** using `.filter()`.

### Task 2 – Convert Names to Uppercase

Transforms a list of names into **uppercase** using `.map()`.

### Task 3 – Names Starting With "A"

Filters names that **start with the letter "A"** and counts how many such names exist.

### Task 4 – Sort Numbers in Descending Order

Sorts a list of integers in **reverse (descending) order** using `.sorted()` and `Comparator.reverseOrder()`.

### Task 5 – Find Maximum and Minimum Values

Finds the **maximum and minimum values** in a list using `.max()` and `.min()`.

### Task 6 – Remove Duplicate Values

Uses `.distinct()` to remove duplicate numbers from a list.

### Task 7 – Combine Strings

Joins a list of names into **one comma-separated string** using `Collectors.joining()`.

### Task 8 – Group Students by Group

Groups `Student` objects by their **group name** using `Collectors.groupingBy()`.

### Task 9 – Calculate Average GPA

Calculates the **average GPA** of all students using `Collectors.averagingDouble()`.

### Task 10 – Top 3 Students With GPA > 3.5

Filters students with **GPA greater than 3.5** and selects the **first three** results.

### Task 11 – Count Students With GPA > 3.5

Counts how many students have a **GPA above 3.5**.

---

## Student Class

The program uses a `Student` class with the following attributes:

* `name`
* `group`
* `gpa`

The class also includes getter methods:

* `getName()`
* `getGroup()`
* `getGpa()`

---

## Example Output

The program prints results for each task in the console, such as:

* Even numbers from a list
* Uppercase names
* Students grouped by academic group
* Average GPA
* Number of high-performing students

---

## Purpose

The goal of this project is to practice and understand:

* Functional programming in Java
* Stream operations (`filter`, `map`, `sorted`, `distinct`)
* Collectors (`toList`, `joining`, `groupingBy`, `averagingDouble`)
* Working with collections and custom objects

---

## Author

Aizhan Esenbekova
