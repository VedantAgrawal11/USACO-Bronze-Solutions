import java.util.Scanner;
public class AcornShuffle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] shuffles = new int[n];
        int [] inverse = new int[n];
        for (int i = 0; i < n; i++) {
            shuffles[i] = scanner.nextInt()-1;
            inverse[shuffles[i]] = i;
        }
        int [] id = new int[n];
        for (int i = 0; i < n; i++) {
            id[i] = scanner.nextInt();
        }
        int [] newId = new int[n];
        for(int j = 0; j < 3; j++) {
            for (int i = 0; i < n; i++) {
                newId[inverse[i]] = id[i];
            }
            for (int i = 0; i < n; i++) {
                id[i] = newId[i];
            }
            newId = new int[n];
        }
        for(int i = 0; i < n; i++) {
            System.out.println(id[i]);
        }


    }
}
