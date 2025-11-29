package lr2;

import java.util.Scanner;

public class Task2 {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число");
        int n = in.nextInt();

        if(n%5==2 || n%7==1)
        {
            System.out.println("Число подходит");
        }
        else
        {
            System.out.println("Число не подходит");
        }
        in.close();
    }
}
