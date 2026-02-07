import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
public class YearOfTheCow {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        String [] cows = new String [n];
        String [] relation = new String[n];
        String [] sign = new String[n];
        String [] rc = new String[n];
        Map<String, String> cowToSign = new HashMap<>();
        Map<String, Integer> yearsFromElsie = new HashMap<>();
        yearsFromElsie.put("Elsie", 0);
        cowToSign.put("Bessie", "Ox");
        Map<String, Integer> indexOfCows = new HashMap<>();
        for (int i = 0; i < n; i++) {
            cows[i] = scanner.next();
            String a = scanner.next();
            String b = scanner.next();
            relation [i] = scanner.next();
            sign[i] = scanner.next();
            String c = scanner.next();
            String d = scanner.next();
            rc[i] = scanner.next();
            cowToSign.put(cows[i], sign[i]);
            indexOfCows.put(cows[i], i);
        }
        Map<String, Integer> signToYear = new HashMap<>();
        signToYear.put("Ox", 1);
        signToYear.put("Tiger", 2);
        signToYear.put("Rabbit", 3);
        signToYear.put("Dragon", 4);
        signToYear.put("Snake", 5);
        signToYear.put("Horse", 6);
        signToYear.put("Goat", 7);
        signToYear.put("Monkey", 8);
        signToYear.put("Rooster", 9);
        signToYear.put("Dog", 10);
        signToYear.put("Pig", 11);
        signToYear.put("Rat", 12);

        String cow = "Elsie";

        while (!cow.equals("Bessie")) {
            int i = indexOfCows.get(cow);
            String parent = rc[i];

            int parentYear = yearsFromElsie.getOrDefault(parent, 0); // absolute year of parent
            int childSign = signToYear.get(sign[i]);
            int parentSign = signToYear.get(cowToSign.get(parent));

            int diff = 0;
            if (relation[i].equals("previous")) {
                diff = childSign - parentSign;
                while (parentYear + diff >= parentYear) diff -= 12; // make it strictly before parent
            } else { // "next"
                diff = childSign - parentSign;
                while (parentYear + diff <= parentYear) diff += 12; // make it strictly after parent
            }

            yearsFromElsie.put(parent, parentYear + diff);
            cowToSign.put(cow, sign[i]);
            cow = parent;
        }
        System.out.println(Math.abs(yearsFromElsie.get(("Bessie"))));
    }
}