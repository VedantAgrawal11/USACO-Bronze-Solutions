import java.util.Scanner;
public class Arena {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        int a = 0;
        int min = 1000000000;
        for(int i = 0; i < n; i++) {
            int curMin = 0;
            a = i;
            for(int j = 0; j < n; j++) {
                if(a == n) {
                    a = 0;
                }
                curMin += arr[a]*j;
                a++;
            }
            min = Math.min(curMin,min);
        }
        System.out.println(min);
    }
}