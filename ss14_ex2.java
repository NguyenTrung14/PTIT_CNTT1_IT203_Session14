import java.util.HashMap;
import java.util.Scanner;

public class ss14_ex2 {
    public static void main(String[] args) {
        HashMap<String, String> danhMucThuoc = new HashMap<>();
        danhMucThuoc.put("T01", "Paracetamol");
        danhMucThuoc.put("T02", "Ibuprofen");
        danhMucThuoc.put("T03", "Amoxicillin");
        danhMucThuoc.put("T04", "Aspirin");
        danhMucThuoc.put("T05", "Vitamin C");
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma thuoc: ");
        String ma = sc.nextLine();
        if (danhMucThuoc.containsKey(ma)) {
            System.out.println("Ten thuoc: " + danhMucThuoc.get(ma));
        } else {
            System.out.println("Thuoc khong ton tai.");
        }
        sc.close();
    }
}
