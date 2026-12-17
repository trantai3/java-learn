package java16;

public class Employee extends User {

    @Override
    public double calculatePay(double salary) {
        return salary * 420;
    }
}
