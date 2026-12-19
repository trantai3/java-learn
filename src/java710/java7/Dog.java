package java710.java7;

public class Dog extends Animal implements Runnable {
    @Override
    public void run() {
        System.out.println("Run by 4 foots");
    }
}
