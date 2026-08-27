/* 2. Написать программу, которая принимает на вход две строки (a и b) и сравнивает их. 
В результате сравнения в консоль должно быть выведено одно из сообщений: 
"Строки неидентичны" или "Строки идентичны"
*/

import java.util.Scanner;

public class StringComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

// Ввод строк
        System.out.print("Введите первую строку:");
        String a = scanner.nextLine();
        System.out.print("Введите вторую строку:");
        String b = scanner.nextLine();

// Сравнение и вывод результата
        if (a.equals(b)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }

        scanner.close();
    }
}