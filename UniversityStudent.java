public class UniversityStudent {
    public long ID;
    public String Name;
    public String Program;

    public UniversityStudent(long ID, String Name, String Program) {
        this.ID = ID;
        this.Name = Name;
        this.Program = Program;
    }

    public void displayInfo() {
        System.out.println("ID: " + this.ID + " | Name: " + this.Name + " | Program: " + this.Program);
    }

    public static void main(String[] args) {
        UniversityStudent student = new UniversityStudent(2024001001L, "Arif", "SWE");
        student.displayInfo();
    }
}