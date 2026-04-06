import java.util.Scanner;
public class WeGotCalicoBeforeGTASix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();
        for(int i = 0; i < t; i++) {
            String e = scanner.nextLine();
            int y = scanner.nextInt();
            int m = scanner.nextInt();
            int d = scanner.nextInt();
            scanner.nextLine();
            if(y < 2026) {
                System.out.println("we got " + e  + " before gta6");
                continue;
            } if(m < 11) {
                System.out.println("we got " + e  + " before gta6");
                continue;
            }
            if(d < 19) {
                System.out.println("we got " + e  + " before gta6");
                continue;
            }
            System.out.println("we got gta6 before " + e);
        }
    }
}
