import java.util.Scanner;
public class CalfFinding {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        int power = 0;
        double pos = x;
        double prevPos = x;
        int dist = 0;
        while(true) {
            if(Math.max(pos,prevPos) >= y && Math.min(pos,prevPos) <= y) {
                dist -= Math.abs(pos-y);
                break;
            }
            prevPos = pos;
            if(power % 2 == 0) {
                pos = x+Math.pow(2,power);
                dist += Math.abs(pos-prevPos);
            } else {
                pos = x-Math.pow(2,power);
                dist += Math.abs(pos-prevPos);
            }
            System.out.println("dist: " + dist + " pos: " + pos + " prevPos: " + prevPos);
            power++;
        }
        System.out.println(Math.abs(dist));
    }
}