import java.util.Scanner;
import java.util.ArrayDeque;

public class Solution3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextInt()) return;

        int n = in.nextInt(); // Количество операций
        ArrayDeque<Integer> shelf = new ArrayDeque<>(); // Двусторонняя очередь для полки

        for (int i = 0; i < n; i++) {
            int command = in.nextInt();

            if (command == 1) {
                int disk = in.nextInt();
                shelf.addFirst(disk); // Кладём на левый край
            } else if (command == 2) {
                int disk = in.nextInt();
                shelf.addLast(disk);  // Кладём на правый край
            } else if (command == 3) {
                // Забираем с левого края и сразу печатаем его номер
                System.out.println(shelf.removeFirst());
            } else if (command == 4) {
                // Забираем с правого края и сразу печатаем его номер
                System.out.println(shelf.removeLast());
            }
        }
        in.close();
    }
}