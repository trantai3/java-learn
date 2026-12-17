package java16;

public class Waiter extends User {
    @Override
    public double calculatePay(double salary) {
        return salary * 220;
    }
}
