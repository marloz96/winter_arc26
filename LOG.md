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
