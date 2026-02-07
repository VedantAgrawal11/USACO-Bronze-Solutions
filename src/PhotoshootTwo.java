import java.util.Scanner;
public class PhotoshootTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [] a = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = scanner.nextInt();
        }
        int [] b = new int[n];
        for(int i = 0; i < n; i++){
            b[i] = scanner.nextInt();
        }

        int count = 0;
        for(int i = 0; i < n; i++){
            if(a[i] == b[i]){
                continue;
            }
            int [] temp = new int[n];
            int x = 0;
            for(int j = 0; j < n; j++){
                if(a[j] == b[i]) {
                    x = j;
                    break;
                }
            }
            temp[0] = a[x];
            int y = 1;
            for(int j = 0; j < n; j++){
                if(j != x) {
                    temp[y] = a[j];
                    y++;
                }
            }
            for(int j = 0; j < n; j++){
                a[j] = temp[j];
            }
            count++;
        }
        System.out.println(count);






    }
}
