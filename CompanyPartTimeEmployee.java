public class CompanyPartTimeEmployee extends CompanyEmployee {
    public double hourlyRate;
    public int hoursWorked;

    public CompanyPartTimeEmployee(String name, int id, String department, double hourlyRate, int hoursWorked) {
        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return this.hourlyRate * this.hoursWorked;
    }

    public static void main(String[] args) {
        CompanyPartTimeEmployee emp = new CompanyPartTimeEmployee("Karim", 102, "Support", 250.0, 40);
        System.out.println(emp.name + " Pay: " + emp.calculatePay());
    }
}