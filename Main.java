
import java.util.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Player> timA = new ArrayList<>();
        ArrayList<Player> timB = new ArrayList<>();
        ArrayList<Player> timC = new ArrayList<>();

        // DATA TIM A
        timA.add(new Player(168, 50));
        timA.add(new Player(170, 60));
        timA.add(new Player(165, 56));
        timA.add(new Player(168, 55));
        timA.add(new Player(172, 60));
        timA.add(new Player(170, 70));
        timA.add(new Player(169, 66));
        timA.add(new Player(165, 56));
        timA.add(new Player(171, 72));
        timA.add(new Player(166, 56));

        // DATA TIM B
        timB.add(new Player(170, 66));
        timB.add(new Player(167, 60));
        timB.add(new Player(165, 59));
        timB.add(new Player(166, 58));
        timB.add(new Player(168, 58));
        timB.add(new Player(175, 71));
        timB.add(new Player(172, 68));
        timB.add(new Player(171, 68));
        timB.add(new Player(168, 65));
        timB.add(new Player(169, 60));

        // =========================
        // A. SORT TINGGI BADAN
        // =========================

        timA.sort(Comparator.comparing(Player::getTinggi));
        timB.sort(Comparator.comparing(Player::getTinggi));

        System.out.println("TIM A - Tinggi Ascending:");
        timA.forEach(System.out::println);

        System.out.println("\nTIM B - Tinggi Ascending:");
        timB.forEach(System.out::println);

        // Descending
        timA.sort(Comparator.comparing(Player::getTinggi).reversed());

        System.out.println("\nTIM A - Tinggi Descending:");
        timA.forEach(System.out::println);

        // =========================
        // B. SORT BERAT BADAN
        // =========================

        timB.sort(Comparator.comparing(Player::getBerat));

        System.out.println("\nTIM B - Berat Ascending:");
        timB.forEach(System.out::println);

        // =========================
        // C. MIN & MAX
        // =========================

        int minTinggiA = timA.stream().mapToInt(Player::getTinggi).min().getAsInt();
        int maxTinggiA = timA.stream().mapToInt(Player::getTinggi).max().getAsInt();

        int minBeratA = timA.stream().mapToInt(Player::getBerat).min().getAsInt();
        int maxBeratA = timA.stream().mapToInt(Player::getBerat).max().getAsInt();

        System.out.println("\nTIM A MIN-MAX:");
        System.out.println("Tinggi Min: " + minTinggiA);
        System.out.println("Tinggi Max: " + maxTinggiA);
        System.out.println("Berat Min: " + minBeratA);
        System.out.println("Berat Max: " + maxBeratA);

        // =========================
        // D. COPY TIM B KE TIM C
        // =========================

        timC.addAll(timB);

        System.out.println("\nTIM C (Copy dari Tim B):");
        timC.forEach(System.out::println);

        // =========================
        // 2B. BINARY SEARCH STYLE (COUNT)
        // =========================

        System.out.println("\nHitung tinggi 168 & 160 di TIM B:");

        System.out.println("168 cm: " + countTinggi(timB, 168));
        System.out.println("160 cm: " + countTinggi(timB, 160));

        System.out.println("\nHitung berat 56 & 53 di TIM A:");

        System.out.println("56 kg: " + countBerat(timA, 56));
        System.out.println("53 kg: " + countBerat(timA, 53));

        // =========================
        // 2D. CEK KESAMAAN ANTAR TIM
        // =========================

        boolean adaSama = false;

        for (Player a : timA) {
            for (Player b : timB) {
                if (a.getTinggi() == b.getTinggi() ||
                    a.getBerat() == b.getBerat()) {
                    adaSama = true;
                }
            }
        }

        System.out.println("\nApakah ada data sama antara Tim A dan B?");
        System.out.println(adaSama ? "ADA" : "TIDAK ADA");
    }

    // =========================
    // FUNCTION COUNT
    // =========================

    public static int countTinggi(ArrayList<Player> list, int nilai) {
        int count = 0;
        for (Player p : list) {
            if (p.getTinggi() == nilai) {
                count++;
            }
        }
        return count;
    }

    public static int countBerat(ArrayList<Player> list, int nilai) {
        int count = 0;
        for (Player p : list) {
            if (p.getBerat() == nilai) {
                count++;
            }
        }
        return count;
    }
}