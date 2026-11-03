package partTimeEmployee;

import employee.Employee;

public class PartTimeEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(int employeeId, String employeeName, String department,double hoursWorked, double hourlyRate){
        super(employeeId, employeeName, department);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay(){
        return this.hoursWorked*this.hourlyRate;
    }

    @Override
    public void displayInfo(){
        System.out.println("=============== Part time Employee Details ==================");
        System.out.println("Part time Employee id: "+ super.getEmployeeId());
        System.out.println("Part time Employee Name: "+ super.getEmployeeName());
        System.out.println("Part time Employee department: "+ super.getDepartment());
        System.out.println("Part time Employee hours worked: "+ this.getHoursWorked());
        System.out.println("Part time Employee hourly rate: "+ this.getHourlyRate());
        System.out.println("Part time Employee Pay: "+ this.calculatePay());
        System.out.println("=============================================================");
    }
}
