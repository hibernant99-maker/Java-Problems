public class LibraryLibrarian {
    public int id;
    public String Name;

    public LibraryLibrarian(int id, String Name) {
        this.id = id;
        this.Name = Name;
    }

    public void SearchBook(String name) {
        System.out.println("Librarian " + this.Name + " searching for book: " + name);
    }

    public boolean VerifyMember(int id) {
        return id > 0;
    }

    public void OrderBooks() {
        System.out.println("Librarian " + this.Name + " ordered books.");
    }

    public void SellBooks() {
        System.out.println("Librarian " + this.Name + " sold books.");
    }

    public static void main(String[] args) {
        LibraryLibrarian librarian = new LibraryLibrarian(1, "Karim");
        librarian.SearchBook("Java Programming");
        System.out.println("Member verified: " + librarian.VerifyMember(10));
        librarian.OrderBooks();
        librarian.SellBooks();
    }
}