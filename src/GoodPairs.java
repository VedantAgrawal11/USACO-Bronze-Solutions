import java.util.Scanner;
public class GoodPairs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int [] arr = new int [n];
        int goodPairs = 0;

        for(int x = 0; x < n; x++){
            arr[x] = scanner.nextInt();
        }

        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                double avg = 0;
                double total = 0;
                for(int l = i; l <= j; l++){
                    total+= arr[l];
                }
                avg = total/ ((j-i) + 1);
                for(int k = i; k <= j; k++){
                    if(arr[k] == avg){
                        goodPairs++;
                        break;
                    }
                }
            }

        }
        System.out.println(goodPairs);
    }
}