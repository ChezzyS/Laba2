package lr2;

import java.util.Scanner;

public class Task4 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число");
        int n = in.nextInt();

        if(n>=5 && n<=10)
        {
            System.out.println("Число попадет в диапазон");
        }
        else
        {
            System.out.println("Число не попадет в диапазон");
        }
        in.close();
    }
}
