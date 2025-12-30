//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product speaker = new Product(1, "dtl", 350, "speakers");
        Product speaker2 = new Product(1, "National power", 1350, "speakers");
        Product smartphone = new Product(5, "ksaomi", 11000, "smartphone");
        Product smartphone2 = new Product(6, "Syno", 15000, "smartphone");
        Product smartwatch = new Product(18, "Xwatch", 7000, "smartwatch");
        System.out.println(speaker);
        System.out.println(speaker2);
        System.out.println(smartphone);
        System.out.println(smartphone2);
        System.out.println(smartwatch);
        System.out.println("Сравнение наушников " + speaker.equals(speaker2));
        System.out.println("Сравнение смартфонов " + smartphone.equals(smartphone2));

        Product[] basket = {speaker, smartphone2};
        Product[] basket2 = {speaker, smartphone2};
        Product[] basket3 = {speaker2, smartphone,smartwatch};

        Order customer1 = new Order("Петя", basket );
        Order customer2 = new Order("Петя", basket2 );
        Order customer3 = new Order("Егор", basket3 );

        System.out.println(customer1);
        System.out.println(customer2);
        System.out.println(customer3);
        System.out.println("Сравнение заказов 1-2 " + customer1.equals(customer2));
        System.out.println("Сравнение заказов 2-3 " + customer2.equals(customer3));
    }
}