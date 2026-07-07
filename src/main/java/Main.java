import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Введите имя абонента: ");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println("Введите номер телефона: ");
        String phoneNumber = sc.next();
        PhoneBook phoneBook = new PhoneBook();
        int count = phoneBook.add(name, phoneNumber);

        System.out.println("Введите номер для поиска: ");
        String findNumber = sc.next();
        String findName = phoneBook.findByNumber(findNumber);
        System.out.println("Имя абонента по заданному номеру телефона: " + findName);

        System.out.println("Введите имя для поиска: ");
        String findByName = sc.next();
        String foundNumber = phoneBook.findByName(findByName);
        System.out.println("Номер телефона: " + foundNumber);

        System.out.println("Все имена в алфавитном порядке: ");
        phoneBook.printAllNames();
    }
}
