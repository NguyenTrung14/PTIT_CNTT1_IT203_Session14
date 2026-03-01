import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ss14_ex4 {
    public static void main(String[] args) {
        List<String> danhSach = Arrays.asList("Cum A","Sot xuat huyet","Cum A","Covid-19","Cum A","Sot xuat huyet");
        TreeMap<String, Integer> thongKe = new TreeMap<>();
        for (String benh : danhSach) {
            if (thongKe.containsKey(benh)) {
                thongKe.put(benh, thongKe.get(benh) + 1);
            } else {
                thongKe.put(benh, 1);
            }
        }
        for (Map.Entry<String, Integer> entry : thongKe.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}
