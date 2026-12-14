# How to compile and run

You need a free JDK 17 or newer. Check it in a terminal:

    javac -version
    java -version

Open a terminal in this folder, then:

    javac book.java book_app.java
    java BookApp

As supplied, the program prints a reminder and an unfinished summary line.

## Why are the file names lowercase?
Java requires a public class to live in a file with exactly the same name, such as Book.java for public class Book.
The classes in this pack have no public keyword, so lowercase file names compile without problems.
Renaming book.java to Book.java and adding public to the class is optional practice.

If javac reports "cannot find symbol" for one of the classes, you compiled only one file: list every .java file in the command, or use javac *.java

Submit your .java files, not the generated .class files.
Do not put passwords, tokens or API keys in any code you share.
