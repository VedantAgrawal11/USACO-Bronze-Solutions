import java.util.Scanner;
public class EchoedVoice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        int total = 0;
        for (int x = 0; x < t; x++) {
            String s = scanner.next();
            int k = scanner.nextInt();
            for(int i = 0; i < k; i++) {
                s = echo(s).toString();
            }
            for(int i = 0; i < s.length(); i++) {
                if((int) s.charAt(i) <= 90) {
                    total +=  ((int) s.charAt(i)) - 38;
                } else {
                    total += ((int) s.charAt(i)) - 96;
                }
            }
            System.out.println(total);
        }
    }
    public static StringBuilder echo(String s) {
        StringBuilder ret = new StringBuilder("");
        for(int i  = 0; i < s.length(); i++) {
            int character = (int) s.charAt(i);
            if(character >= 97){
                ret.append((char) (character-32));
            } else {
                ret.append((char) character);
            }
            if(character <= 90) {
                ret.append((char) (character + 32));
            } // else {
//                ret.append(s.charAt(i));
//                System.out.println("appending: " + s.charAt(i));
//            }
        }
        return ret;
    }
}
// 65-90 for uppercase and 97-122 for lowercase

