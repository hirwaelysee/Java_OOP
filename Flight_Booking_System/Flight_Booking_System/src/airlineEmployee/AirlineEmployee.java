package airlineEmployee;

import airport.Airport;

public class AirlineEmployee {
    private int employeeId;
    private String employeeName;
    private String employeeEmail;
    private String employeePosition;
    private Airport airport;

    public AirlineEmployee(int employeeId, String employeeName, String employeeEmail, String employeePosition, Airport airport) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
        this.employeePosition = employeePosition;
        this.airport = airport;
    }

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

    public String getEmployeeEmail() {
        return employeeEmail;
    }
    public void setEmployeeEmail(String employeeEmail) {
        this.employeeEmail = employeeEmail;
    }

    public String getEmployeePosition() {
        return employeePosition;
    }
    public void setEmployeePosition(String employeePosition) {
        this.employeePosition = employeePosition;
    }

    public Airport getAirport() {
        return airport;
    }
    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    @Override
    public String toString() {
        return this.employeeId + " " + this.employeeName + " " + this.employeeEmail + " " + this.employeePosition + " " + this.airport;
    }
}
