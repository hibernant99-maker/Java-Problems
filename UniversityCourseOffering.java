import java.util.Date;

public class UniversityCourseOffering {
    public long StudentID;
    public long InstructorID;
    public long CourseID;
    public Date Time;
    public int SectionNo;
    public int RoomId;
    public int Year;
    public String Semester;

    public UniversityCourseOffering(long StudentID, long InstructorID, long CourseID, Date Time, int SectionNo, int RoomId, int Year, String Semester) {
        this.StudentID = StudentID;
        this.InstructorID = InstructorID;
        this.CourseID = CourseID;
        this.Time = Time;
        this.SectionNo = SectionNo;
        this.RoomId = RoomId;
        this.Year = Year;
        this.Semester = Semester;
    }

    public void displayInfo() {
        System.out.println("StudentID: " + this.StudentID + " | InstructorID: " + this.InstructorID + " | CourseID: " + this.CourseID + " | Time: " + this.Time + " | SectionNo: " + this.SectionNo + " | RoomId: " + this.RoomId + " | Year: " + this.Year + " | Semester: " + this.Semester);
    }

    public static void main(String[] args) {
        UniversityCourseOffering offering = new UniversityCourseOffering(2024001001L, 1001L, 301L, new Date(), 1, 204, 2026, "SP");
        offering.displayInfo();
    }
}