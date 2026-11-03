package fullTimeEmployee;

import employee.Employee;

public class FullTimeEmployee extends Employee {
    private int monthlySalary;

    public FullTimeEmployee(int employeeId, String employeeName, String department, int monthlySalary){
        super(employeeId, employeeName, department);
        this.monthlySalary = monthlySalary;
    }

    public int getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(int monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    // overriding the calculate pay method in the employee class
    @Override
    public double calculatePay(){
        return this.monthlySalary;
    }

    @Override
    public void displayInfo(){
        System.out.println("=============== Full time Employee Details ==================");
        System.out.println("Full time Employee id: "+ super.getEmployeeId());
        System.out.println("Full time Employee Name: "+ super.getEmployeeName());
        System.out.println("Full time Employee department: "+ super.getDepartment());
        System.out.println("Full time Employee monthly salary: "+ this.getMonthlySalary());
        System.out.println("Full time Employee Pay: "+ this.calculatePay());
        System.out.println("=============================================================");
    }
}
