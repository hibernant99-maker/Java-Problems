public class UniversityInstructor {
    public long ID;
    public String Name;
    public String Department;
    public String Title;

    public UniversityInstructor(long ID, String Name, String Department, String Title) {
        this.ID = ID;
        this.Name = Name;
        this.Department = Department;
        this.Title = Title;
    }

    public void displayInfo() {
        System.out.println("ID: " + this.ID + " | Name: " + this.Name + " | Department: " + this.Department + " | Title: " + this.Title);
    }

    public static void main(String[] args) {
        UniversityInstructor instructor = new UniversityInstructor(1001L, "Dr. Rahman", "SWE", "Professor");
        instructor.displayInfo();
    }
}