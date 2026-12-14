/**
 * A fictional book used for practice.
 * This class has no "public" keyword, so it may live in book.java (see how-to-build.md).
 */
class Book {
    private String title;
    private String author;
    private int pages;

    Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    String getTitle() {
        return title;
    }

    String getAuthor() {
        return author;
    }

    int getPages() {
        return pages;
    }

    /** Returns text such as: The Quiet Harbour by A. Sample (240 pages) */
    String summary() {
        return title + " by " + author + " (" + pages + " pages)";
    }
}
