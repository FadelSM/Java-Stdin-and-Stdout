import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int i = scan.nextInt();      // baca integer
        double d = scan.nextDouble(); // baca double
        scan.nextLine();              // buang newline
        String s = scan.nextLine();   // baca string

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);

        scan.close();
    }
}
