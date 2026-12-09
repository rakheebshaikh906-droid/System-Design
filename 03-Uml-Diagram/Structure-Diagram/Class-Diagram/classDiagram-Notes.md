
# 02. Class Diagram – LLD Notes

## 1. What is a Class Diagram?

A Class Diagram is a Structural UML Diagram that represents classes, their attributes, methods and relationships with other classes.

Simple Meaning:
It shows how classes are structured and connected to each other.

## 2. Structure of a Class Diagram

A class is represented by a rectangle divided into three sections:

1. Class Name
2. Attributes
3. Methods

Example:

+--------------------------------+
|            Student             |
+--------------------------------+
| - name: String                 |
| - rollNo: int                  |
| - marks: double                |
+--------------------------------+
| + displayDetails(): void       |
| + getMarks(): double           |
| + setMarks(double): void       |
+--------------------------------+

### A. Class Name

Represents the name of a class.

Examples:
- Student
- Car
- BankAccount

### B. Attributes

Attributes represent properties or variables of a class.

Example:

- name: String
- age: int
- salary: double

### C. Methods

Methods represent functions or behaviours of a class.

Example:

+ displayDetails(): void
+ getAge(): int
+ setAge(int): void

## 3. Visibility Symbols

| Symbol | Access Modifier | Meaning |
|---|---|---|
| + | public | Accessible from anywhere |
| - | private | Accessible within the same class |
| # | protected | Accessible within package and subclasses (Java rules apply) |
| ~ | default | Accessible within the same package |

## 4. Relationships / Connections in Class Diagram

There are five important relationships.

### A. Association

Definition:
Association represents a relationship between two classes.

Example:
Teacher teaches Students.

Teacher ---------------- Student
          teaches

- Both classes can exist independently.
- Represented using a solid line.

### B. Aggregation

Definition:
Aggregation represents a weak HAS-A relationship.

Example:
Department has Teachers.

Department ◇---------------- Teacher

- Teacher can exist independently of Department.
- Both objects have independent lifecycles.
- Hollow diamond is placed on the whole/owner side.

### C. Composition

Definition:
Composition represents a strong HAS-A relationship.

Example:
House contains Rooms.

House ◆---------------- Room

- The part's lifecycle depends on the whole in the modeled relationship.
- Filled diamond is placed on the whole/owner side.

### D. Inheritance (Generalization)

Definition:
Inheritance represents an IS-A relationship.

Example:
Car is a Vehicle.

Vehicle
   △
   |
  Car

- Child class inherits accessible members from parent class.
- Represented by a solid line with a hollow triangle.
- Triangle points towards the parent class.

### E. Dependency

Definition:
Dependency represents a relationship where one class temporarily uses another class.

Example:
OrderService uses PaymentService.

OrderService - - - - -> PaymentService

- One class depends on another class.
- Represented by a dashed arrow.
- Arrow points towards the class being used.

## 5. Relationship Comparison

| Relationship | Symbol | Meaning |
|---|---|---|
| Association | Solid line | Connected to |
| Aggregation | Hollow diamond | Weak HAS-A |
| Composition | Filled diamond | Strong HAS-A |
| Inheritance | Hollow triangle | IS-A |
| Dependency | Dashed arrow | Uses |

## 6. Multiplicity / Cardinality

Multiplicity tells how many objects can participate in a relationship.

| Symbol | Meaning |
|---|---|
| 1 | Exactly one |
| 0..1 | Zero or one |
| * or 0..* | Zero or many |
| 1..* | One or many |
| 2..5 | Between two and five |

Example:

One Department can have multiple Teachers.

Department 1 ---------------- 0..* Teacher

## 7. Important Interview Questions

Q1. What is a Class Diagram?
Ans. It represents classes, attributes, methods and relationships.

Q2. Is Class Diagram structural or behavioral?
Ans. Structural.

Q3. What are the three sections of a class?
Ans. Class Name, Attributes and Methods.

Q4. What is Association?
Ans. A relationship between two classes.

Q5. Difference between Aggregation and Composition?
Ans. Aggregation is a weak HAS-A relationship, while Composition is a strong HAS-A relationship.

Q6. What is Inheritance?
Ans. An IS-A relationship between parent and child classes.

Q7. What is Dependency?
Ans. When one class uses another class.

Q8. What is Multiplicity?
Ans. It defines how many objects can participate in a relationship.

## 8. Quick Revision

- Class Diagram = Classes + Attributes + Methods + Relationships.
- Association = Relationship.
- Aggregation = Weak HAS-A.
- Composition = Strong HAS-A.
- Inheritance = IS-A.
- Dependency = Uses.
- Multiplicity = Number of related objects.

## 9. Practice Question

Design a Class Diagram for a Library Management System.

Create these classes:

1. Library
2. Book
3. Member
4. Librarian
5. IssueRecord

Identify:
- Attributes of each class.
- Methods of each class.
- Relationships between classes.
- Multiplicity of relationships.
