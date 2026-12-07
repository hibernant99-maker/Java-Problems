public class CompanyContractEmployee extends CompanyEmployee {
    public String projectName;
    public double contractAmount;

    public CompanyContractEmployee(String name, int id, String department, String projectName, double contractAmount) {
        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculatePay() {
        return this.contractAmount;
    }

    public static void main(String[] args) {
        CompanyContractEmployee emp = new CompanyContractEmployee("Nadia", 103, "Consulting", "Portal Redesign", 60000.0);
        System.out.println(emp.name + " Pay: " + emp.calculatePay());
    }
}