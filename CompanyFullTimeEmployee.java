public class CompanyFullTimeEmployee extends CompanyEmployee {
    public double fixedSalary;

    public CompanyFullTimeEmployee(String name, int id, String department, double fixedSalary) {
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    @Override
    public double calculatePay() {
        return this.fixedSalary;
    }

    public static void main(String[] args) {
        CompanyFullTimeEmployee emp = new CompanyFullTimeEmployee("Rahim", 101, "Engineering", 85000.0);
        System.out.println(emp.name + " Pay: " + emp.calculatePay());
    }
}