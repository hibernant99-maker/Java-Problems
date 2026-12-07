public class LibraryBook {
    private String title;
    private String author;

    public LibraryBook(String title) {
        this.title = title;
    }

    public LibraryBook(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public void displayInfo() {
        System.out.println("Title: " + this.title + " | Author: " + this.author);
    }

    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook("Clean Code");
        LibraryBook book2 = new LibraryBook("The Pragmatic Programmer", "Andrew Hunt");

        book1.displayInfo();
        book2.displayInfo();
    }
}