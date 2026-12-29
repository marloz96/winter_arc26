Day 1 - How Java runs + types under the hood:
----------------------------------------------
  - Learning mainly syntax and how Java takes your code and compiles it into byte code so that it can be read on any computer

  - Types are boxes of fixed size, such as int, double, char, boolean
    - int can only hold whole numbers (ex. - 4, 26, 209080, - 38)
    - doubles can hold decimal numbers (ex. 3.14, 6.7, -12304)
    - char hold single letters (ex. -  'a', 'p', '4' (value of '4' is 52 based of ASCII))
    - booleans hold true or false values
  
  - Like cups of water. Put to much into the cup and it'll overflow,
      - same goes for a type
          - ex. int biggest value is ≤ 2,147,483,647
          - any more and it roles back to the most negative number it can hold, in this case being -2,147,483,648 (0 counts as a positive so +1)

  - Casting is also a general purpose conversion of one type to another, like double to int
   
  - MISTAKES TO LEARN FROM (LESSON):
    - 'a' makes a char, "a" makes a string
      - every char has a number value to it (ASCII) so it can be added (ex. 'a' + 1 = 98 or (char)('a' + 1) = 'b'
    - javac: javac translates my code into bytecode (a .class file)
    - java: java starts the JVM (Java Virtual Machine) which reads the bytecode and runs it
    - Every computer has its own JVM, which is how the same .class file runs anywhere

  - MISTAKES TO LEARN FROM (CODING):
    - Turn on auto save. Without auto save, changes made in the editor exist only in the editor
      - Without saving, your java compiler will either compile an older version or it will compile an empty file with no errors
    - don't forget your semicolon ;
    - Understanding -- public static void main(String[] args)
        - public: used so the JVM can see your code
        - static: it can run without building an object first
        - void: it gives nothing back when it finishes
        - main: the exact name the JVM looks for
        - String[] args: a spot for extra info typed after java Types in the terminal
--------------------------------------------------------
Day 2: Methods
--------------------------------------------------------

Picture: A method is a vending machine: parameters go in, the return value comes out.

Built: isPrime, gcf, lcm

Learned

println is for my eyes; return is for my code.
Java passes a photocopy of the value, so changing an int parameter doesn't change my variable.
Checks that must always run go before the loop (guard, loop, exit).
< doesn't include the end value.

Broke / why / fix

isPrime(1) returned true. The check was inside a loop that never ran. Moved it before the loop.
"Cannot find symbol" style scope bug: smaller was declared inside the if braces. Declared it outside.
Type mismatch: used i = 1 as a loop condition. The condition has to be true or false: i >= 1.
lcm(100000, 100000) printed 14100 because a * b overflowed. Divide before multiplying: a / common * b.


--------------------------------------------------------
Day 3: Call stack and recursion 
--------------------------------------------------------

Picture: Every method call is a sticky note on a stack. The top note finishes first.

Built: recursive factorial and sumDigits; stepped through factorial in the debugger

Learned

Calls stack up going down; answers come back going up.
Every recursive method needs a base case, and each call has to move toward it.
Each call gets its own n.

Broke / why / fix

main was outside the class. Every method has to be inside one. Moved the closing brace.
Removed the base case and got infinite recursion (stack overflow). Put it back.

--------------------------------------------------------
Day 4: Arrays
--------------------------------------------------------

Picture: An array is a train with a fixed number of cars, numbered from 0. My variable is a slip saying which track the train is on.

Built: biggest, reverse

Learned

Valid indexes are 0 to length - 1. Going past that crashes.
b = a copies the slip, not the train. new builds another train.
b[0] = 5 changes cargo; b = new int[]{...} changes the slip.
Swap with a spare: save, overwrite, restore.
Reversing only needs length / 2 swaps; the right car is length - 1 - i.
void does the job and hands nothing back.

Broke / why / fix

Thought reading past the end returns nothing. It throws ArrayIndexOutOfBoundsException.
Couldn't print reverse(...) because it's void. Call it first, then print with System.out.println(java.util.Arrays.toString(some array));

- Binary search halves a sorted array each look using two fences, `low` and `high`: O(log n), while linear search is O(n).
