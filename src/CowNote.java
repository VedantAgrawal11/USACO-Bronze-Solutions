import java.util.Scanner;
public class CowNote {
    public static void main(String [] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        String [] arr = new String [n];
        for(int i = 0; i < n; i++) {
            arr[i] = scanner.next();
        }
        int spaceLeft = k;
        boolean first = true;
        for (int i = 0; i < n; i++) {

            if(arr[i].length() <= spaceLeft && first) {
                System.out.print(arr[i]);
                spaceLeft = k-arr[i].length();
                first = false;
            } else if (arr[i].length() <= spaceLeft && !first) {
                System.out.print(" " + arr[i]);
                spaceLeft = k-arr[i].length();
            } else {
                System.out.println();
                first = true;
                spaceLeft = k;
            }
        }

    }
}