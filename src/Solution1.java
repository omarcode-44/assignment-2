import java.util.Scanner;
import java.util.ArrayList;

public class Solution1 {
    public static void main(String[] args) {
        // Создаем Scanner для чтения данных из консоли (System.in)
        Scanner in = new Scanner(System.in);

        // n — это количество строк, которые нам введут
        int n = in.nextInt();

        // Создаем динамическую 2D структуру: список, внутри которого лежат другие списки
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();

        // Цикл для чтения каждой из n строк
        for (int i = 0; i < n; i++) {
            int d = in.nextInt(); // Число d показывает, сколько элементов в этой строке

            ArrayList<Integer> currentLine = new ArrayList<>(); // Создаем отдельный список для текущей строки
            for (int j = 0; j < d; j++) {
                currentLine.add(in.nextInt()); // Читаем сами числа и добавляем в строку
            }
            lines.add(currentLine); // Добавляем готовую строку в наш общий список lines
        }

        // q — это количество запросов (вопросов от пользователя)
        int q = in.nextInt();

        // Обрабатываем каждый запрос
        for (int i = 0; i < q; i++) {
            int x = in.nextInt(); // Номер строки (пользователь считает с 1)
            int y = in.nextInt(); // Позиция элемента в строке (тоже с 1)

            // Защита от выхода за границы (Валидация индексов)
            // 1. Проверяем, существует ли строка с номером x
            // 2. Проверяем, есть ли в строке (x - 1) элемент на позиции (y - 1)
            if (x <= lines.size() && y <= lines.get(x - 1).size()) {
                // Если всё ок, выводим число. Вычитаем 1, так как в Java индексы с нуля!
                System.out.println(lines.get(x - 1).get(y - 1));
            } else {
                // Если такой позиции нет — выводим ошибку, как требует условие
                System.out.println("ERROR!");
            }
        }

        in.close(); // Закрываем сканер для экономии ресурсов
    }
}