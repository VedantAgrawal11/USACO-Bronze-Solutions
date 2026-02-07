import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
public class CowGolf {
    public static void main(String[] args ) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();


        ArrayList<String> arr = new ArrayList<>();
        Map<String, Integer> hm = new HashMap<>();
        ArrayList<Integer> nums = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            String s = scanner.next();

            int x = scanner.nextInt();
            if(hm.containsKey(s)) {
                hm.put(s,hm.get(s) + x);
            } else {
                hm.put(s,x);
                arr.add(s);
            }
        }
        for(int i = 0; i < arr.size(); i++) {
            nums.add(hm.get(arr.get(i)));
        }

        Collections.sort(nums);
        int a = nums.get(0);

        for(int i = 1; i < nums.size(); i++) {
            if(nums.get(i) > a) {
                a = nums.get(i);
                break;
            }
        }
        String ans = "";
        boolean bool = false;
        for (int i = 0; i < arr.size(); i++) {
            if(hm.get(arr.get(i)) == a && !bool) {
                ans = arr.get(i);
                bool = true;
            } else if (hm.get(arr.get(i)) == a && bool) {
                ans = "Tie";
            }
        }
        System.out.println(ans);
    }
}