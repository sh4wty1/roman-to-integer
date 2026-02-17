# Roman to Integer (Java)

A simple Java program that converts a Roman numeral into its integer value.

This project was created to practice loops, conditionals, and string processing.

---

## Requirements

- Java JDK installed
- Terminal / Command Prompt

Check installation:

java -version  
javac -version

---

## How to Compile

Open the terminal in the project folder and run:

javac RomanToInteger.java

This will generate:

RomanToInteger.class

---

## How to Run

Run the program:

java RomanToInteger

Default output:

1994

---

## Passing a Roman numeral via terminal

You can pass a Roman numeral as an argument:

java RomanToInteger IX

Output:

9

If no argument is provided, the program uses a default example.

---

## How the Program Works

The algorithm scans the Roman numeral from left to right.

For each character:

• If a smaller value appears before a larger one → subtraction is applied  
• Otherwise → the value is added normally  

---

## Roman Numerals

Symbol → Value

I → 1  
V → 5  
X → 10  
L → 50  
C → 100  
D → 500  
M → 1000  

### Special subtraction rules

IV → 4  
IX → 9  
XL → 40  
XC → 90  
CD → 400  
CM → 900  

---

## Example

Input:

MCMXCIV

Step-by-step:

M  = 1000  
CM = 900  
XC = 90  
IV = 4  

Result:

1994

---

## Code Logic Overview

1. Loop through the string.
2. Compare the current symbol with the next.
3. Handle subtraction cases.
4. Add values to the total.
5. Return the final integer.

Time Complexity: O(n)  
Space Complexity: O(1)

---

## Example Inputs

III → 3  
IX → 9  
LVIII → 58  
MCMXCIV → 1994  

---

## What this project helps you practice

• string traversal  
• conditional logic  
• algorithmic thinking  
• handling edge cases  

---

Made for learning and practice.
