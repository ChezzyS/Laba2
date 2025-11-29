package lr2;

import java.util.Scanner;

public class Task5 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число");
        int n = in.nextInt();

        int thousands = (n/1000)%10;
        System.out.println(thousands+ " тысяч в веденном числе");

        in.close();
    }
}
