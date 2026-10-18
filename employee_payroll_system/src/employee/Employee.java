package employee;

public class Employee {
    private int employeeId;
    private String employeeName;
    private String department;
    private double basicSalary;
    private int hoursWorked;
    private int overtimeHours;
    private double tax;
    private double netSalary;

    public Employee(int employeeId, String employeeName, String department, double basicSalary, int hourWorked){
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.basicSalary = basicSalary;
        this.hoursWorked = hourWorked;
    }

    // employee id
    public int getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    // employee name
    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    // department
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    // basic salary
    public double getBasicSalary() {
        return basicSalary;
    }
    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    // working hours
    public int getHoursWorked() {
        return hoursWorked;
    }
    public void setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    // overtime hours
    public int getOvertimeHours() {
        return overtimeHours;
    }
    public void setOvertimeHours(int overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    //tax
    public double getTax() {
        return tax;
    }
    public void setTax(double tax) {
        this.tax = tax;
    }

    // net salary
    public double getNetSalary() {
        return netSalary;
    }
    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    // displaying information an object
    public void displayInformation(){

        System.out.println("===================================");
        System.out.println("Employee Id: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department Name: " + department);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Overtime Hours: " + overtimeHours);
        System.out.println("Tax: " + tax);
        System.out.println("Net Salary: " + netSalary);
        System.out.println("===================================");
    }
}
