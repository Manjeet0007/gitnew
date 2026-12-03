# Banking Management System — Core Java Starter

This is the starting project for Module 1 (Java Fundamentals). It intentionally begins as a small Core Java Maven application. We will add packages and features gradually as each Java concept is taught.

## Requirements
- JDK 21 (Amazon Corretto 21 recommended)
- IntelliJ IDEA
- Maven (IntelliJ can use its bundled Maven)

## Open in IntelliJ IDEA
1. Extract this ZIP.
2. Open IntelliJ IDEA → File → Open.
3. Select the extracted `banking-management-system` folder.
4. Trust the project if prompted and allow IntelliJ to load Maven.
5. Set Project SDK to JDK 21: File → Project Structure → Project → SDK.
6. Set Maven JDK to 21: Settings/Preferences → Build Tools → Maven.
7. Open `src/main/java/com/bank/Main.java`.
8. Click the green Run icon next to `main`.

## Verify from the IntelliJ Terminal
```bash
java -version
javac -version
mvn -version
mvn clean compile
```
The first three commands should report Java 21, and Maven should report that it is using Java 21. The build should finish with `BUILD SUCCESS`.

## Run directly with javac
From the project root:
```bash
mkdir -p out
javac -d out src/main/java/com/bank/Main.java
java -cp out com.bank.Main
```

## Expected output
```text
================================
       WELCOME TO ABC BANK
================================
Application: Banking Management System
Developer: Manjeet
Technology: Java 21
Build Tool: Maven
Application Status: Running
================================
```

## Learning plan
We will add `model`, `service`, `repository`, `exception`, `util`, and test classes only when the relevant Java concepts are introduced. This keeps the project understandable instead of giving you unexplained code upfront.
