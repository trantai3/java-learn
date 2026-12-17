package java16;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    //    IO.println("Xin chao mn");
    //
    //    int[] numbers = {1, 4, 5, 8, 9, 10};
    //
    //    for (int i = 0; i <numbers.length ; i++) {
    //        IO.print(numbers[i]);
    //    }
    //
    //    Account acc1 = new Account();
    //    acc1.username = "Tai";
    //    acc1.password = "123";
    //    acc1.email = "tai123@gmail.com";
    //
    //    Account acc2 = new Account();
    //    acc2.username = "To";
    //    acc2.password = "456";
    //    acc2.email = "to123@gmail.com";
    //
    //    Account acc3 = new Account();
    //    acc3.username = "Tien";
    //    acc3.password = "789";
    //    acc3.email = "tien789@gmail.com";
    //
    //    Account[] danhSachAccs = {acc1, acc2, acc3};
    //    for (Account acc : danhSachAccs) {
    //        System.out.println(acc.username);
    //    }

    //    Scanner scanner=new Scanner(System.in);
    //    System.out.println("Mời bạn nhập vào 1 chuỗi: ");
    //    String chuoiNguoiDungNhapVao = scanner.next();
    //    System.out.println("Java doc duoc ky tu: " + chuoiNguoiDungNhapVao);

    //    float luongAccount1 = 5240.5f;
    //    float luongAccount2 = 10970.055f;
    //
    //    int lamTronLuongAccount1 = (int) luongAccount1;
    //    System.out.println("lamTronLuongAccount1: " + lamTronLuongAccount1);
    //
    //    int lamTronLuongAccount2 = (int) luongAccount2;
    //    System.out.println("lamTronLuongAccount2: " + lamTronLuongAccount2);

    //    Random rand = new Random();
    //    int num = rand.nextInt(100000);
    //    String str = String.format("%05d", num);
    //
    //    System.out.println(str.substring(3));

    //    String chuoi = "Xin chao mung ban den voi bai viet";
    //    System.out.println(chuoi.contains("Xin chao mung"));
    //    chuoi.charAt(0);
    //    System.out.println(chuoi.charAt(0));
    //    System.out.println(chuoi.startsWith("Xin chao mung"));
    //    System.out.println(chuoi.replace("Xin chao mung", "Xin chao mung 123"));
    //    System.out.println(chuoi.equalsIgnoreCase("xin chao mung ban den voi bai viet"));

        VietnamesePhone vietnamesePhone = new VietnamesePhone();
        vietnamesePhone.insertContact("mobie", "123");
        vietnamesePhone.insertContact("samsung", "456");
        vietnamesePhone.searchContact("mobie");
        System.out.println("======================");
        vietnamesePhone.removeContact("mobie");
        vietnamesePhone.searchContact("samsung");
        vietnamesePhone.updateContact("iphone", "789");

    }
}
