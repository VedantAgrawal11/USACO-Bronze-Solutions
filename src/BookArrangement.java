import java.util.Scanner;
public class BookArrangement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [][] arr = new int [1000][1000];
        int count = 0;
        for(int i = 0; i < n; i++) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            arr[x][y] = 1;
            int adjacent = 0;
            if(x > 0 && arr[x-1][y] == 1) {
                adjacent++;
            }
            if(x < 999 && arr[x+1][y] ==1) {
                adjacent++;
            }
            if(y < 999 && arr[x][y+1] == 1) {
                adjacent++;
            }
            if(y > 0 && arr[x][y-1] == 1) {
                adjacent++;
            }
            if(adjacent >= 3) {
                count++;
            }
            System.out.println(count);
        }
    }
}