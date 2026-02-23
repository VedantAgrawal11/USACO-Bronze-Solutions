import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class test {
    public static void main(String[] args) throws InterruptedException  {
        PrintWriter out = new PrintWriter(System.out, true);
        Scanner scanner = new Scanner(System.in);
        Cows cow = new Cows();
        out.println("Please enter an age");
        while (true) {
            try {
                int age = scanner.nextInt();
                cow.setAge(age);
                break;
            } catch (InputMismatchException e)   {
                System.out.println(e);
                System.out.println("Please enter an integer");
            }
            Thread.sleep(3000);
        }

        System.out.println("Please enter an id");
        cow.setId(scanner.nextInt());
        System.out.println(cow.getAge());
        out.println(cow.getId());
        out.close();
    }
}
