package lab_interface;

public class Hourly extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public Hourly(String name, String id, double hours, double rate) {
        super(name, id);
        this.hoursWorked = hours;
        this.hourlyRate = rate;
    }

    @Override
    public double getPaymentAmount() {
        return hoursWorked * hourlyRate;
    }
}