import java.util.*;

class Patient {
    String name;
    int age;
    String department;

    public Patient(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    @Override
    public String toString() {
        return name;
    }
}

public class ss14_ex6 {
    public static void main(String[] args) {
        List<Patient> danhSach = Arrays.asList(
                new Patient("Lan", 30, "Tim mach"),
                new Patient("Hung", 45, "Noi tiet"),
                new Patient("Mai", 28, "Tim mach"));
        HashMap<String, List<Patient>> map = new HashMap<>();
        for (Patient p : danhSach) {
            if (!map.containsKey(p.department)) {
                map.put(p.department, new ArrayList<>());
            }
            map.get(p.department).add(p);
        }
        for (String khoa : map.keySet()) {
            System.out.println("Key \"" + khoa + "\" -> Value " + map.get(khoa));
        }
        String khoaCanXem = "Tim mach";
        System.out.println("\nDanh sach khoa " + khoaCanXem + ": " + map.get(khoaCanXem));
        String khoaDongNhat = "";
        int max = 0;
        for (String khoa : map.keySet()) {
            int soLuong = map.get(khoa).size();
            if (soLuong > max) {
                max = soLuong;
                khoaDongNhat = khoa;
            }
        }
        System.out.println("\nKhoa " + khoaDongNhat + " dang dong nhat (" + max + " benh nhan).");
    }
}
