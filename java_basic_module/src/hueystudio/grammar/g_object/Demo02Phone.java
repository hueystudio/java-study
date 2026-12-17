package hueystudio.grammar.g_object;

public class Demo02Phone {
    public static void main(String[] args) {
        Phone phone = new Phone();
        phone.brand = "Iphone";
        phone.color = "银色";
        phone.price = 7999;

        System.out.println(phone.brand + " " + phone.color + " " + phone.price);

        phone.call("周凌");
        String mess = phone.message();
        System.out.println(mess);
    }
}
