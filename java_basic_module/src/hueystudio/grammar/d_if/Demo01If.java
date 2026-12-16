package hueystudio.grammar.d_if;

import java.util.Scanner;

public class Demo01If {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("闰年2月份29天");
        } else {
            System.out.println("平年2月份28天");
        }
    }
}
