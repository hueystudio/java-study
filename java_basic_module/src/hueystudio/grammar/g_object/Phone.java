package hueystudio.grammar.g_object;

public class Phone {
    String brand;
    String color;
    int price;

    public static void main(String[] args) {

    }

    public void call(String name) {
        System.out.println("给" + name + "打电话");
    }

    public String message() {
        return "给马斯克发短信";
    }
}
