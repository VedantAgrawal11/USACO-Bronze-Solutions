import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
public class LinearPositioningSystem {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = 1;
        String s = scanner.next();
        boolean valid = true;
        Map <String, Integer> hm = new HashMap<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j <= n-k; j++) {
                System.out.println(s.substring(j,j+k));
                if(hm.containsKey(s.substring(j,j+k))){
                    hm.put(s.substring(j,j+k), -1);
                    valid = false;
                    break;

                } else {
                    hm.put(s.substring(j,j+k), k);
                }
            }
            System.out.println(valid);
            if(valid){
                break;
            }
            valid = true;
            k++;
        }

        System.out.println(k);
    }
}

