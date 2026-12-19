package java710.java7;

import java.util.Scanner;

public class Person {
    private String name;
    private String gender;
    private String date;
    private String address;

    public Person() {
    }

    public Person(String name, String gender, String date, String address) {
        this.name = name;
        this.gender = gender;
        this.date = date;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void inputInfor() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tên: ");
        this.setName(sc.next());
        System.out.println("Nhập giới tính: ");
        this.setGender(sc.next());
        System.out.println("Nhập ngày: ");
        this.setDate(sc.next());
        System.out.println("Nhập địa chỉ: ");
        this.setAddress(sc.next());
    }

    public void showInfor() {
        System.out.println("Tên: " + this.getName() + " Giới tính: " + this.getGender() + " Ngày: " + this.getDate() + " Địa chỉ: " + this.getAddress());
    }
}
