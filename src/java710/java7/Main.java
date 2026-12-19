package java710.java7;

public class Main {
    public static void main(String[] args) {
//        News news = new News(1, "hot", "122026", "andrw", "good content", 10);
//        news.display();
//        System.out.println(news.calculate());

//        Animal cat = new Cat();
//        Animal dog = new Dog();
//        printInfo(cat);
//        Student[] students = new Student[10];
//        for (int i = 0; i < students.length; i++) {
//            students[i] = new Student();
//            int stt = i + 1;
//            students[i].setId(stt);
//            students[i].setName("Tai" + stt);
//            if (stt == 1 || stt == 2 || stt == 3) {
//                students[i].setGroup(1);
//            } else if (stt == 4 || stt == 5 || stt == 6) {
//                students[i].setGroup(2);
//            } else {
//                students[i].setGroup(3);
//            }
//        }
//
//        for (Student student: students) {
//            student.diemDanh(student.getName());
//            if (student.getGroup() == 1) {
//                student.hocBai(student.getName());
//            } else if (student.getGroup() == 2) {
//                student.diDonVeSinh(student.getName());
//            }
//        }

        Person person = new Person();
        person.inputInfor();
        person.showInfor();

    }

    public static void printInfo(Animal animal) {
        System.out.println(animal.getSoLuongMat());
    }
}
