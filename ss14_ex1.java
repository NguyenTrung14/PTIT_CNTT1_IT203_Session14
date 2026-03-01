import java.util.LinkedHashSet;

public class ss14_ex1 {
    public static void main(String[] args) {
        String[] input = {
                "Nguyen Van A - Yen Bai",
                "Tran Thi B - Thai Binh",
                "Nguyen Van A - Yen Bai",
                "Le Van C - Hung Yen"
        };
        LinkedHashSet<String> list = new LinkedHashSet<>();
        for (String name : input) {
            list.add(name);
        }
        System.out.print("Danh sach goi kham: ");
        int i = 0;
        for (String name : list) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(name);
            i++;
        }
        System.out.println();
    }
}
