/* 3. Задан массив целых чисел: [1, 2, 3, 4, 5, 6, 7, 8, 9,10]  
необходимо написать программу, которая выведет в консоль все чётные числа. 
*/

public class EvenNumbers {
    public static void main(String[] args) {

// Берем числовой массив
        int[] arrayOfNumbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

// Выводим четные числа
        System.out.println("Чётные числа:");
        for (int number: arrayOfNumbers) {
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }
        }
    }
}