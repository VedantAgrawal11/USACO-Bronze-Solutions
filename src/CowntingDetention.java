import java.util.Scanner;
public class CowntingDetention {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        int [] arr = new int[10];

        for(int i = x; i <= y; i++) {
            int a = i;
            while(a != 0) {
                int b =  a % 10;
                arr[b]++;
                a /= 10;
            }
        }
        for(int i = 0; i < 10; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
