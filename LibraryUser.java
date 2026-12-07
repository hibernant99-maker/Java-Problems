import java.util.Date;

public class LibraryUser {
    public int UserID;
    public String UserName;
    public String UserAddress;
    public int PhoneNo;

    public LibraryUser(int UserID, String UserName, String UserAddress, int PhoneNo) {
        this.UserID = UserID;
        this.UserName = UserName;
        this.UserAddress = UserAddress;
        this.PhoneNo = PhoneNo;
    }

    public void ReturnBooks() {
        System.out.println("User " + this.UserName + " returned books.");
    }

    public int PayFine(Date Dt) {
        System.out.println("User " + this.UserName + " paying fine on " + Dt);
        return 0;
    }

    public void AddNewUser() {
        System.out.println("New user added: " + this.UserName);
    }

    public void DeleteUser() {
        System.out.println("User deleted: " + this.UserName);
    }

    public void UpdateDetails() {
        System.out.println("User details updated for: " + this.UserName);
    }

    public void BookPurchase() {
        System.out.println("User " + this.UserName + " purchased a book.");
    }

    public static void main(String[] args) {
        LibraryUser user = new LibraryUser(201, "Nadia", "Sylhet", 1811000000);
        user.AddNewUser();
        user.BookPurchase();
        user.ReturnBooks();
        user.PayFine(new Date());
        user.UpdateDetails();
        user.DeleteUser();
    }
}