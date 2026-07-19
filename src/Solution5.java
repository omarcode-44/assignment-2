import java.util.Scanner;

public class Solution5 {
    public static int countStudentsUnableToEat(int[] students, int[] samsas) {
        int circularCount = 0; // Счётчик тех, кто хочет круглую самсу (0)
        int squareCount = 0;   // Счётчик тех, кто хочет квадратную самсу (1)

        // 1. Считаем предпочтения всех студентов
        for (int student : students) {
            if (student == 0) {
                circularCount++;
            } else {
                squareCount++;
            }
        }

        // 2. Идём сверху вниз по стопке с самсой
        for (int samsa : samsas) {
            if (samsa == 0) {
                // Если лежит круглая самса и её кто-то хочет — отдаём
                if (circularCount > 0) {
                    circularCount--;
                } else {
                    // ТУПИК: Сверху лежит круглая самса, а её никто из очереди уже не хочет
                    break;
                }
            } else {
                // Если лежит квадратная самса и её кто-то хочет — отдаём
                if (squareCount > 0) {
                    squareCount--;
                } else {
                    // ТУПИК: Сверху лежит квадратная самса, а все в очереди хотят круглую
                    break;
                }
            }
        }

        // 3. Все оставшиеся студенты останутся голодными
        return circularCount + squareCount;
    }

    public static void main(String[] args) {
        // Тестовый пример из задания
        int[] students = {1, 1, 1, 0, 0, 1};
        int[] samsas = {1, 0, 0, 0, 1, 1};

        int result = countStudentsUnableToEat(students, samsas);
        System.out.println(result); // Должно вывести 3
    }
}
