import java.util.Scanner;
import java.util.Arrays;
public class CowVacation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m =  scanner.nextInt();
        int n = scanner.nextInt();
        int [] arr = new int [n];
        for(int i = 0; i < n; i++){
            arr[i] = scanner.nextInt();
        }
        Arrays.sort(arr);
        int price = 0;
        int revenue = 0;
        int curRevenue = 0;
        int curPrice = 0;
        for(int i = 0; i < n; i++){
            curPrice = arr[i];
            if((n-i) >= m) {
                curRevenue = m*curPrice;
            } else {
                curRevenue = (n-i)*curPrice;
            }
            if(curRevenue >= revenue){
                price = curPrice;
                revenue = curRevenue;
            }
        }
        System.out.println(price + " " + revenue);


    }

}
