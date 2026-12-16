package hueystudio.grammar.b_random;

import java.util.Random;

public class Demo01Random {
    public static void main(String[] args) {
        Random rd = new Random();
        int data = rd.nextInt();
        System.out.println("data = " + data);
        // 在 1～100 之间取随机数
        System.out.println(rd.nextInt(99) + 1);
    }
}
