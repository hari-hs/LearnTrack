# LearnTrack

A console-based Student & Course Management System written in Core Java.
It tracks students, courses and enrollments entirely in memory, using plain
`ArrayList`s, `for`/`for-each` loops, and no external libraries or frameworks.

## Features

**Student**
- Add a student (with or without an email), auto-generated id
- View all students
- Search a student by id
- Search students by batch
- Update a student (blank fields left unchanged)
- Deactivate a student (flag, never delete)
- View student names

**Course**
- Add a course (with or without a description), auto-generated id
- View all courses
- Search a course by id
- Activate / deactivate a course

**Enrollment**
- Enroll a student in a course (rejects inactive students, inactive courses,
  and duplicate active enrollments)
- View all enrollments for a given student
- View all enrollments
- Mark an enrollment completed
- Cancel an enrollment

## Class diagram

```mermaid
classDiagram
    class Person {
        -id
        -firstName
        -lastName
        -email
        +getDisplayName()
    }
    class Student {
        -batch
        -active
    }
    class Course {
        -durationInWeeks
        -status
    }
    class Enrollment {
        -studentId
        -courseId
        -status
    }
    class CourseStatus {
        <<enumeration>>
    }
    class EnrollmentStatus {
        <<enumeration>>
    }

    class StudentRepository
    class CourseRepository
    class EnrollmentRepository

    class StudentService
    class CourseService
    class EnrollmentService

    class Main

    Person <|-- Student : inherits

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService

    StudentService *-- StudentRepository
    CourseService *-- CourseRepository
    EnrollmentService *-- EnrollmentRepository
    EnrollmentService --> StudentService : validates via
    EnrollmentService --> CourseService : validates via

    StudentRepository o-- Student : stores
    CourseRepository o-- Course : stores
    EnrollmentRepository o-- Enrollment : stores

    Course ..> CourseStatus
    Enrollment ..> EnrollmentStatus
```

## Project structure

```
LearnTrack/
├── src/com/airtribe/learntrack/
│   ├── Main.java
│   ├── entity/
│   │   ├── Person.java
│   │   ├── Student.java
│   │   ├── Course.java
│   │   └── Enrollment.java
│   ├── repository/
│   │   ├── StudentRepository.java
│   │   ├── CourseRepository.java
│   │   └── EnrollmentRepository.java
│   ├── service/
│   │   ├── StudentService.java
│   │   ├── CourseService.java
│   │   └── EnrollmentService.java
│   ├── exception/
│   │   ├── EntityNotFoundException.java
│   │   └── InvalidInputException.java
│   ├── util/
│   │   ├── IdGenerator.java
│   │   └── InputValidator.java
│   ├── constants/
│   │   ├── AppConstants.java
│   │   └── MenuOptions.java
│   └── enums/
│       ├── EnrollmentStatus.java
│       └── CourseStatus.java
├── docs/
│   ├── Setup_Instructions.md
│   ├── JVM_Basics.md
│   └── Design_Notes.md
└── README.md
```

## How to compile and run

Run these from the project root (the folder containing `src/`).

### bash (macOS/Linux)

```bash
find src -name "*.java" | xargs javac -d out
java -cp out com.airtribe.learntrack.Main
```

### PowerShell (Windows)

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java -Path src).FullName
java -cp out com.airtribe.learntrack.Main
```

### VS Code

Install the Extension Pack for Java, open this folder, open `Main.java`, and click
**Run** above `public static void main(String[] args)`. Full details, plus a JDK
install walkthrough, are in [docs/Setup_Instructions.md](docs/Setup_Instructions.md).

## Sample console session

```
--------------------------------------------------
LearnTrack v1.0
--------------------------------------------------

=== Main Menu ===
1. Student Menu
2. Course Menu
3. Enrollment Menu
4. Exit
Enter your choice: 1

=== Student Menu ===
1. Add Student
2. View All Students
3. Search Student By Id
4. Search Students By Batch
5. Update Student
6. Deactivate Student
7. View Student Names
0. Back to Main Menu
Enter your choice: 2
1000   Ada Lovelace              B1              Active
1001   Grace Hopper              B1              Active
1002   Alan Turing               B2              Active

=== Student Menu ===
...
Enter your choice: 0

=== Main Menu ===
...
Enter your choice: 4
LearnTrack closed. Goodbye!
```

## Key design decisions

| Decision | Why | Details |
|---|---|---|
| `ArrayList` instead of arrays, with a linear-scan `findById` | Data grows at runtime with unknown size; the assignment calls for `ArrayList` specifically | [Design_Notes.md §1](docs/Design_Notes.md#1-why-arraylist-instead-of-an-array) |
| Static counters/constants in `IdGenerator`, `AppConstants`, `MenuOptions`, `InputValidator`, each with a private constructor | These classes hold one shared value/behavior for the whole app, not per-instance state | [Design_Notes.md §2](docs/Design_Notes.md#2-where-static-members-are-used-and-why) |
| `Person` → `Student` inheritance | Shares common fields once, and leaves room for future `Person` subclasses to reuse them | [Design_Notes.md §3](docs/Design_Notes.md#3-where-inheritance-is-used-and-what-it-gained) |
| entity / repository / service / UI layering | Each class has exactly one responsibility, so storage, rules and I/O never bleed into each other | [Design_Notes.md — layering](docs/Design_Notes.md#why-the-entity--repository--service--ui-layering) |
| Checked exceptions instead of returning `null` | Forces every caller to handle a missing/invalid case at compile time instead of risking a stray `NullPointerException` | [Design_Notes.md — exceptions](docs/Design_Notes.md#why-checked-exceptions-instead-of-returning-null) |

## Documentation

- [Setup Instructions](docs/Setup_Instructions.md) — installing the JDK, Hello World, compiling and running LearnTrack
- [JVM Basics](docs/JVM_Basics.md) — JDK/JRE/JVM, bytecode, write once run anywhere
- [Design Notes](docs/Design_Notes.md) — the reasoning behind this project's design
