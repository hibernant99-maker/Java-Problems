public class UniversityCourse {
    public long ID;
    public String Syllabus;
    public String Title;
    public String Credits;
    public String Prerequisite;

    public UniversityCourse(long ID, String Syllabus, String Title, String Credits, String Prerequisite) {
        this.ID = ID;
        this.Syllabus = Syllabus;
        this.Title = Title;
        this.Credits = Credits;
        this.Prerequisite = Prerequisite;
    }

    public void displayInfo() {
        System.out.println("ID: " + this.ID + " | Title: " + this.Title + " | Credits: " + this.Credits + " | Prerequisite: " + this.Prerequisite + " | Syllabus: " + this.Syllabus);
    }

    public static void main(String[] args) {
        UniversityCourse course = new UniversityCourse(301L, "OOP, Classes, Inheritance, Polymorphism", "Object Oriented Programming", "3.0", "Programming Fundamentals");
        course.displayInfo();
    }
}