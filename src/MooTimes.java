import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
public class MooTimes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Map<String, Integer> hm = new HashMap<>();
        hm.put("Mildred", 7);
        hm.put("Bessie", 7);
        hm.put("Elsie", 7);
        // initial scores
        int [] game = new int[n];
        String [] cows = new String[n];
        int [] points = new  int[n];
        for (int i = 0; i < n; i++) {
            game[i] = scanner.nextInt();
            cows[i] = scanner.next();
            points[i] = scanner.nextInt();
            // input
        }
        Set<String> prevLeader = new HashSet<>(Set.of("Mildred", "Bessie", "Elsie"));
        Set<String> curLeader = new HashSet<>();
        int ret = 0;
        for (int i = 0; i < 100; i++) {
            for(int j = 0; j < n; j++){
                if(game[j] == i+1) { // computes them in order of game number
                    hm.put(cows[j], hm.get(cows[j]) + points[j]);
                    int a = hm.get("Mildred");
                    int b = hm.get("Bessie");
                    int c = hm.get("Elsie");
                    int d = Math.max(a, b);
                    d = Math.max(d,c); // determines which cow is the leader
                    if(d == a) { curLeader.add("Mildred"); }
                    if(d == b) { curLeader.add("Bessie"); }
                    if(d == c) { curLeader.add("Elsie"); }
                    // defines leaders based on which cow has the most points
                    if (!curLeader.equals(prevLeader)) {
                        ret++;
                        prevLeader = new HashSet<>(curLeader);
                    }
                    curLeader.clear();
                }
            }
        }
        System.out.println(ret);
    }
}
