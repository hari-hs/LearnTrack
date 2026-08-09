# Design Notes

## Why ArrayList instead of an array

A Java array is fixed size at creation — growing it means allocating a new array and
copying every element across by hand. The number of students, courses, and enrollments
isn't known ahead of time, so `ArrayList` is the right fit: it resizes itself
internally, and gives `add()`, `remove()`, `size()`, and iteration for free.

```java
public Student save(Student student) {
    students.add(student);
    return student;
}
```

The trade-off: `ArrayList` has no key, so `findById` is a linear scan rather than O(1).
A `HashMap<Integer, Student>` would fix that, but the brief asks for `ArrayList`, and
at console-app scale the scan is effectively instant either way.

## Where static members are used, and why

`IdGenerator` keeps one counter per entity as a `static` field, because there must be
exactly one id sequence per entity type for the whole running app — an instance field
would let every new `IdGenerator` restart its own sequence and collide:

```java
private static int studentIdCounter = AppConstants.STUDENT_ID_START;
public static int getNextStudentId() {
    return studentIdCounter++;
}
```

`AppConstants`, `MenuOptions`, and `InputValidator` follow the same pattern: none of
them hold per-instance state, so their members are `static` and each has a private
constructor to stop a useless `new AppConstants()`.

## Where inheritance is used, and what it gained

`Student extends Person`, which holds the fields every person needs (`id`,
`firstName`, `lastName`, `email`). `Student`'s constructor delegates that
initialization with `super(...)` instead of repeating it:

```java
public Student(int id, String firstName, String lastName, String email, String batch) {
    super(id, firstName, lastName, email);
    this.batch = InputValidator.isBlank(batch) ? AppConstants.DEFAULT_BATCH : batch;
    this.active = true;
}
```

`Person` defines a default `getDisplayName()`; `Student` overrides it, building on the
parent's version rather than duplicating it:

```java
@Override
public String getDisplayName() {
    return super.getDisplayName() + " (Student, batch " + batch + ")";
}
```

## Why the entity / repository / service / UI layering

Each layer has one job: `entity/` holds data only, `repository/` is the only place
that knows storage is an `ArrayList`, `service/` holds every business rule (so a rule
like "no duplicate active enrollment" lives in exactly one place), and `Main` only
reads input and prints output — it never decides anything itself.

## Why checked exceptions instead of returning null

`EntityNotFoundException` and `InvalidInputException` extend `Exception`, not
`RuntimeException`. If a lookup method returned `null` on failure, every caller would
have to remember to check for it — nothing enforces that. A checked exception makes the
missing-record case part of the method's signature, so it can't be silently ignored:

```java
public Student findStudentById(int id) throws EntityNotFoundException {
    Student student = studentRepository.findById(id);
    if (student == null) {
        throw new EntityNotFoundException("Student", id);
    }
    return student;
}
```

`Main` then must either declare `throws` or catch it — the failure path is visible at
the call site instead of hiding in a comment:

```java
try {
    Student student = studentService.findStudentById(id);
    System.out.println(">> " + student);
} catch (EntityNotFoundException e) {
    System.out.println("!! " + e.getMessage());
}
```