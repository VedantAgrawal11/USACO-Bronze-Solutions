// Make an array from 1-100 of each speed at that specific mile for both the road and bessie. Then compare the two and return the max.
import java.util.Scanner;
import java.io.*;
public class SpeedingTicket {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(new File("speeding.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("speeding.out"));
//        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int [] roadLength = new int[n];
        int [] roadSpeed = new  int[n];
        for(int i=0;i<n;i++){
            roadLength[i] = scanner.nextInt();
            roadSpeed[i] = scanner.nextInt();
        }
        int [] bessieLength = new int[m];
        int [] bessieSpeed = new  int[m];

        for(int i=0;i<m;i++){
            bessieLength[i] = scanner.nextInt();
            bessieSpeed[i] = scanner.nextInt();
        }
        int [] road = new int [100];
        int a = 0; // iterates through roadSpeed and roadLength
        int b = 0; // tells what to compare to roadLength[a]
        for(int i = 0; i < 100; i++) {
            road[i] = roadSpeed[a];
            if(b == roadLength[a]-1) {
                a++;
                b = 0;
            } else {
                b++;
            }
        }

        a = 0;
        b = 0;
        int [] bessie = new int [100];
        for(int i = 0; i < 100; i++) {
            bessie[i] = bessieSpeed[a];
            if(b == bessieLength[a]-1) {
                a++;
                b = 0;
            } else {
                b++;
            }
        }
        int max = 0;
        // compare each number and find max
        for (int i=0;i<100;i++){
            if(bessie[i]>road[i]){
                max = Math.max(max,bessie[i]-road[i]);
            }
        }
//        System.out.println(max);
        pw.println(max);
        pw.close();
        scanner.close();
    }
}
