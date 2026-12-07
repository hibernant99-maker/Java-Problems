public class CompanyEmployee {
    public String name;
    public int id;
    public String department;

    public CompanyEmployee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    public double calculatePay() {
        return 0.0;
    }

    public static void main(String[] args) {
        CompanyEmployee emp = new CompanyEmployee("General", 100, "Operations");
        System.out.println(emp.name + " Pay: " + emp.calculatePay());
    }
}