package models;

public class Student extends Person {
    private double gpa;
    private static final double STIPEND_AMOUNT = 36660.00;
    private static final double STIPEND_THRESHOLD = 2.67;

    public Student() {
        super();
    }

    public Student(String name, String surname, double gpa) {
        super(name, surname);
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student : " + super.toString();
    }

    @Override
    public double getPaymentAmount() {
        if (gpa > STIPEND_THRESHOLD) {
            return STIPEND_AMOUNT;
        }
        return 0.0;
    }
}
