import java.util.Scanner;
public class MooinTime4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        int k = scanner.nextInt();

        for(int i = 0; i < t; i++) {
            System.out.println("YES");
            int n =  scanner.nextInt();
            String s = scanner.next();
            int oCount = 0;
            char [] arr = new char[n];
            if(k == 0) {
                continue;
            }
            for(int j = n-1; j >= 0; j--) {
                if(oCount % 2 == 0) {
                    if(s.charAt(j) == 'O') {
                        oCount++;
                        arr[j] = 'O';
                    } else {
                        arr[j] = 'M';
                    }
                } else {
                    if(s.charAt(j) == 'M') {
                        oCount++;
                        arr[j] = 'O';
                    } else {
                        arr[j] = 'M';
                    }
                }
            }
            for(int j = 0; j < n; j++) {
                System.out.print(arr[j]);
            }
            System.out.println();
        }
    }
}
