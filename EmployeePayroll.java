
public class EmployeePayroll {
    public static void main(String[] args) {
        Employee e1 = new Employee("John", "HR", 50000.0);                  // Full-time
        Employee e2 = new Employee("Alice", "Finance", 200.0, 20);          // Part-time
        Employee e3 = new Employee("Bob", "IT", 60000.0, true);             // Contract

        e1.generatePaySlip(5000.0);       
        e2.generatePaySlip();             
        e3.generatePaySlip();             

        Employee.displayTotalEmployees();
    }
}

class Employee {
    private String empId;
    private String empName;
    private String department;
    private double baseSalary;
    private String empType;
    private static int totalEmployees = 0;

    public Employee(String empName, String department, double baseSalary) {
        this.empId = "EMP" + (++totalEmployees);
        this.empName = empName;
        this.department = department;
        this.baseSalary = baseSalary;
        this.empType = "Full-Time";
    }

    public Employee(String empName, String department, double hourlyRate, int hours) {
        this.empId = "EMP" + (++totalEmployees);
        this.empName = empName;
        this.department = department;
        this.baseSalary = hourlyRate * hours;
        this.empType = "Part-Time";
    }

    public Employee(String empName, String department, double contractAmount, boolean isContract) {
        this.empId = "EMP" + (++totalEmployees);
        this.empName = empName;
        this.department = department;
        this.baseSalary = contractAmount;
        this.empType = "Contract";
    }

    public double calculateSalary(double bonus) {
        if (empType.equals("Full-Time")) {
            return baseSalary + bonus;
        }
        return baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public double calculateTax(double salary) {
        if (empType.equals("Full-Time")) return salary * 0.2;
        else if (empType.equals("Part-Time")) return salary * 0.1;
        else return salary * 0.15;
    }

    public void generatePaySlip(double bonus) {
        double salary = calculateSalary(bonus);
        double tax = calculateTax(salary);
        System.out.println("Pay Slip for " + empName + " (" + empType + ")");
        System.out.println("Salary: " + salary);
        System.out.println("Tax: " + tax);
        System.out.println("Net Salary: " + (salary - tax));
        System.out.println("----------------------------");
    }

    public void generatePaySlip() {
        double salary = calculateSalary();
        double tax = calculateTax(salary);
        System.out.println("Pay Slip for " + empName + " (" + empType + ")");
        System.out.println("Salary: " + salary);
        System.out.println("Tax: " + tax);
        System.out.println("Net Salary: " + (salary - tax));
        System.out.println("----------------------------");
    }

    public static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }
}
