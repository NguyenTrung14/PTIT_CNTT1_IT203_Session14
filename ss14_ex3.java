import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ss14_ex3 {
    public static void main(String[] args) {
        Set<String> thuoc = new HashSet<>(Arrays.asList("Aspirin", "Caffeine", "Paracetamol"));
        Set<String> diUng = new HashSet<>(Arrays.asList("Penicillin", "Aspirin"));
        Set<String> canhBao = new HashSet<>(thuoc);
        canhBao.retainAll(diUng);
        Set<String> anToan = new HashSet<>(thuoc);
        anToan.removeAll(diUng);
        System.out.println("Canh bao di ung: " + canhBao);
        System.out.println("Thanh phan an toan: " + anToan);
        if (canhBao.isEmpty()) {
            System.out.println("Ket luan: Thuoc AN TOAN (khong co chat gay di ung).");
        } else {
            System.out.println("Ket luan: Khong an toan, co the gay di ung!");
        }
    }
}
