# Phase 0 Setup Notes

## 1. JDK vs JVM
The JVM (Java Virtual Machine) is the engine that actually runs the Java code. The JDK (Java Development Kit) is the toolbox we install on our computer that contains the JVM plus the tools needed to write and compile code (like `javac`). 

## 2. What does `javac` do?
`javac` is the Java compiler. It takes the human-readable `.java` file we write and translates it into a `.class` file (bytecode) that the JVM can understand and run.

## 3. Why companies use Java
Companies love Java because it is very stable, secure, and runs on any machine (Write Once, Run Anywhere). It also has a massive ecosystem of libraries and a huge community, making it great for building large enterprise applications.

## Written Questions

**What are the two steps to run a Java program?**
First, you compile the `.java` file using `javac` to create a `.class` file. Second, you run the `.class` file using the `java` command.

**What is bytecode?**
Bytecode is the middle language (the `.class` file) created by `javac`. It is not human-readable text, and it is not machine code either. It is the special code that the JVM reads and translates.

**Why must the file name match the class name?**
The file name must match the class name because Java uses the file name like a label on a box to find the public class inside. If the file is named `hello.java` but the public class inside is `Hello`, Java cannot find it. The tools require the public class to be defined in its own matching file.

## Correction for Part A (`java Hello.java`)
I was wrong before. `java Hello` runs the compiled `.class` file. But `java Hello.java` is a special "source mode" where Java compiles the code in memory and runs it without creating a `.class` file.

## Error 1: Capital Println
*   **Where:** Line 3, Column 20.
*   **What:** `The method Println(String) is undefined for the type PrintStream`
*   **Rule:** Java is case-sensitive, so `println` must be all lowercase.
*   **Fix:** Change `Println` to `println`.

## Error 2: File named hello.java
*   **Where:** Line 1 (The public class Hello line).
*   **What:** `The public type Hello must be defined in its own file`
*   **Rule:** The name of the public class must match the file name exactly.
*   **Fix:** Rename the file from `hello.java` to `Hello.java`.

## Lesson 0.3 Challenge
**How many lines will print, and why?**
3 lines will print because I have exactly 3 active `System.out.println` statements. The 4th line is ignored by Java because it has `//` in front of it.