import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;
public class CountingLiars {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n =  scanner.nextInt();
        int [] pos = new int[n];
        char [] stat = new char[n];

        for(int i = 0; i < n; i++){
            stat [i] = scanner.next().charAt(0);
            pos[i] = scanner.nextInt();
        }
        int lies  = 0;
        int min = n;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if((stat[i] == 'G' && (pos[j] > pos[i])) || (stat[i] == 'L' && pos[j] < pos[i])){
                    lies++;
                }
            }
            lies = 0;
            min = Math.min(lies,min);
        }
        System.out.println(min);
    }
}
