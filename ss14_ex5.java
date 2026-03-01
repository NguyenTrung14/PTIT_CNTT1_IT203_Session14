import java.util.Comparator;
import java.util.TreeSet;

class Patient {
    String name;
    int severity;
    int arrivalTime;

    public Patient(String name, int severity, int arrivalTime) {
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
    }

    @Override
    public String toString() {
        return name + " (Muc " + severity + ", den luc " + arrivalTime + ")";
    }
}

public class ss14_ex5 {
    public static void main(String[] args) {
        TreeSet<Patient> hangDoi = new TreeSet<>(new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                if (p1.severity != p2.severity) {
                    return p1.severity - p2.severity;
                }
                return p1.arrivalTime - p2.arrivalTime;
            }
        });
        hangDoi.add(new Patient("Benh nhan A", 3, 800));
        hangDoi.add(new Patient("Benh nhan B", 1, 815));
        hangDoi.add(new Patient("Benh nhan C", 1, 805));
        hangDoi.add(new Patient("Benh nhan D", 2, 810));
        System.out.println("Thu tu xu ly:");
        for (Patient p : hangDoi) {
            System.out.println(p);
        }
    }
}
