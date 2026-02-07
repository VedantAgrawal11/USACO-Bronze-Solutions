import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
public class Discow {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.next();
        int count = 0;
        Map<Character, Boolean> hm = new HashMap<>();
        Map<Character, Boolean> hm2 = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            hm.put(s.charAt(i), false);
            char a =  s.charAt(i);
            for(int j = i+1; j < s.length(); j++) {
                if(s.charAt(j) == a) {
                    hm2.put(a, true);
                    break;
                }
                if(hm2.containsKey(s.charAt(j))) {

                } else if(hm.containsKey(s.charAt(j))) {
                    hm.put(s.charAt(j), true);
                    count--;
                } else {
                    hm.put(s.charAt(j), false);
                    count++;
                }
            }
            hm = new HashMap<>();
        }
        System.out.println(count);
    }
}
















//        for (int i = 0; i < s.length(); i++) {
//            char a = s.charAt(i);
//            System.out.println(a);
//            for(int j = i+1; j < s.length(); j++) {
//                if(s.charAt(j) == a) {
//                    break;
//                } else {
//                    char b = s.charAt(j);
//                    for (int k = j+1; k < s.length(); k++) {
//                        if(s.charAt(k) == a) {
//                            count++;
//                            break;
//                        } else if (s.charAt(k) == b) {
//                            break;
//                        }
//                    }
//                }
//            }
//        }
//        System.out.println(count);