package hueystudio.grammar.e_for;

public class Demo01For {
    public static void main(String[] args) {
        // 求 1 ～ 100 之间偶数总和
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println(sum);
    }
}
