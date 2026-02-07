import java.util.Scanner;
import  java.io.*;
import java.util.*;
public class MadScientist {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(new File("breedflip.in"));
        PrintWriter out = new PrintWriter(new File("breedflip.out"));
        int n = scanner.nextInt();
        String a = scanner.next();
        String b = scanner.next();


        boolean matches = true;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if(a.charAt(i) != b.charAt(i) && matches) {
                matches = false;
                count++;
            } else if(a.charAt(i) != b.charAt(i)) {

            } else {
                matches = true;
            }
        }

        out.println(count);
        out.close();
    }

}
