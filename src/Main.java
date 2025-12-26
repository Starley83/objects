//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Author AlekseiTolstoy = new Author("Алексей ", "Толстой ");
        Author AleksandrTvardovskiy = new Author("Александр ", "Твардовский ");

        System.out.println("Авторы:");
        System.out.println("Author AlekseiTolstoy = " + AlekseiTolstoy.getName() + AlekseiTolstoy.getSurname());
        System.out.println("AleksandrTvardovskiy = " + AleksandrTvardovskiy.getName() + AleksandrTvardovskiy.getSurname());

        Book peterTheGreat = new Book("Петр I", AlekseiTolstoy, 1945);
        Book pinocchio = new Book("Буратино", AlekseiTolstoy, 1936);
        Book terkin = new Book("Василий Теркин", AleksandrTvardovskiy, 1942);

        System.out.println("Книги:");
        System.out.println("peterTheGreat = " + peterTheGreat.getTitle() + " " + peterTheGreat.getPublishingYear());
        System.out.println("pinocchio = " + pinocchio.getTitle() + " " + pinocchio.getPublishingYear());
        System.out.println("terkin = " + terkin.getTitle() + " " + terkin.getPublishingYear());

        terkin.setPublishingYear(1945);

        System.out.println("terkin корреция года издания " + terkin.getPublishingYear());
    }
}