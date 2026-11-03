package employee;

public class Employee {

    private int employeeId;
    private String employeeName;
    private String department;

    public Employee(int employeeId, String employeeName, String department){
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }
    public Employee(){};

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double calculatePay(){
        return 0.0;
    }

    public void displayInfo(){
        System.out.println("=============== Employee Details ==================");
        System.out.println("Employee id: "+ this.employeeId);
        System.out.println("Employee Name: "+ this.employeeName);
        System.out.println("Employee department: "+ this.department);
        System.out.println("Employee Pay: "+ this.calculatePay());
        System.out.println("====================================================");
    }
}
