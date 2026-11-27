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

## Lesson 1.1 Part A & B: Predictions and Observations

**My Prediction:**
I predicted it would print my name, my age, and then the new age after reassignment. 

**Actual Output:**
Prosper
Age: 34
Next year: 35
I am now 35
In a few years, I will be 40

**My Observation (Corrected):**
My prediction was correct! I also noticed that running `java Example` gave an error. The reason was that VS Code automatically added the line `package lesson03;` to my file. Because of this, Java named the class `lesson03.Example`, so it failed when I typed `java Example`. I deleted the package line, recompiled, and now it runs perfectly.

## Lesson 1.1 Part C: Breaking Code and Errors

**Error 1: `int age = "34";`**
*   **Where:** Line 6.
*   **What:** `incompatible types: String cannot be converted to int`
*   **Rule:** An `int` variable can only hold whole numbers without quotes. Double quotes `" "` make it a String.
*   **Fix:** I removed the quotes so it was `int age = 34;`.

**Error 2: `String class = "Prosper";`**
*   **Where:** Line 5.
*   **What:** The first error is `not a statement` (line 5). 
*   **Rule:** **Read the first error first**. Other errors are often just consequences of the first one. Fix the first one, then compile again.
*   **Fix:** `class` is a keyword in Java. I renamed the variable to `firstName` so it is no longer a keyword.

## Lesson 1.1 Written Questions

**1. What is a variable?**
A variable is a named box in the computer's memory that stores one value.

**2. What is the difference between int and String?**
An `int` stores whole numbers (without quotes), while a `String` stores text (inside double quotes).

**3. Write 2 naming rules for variables.**
1. You must use letters, numbers, and underscores, and it must start with a letter.
2. You cannot use a Java keyword (like `class` or `public`) as a variable name.

## Lesson 1.2 Part A: Prediction
**My Prediction:**
I predict it will print the price (12.35), the stock status (true), the new price (99.9), and the new stock status (false).
**Actual Output:**
Price: 12.35
In stock: true
Price: 99.9
In stock: false
*Observation:* The output matched. Java prints 99.9, not 99.90, because it drops the trailing zero.

## Lesson 1.2 Part B: Choosing the Type
*   **25:** `int`. Reason: It is a whole number without a decimal point.
*   **3.14:** `double`. Reason: It has a decimal point.
*   **"Kyangwali":** `String`. Reason: It is text inside double quotes.
*   **false:** `boolean`. Reason: It is a true/false value written without quotes.
*   **100.50:** `double`. Reason: It is a decimal number.

## Lesson 1.2 Part C: Breaking Code and Errors

**Error 1: `int quantity = 2.5;`**
*   **Where:** Line 13.
*   **What:** `incompatible types: possible lossy conversion from double to int`
*   **Rule:** An `int` cannot hold decimals. Java refuses to cut off the `.5` because you would lose data.
*   **Fix:** Change `int` to `double`.

**Error 2: `boolean isOpen = "true";`**
*   **Where:** Line 14.
*   **What:** `incompatible types: String cannot be converted to boolean`
*   **Rule:** `boolean` values are `true` or `false` without quotes. Quotes make it a `String`.
*   **Fix:** Remove the quotes so it is `boolean isOpen = true;`.

**Error 3: `double price = 19,99;`**
*   **Where:** Line 15.
*   **What:** <identifier> expected.
*   **Rule:** In Java, you must use a **dot** for decimals, not a comma.
*   **Fix:** Change the comma to a dot: `double price = 19.99;`.

## Lesson 1.2 Written Questions

**1. What is a double, and when do we use it instead of int?**
A `double` is a data type that stores decimal numbers (like 19.99). We use it instead of `int` when our data has a fractional part, like money or measurements.

**2. What values can a boolean have?**
A boolean can only have two values: `true` or `false` (written in lowercase, without quotes).

**3. Why can an int not hold 2.5?**
Because an `int` is designed only for whole numbers. If Java tried to put 2.5 into an `int`, it would have to drop the `.5`, losing data (which is called a lossy conversion).

## Lesson 1.3 Part A: Prediction & Output

**My Prediction:**
I predict it will print: 
Each gets: 3
Left over: 2
Average: 15.0
Sum: 23
Sum: 5

**Actual Output:**
(It matched exactly).

## Lesson 1.3 Part B: Predictions and Results

1. **`10 + 2 * 3`**
   *   **Prediction:** 16 (Reason: `*` happens before `+`, so 2*3=6, then 10+6=16).
   *   **Result:** 16.
2. **`(10 + 2) * 3`**
   *   **Prediction:** 36 (Reason: Parentheses first, so 12 * 3 = 36).
   *   **Result:** 36.
3. **`9 / 2`**
   *   **Prediction:** 4 (Reason: Both are `int`, so the decimal is cut off).
   *   **Result:** 4.
4. **`9 % 2`**
   *   **Prediction:** 1 (Reason: 2 goes into 9 four times, remainder is 1).
   *   **Result:** 1.
5. **`9 / 2.0`**
   *   **Prediction:** 4.5 (Reason: 2.0 is a `double`, so the result becomes a `double`).
   *   **Result:** 4.5.

## Lesson 1.3 Part C: Breaking Code

**Error 1: `int result = 9 / 2.0;`**
*   **Where:** Line 12.
*   **What:** `incompatible types: possible lossy conversion from double to int`
*   **Rule:** `9 / 2.0` produces a `double` (4.5). You cannot store a `double` inside an `int` because you would lose the `.5`.
*   **Fix:** Change `int result` to `double result`.

**Error 2: `System.out.println(5 / 0);`**
*   **Where:** Calc.java:13.
*   **What:** `Exception in thread "main" java.lang.ArithmeticException: / by zero`
*   **Rule:** This is a **Runtime error**. You cannot divide a number by zero in mathematics, so Java crashes while the program is running. I noticed it printed the first 5 lines, then crashed at line 13.
*   **Fix:** Make sure the denominator is never zero.

## Lesson 1.3 Challenge: Logic Error
When I first ran `Receipt.java`, the change was `-23.0`. This was a **logic error** because the program compiled and ran perfectly, but the math was backwards. I found it by reading the output with my own brain and realizing a customer cannot have negative change. I fixed it by changing the formula to `payment - total`.