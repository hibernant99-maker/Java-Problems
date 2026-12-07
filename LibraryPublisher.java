public class LibraryPublisher {
    public int id;
    public String Name;
    public String Adress;
    public int PhoneNo;

    public LibraryPublisher(int id, String Name, String Adress, int PhoneNo) {
        this.id = id;
        this.Name = Name;
        this.Adress = Adress;
        this.PhoneNo = PhoneNo;
    }

    public void AddPub() {
        System.out.println("Publisher added: " + this.Name);
    }

    public void ModifyPub() {
        System.out.println("Publisher modified: " + this.Name);
    }

    public void DeletePub() {
        System.out.println("Publisher deleted: " + this.Name);
    }

    public void OrderStatus() {
        System.out.println("Checking order status with publisher: " + this.Name);
    }

    public static void main(String[] args) {
        LibraryPublisher publisher = new LibraryPublisher(50, "TechPress", "Dhaka", 1711000000);
        publisher.AddPub();
        publisher.ModifyPub();
        publisher.OrderStatus();
        publisher.DeletePub();
    }
}