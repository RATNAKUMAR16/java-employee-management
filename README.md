# Java Employee Management

An in-memory employee directory with unique IDs and department filtering.

## Objective
Practice Java records, maps, streams, and validation.

## Technologies Used
Java 17+ standard library.

## Requirements
JDK 17+.

## Working Principle
Employees require nonblank IDs, names, departments, and finite nonnegative salary values. IDs are unique; no data is persisted.

## Implementation
`src/EmployeeDirectory.java` provides directory operations; tests verify uniqueness and department queries.

## Execution Instructions
`javac -d out src/*.java tests/SmokeTest.java && java -ea -cp out SmokeTest`.

## Circuit Diagram
Not applicable: software application.

## Results and Output
Example employee entries are synthetic and not real employment records.

## Applications
Learning Java records, data validation, and collection queries.

## Future Improvements
Add file persistence, sorting, and access control.
