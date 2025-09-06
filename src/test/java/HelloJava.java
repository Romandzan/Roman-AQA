import java.util.Scanner;

public class HelloJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Создаём объект Scanner

        String[] names = new String[3];
        int[] ages = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Введите имя");
            String playerName = sc.nextLine();
            names[i] = playerName;

            System.out.println("Введите возраст");
            int maAge = sc.nextInt();
            ages[i] = maAge;
            sc.nextLine();

            System.out.println("Привет, " + playerName + "! Тебе" + maAge + "Лет");

            if (maAge < 18) {
                System.out.println("О да ты молодёжь!");
            } else if (maAge < 30) {
                System.out.println("Уже не молодёжь!");
            } else {
                System.out.println("Ну сойдёт!");
            }
        }

        System.out.println("\nСписок игроков:");
        for (int j = 0; j < names.length; j++) {
            System.out.print("Игрок" + (j + 1) + ": " + names[j] + ", возраст " + ages[j]);
        }
    }
}