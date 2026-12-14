# Milestone 2: My first Java class and objects

## How to compile and run
Requires JDK 17 or newer. From this folder:

    javac book.java book_app.java
    java BookApp

## What I changed
- book.java: added private fields title, author and pages. The constructor sets them, and each field has a getter. summary() now returns text like "The Quiet Harbour by A. Sample (240 pages)" without printing anything.
- book_app.java: stored the three books in a Book array. One for loop prints each summary, adds up the pages and counts the books with more than 300 pages. Both results are printed after the loop.

## Normal test
The three supplied books (240, 412 and 318 pages) give a total of 970 pages, with 2 books over 300 pages. The full output is in output.txt.

## Boundary test
I changed the third book from 318 to 300 pages and ran the program again. The count of books with more than 300 pages dropped from 2 to 1, because the check uses > 300, so a book with exactly 300 pages is not counted. I then changed the value back to 318.

## One decision I made
summary() only returns the text. Printing happens in main, so the Book class can be reused anywhere without forcing output to the console.

## One thing I learned
Making fields private means other classes can't change them directly. They can only read the values through getters, which keeps each Book's data safe and consistent.
