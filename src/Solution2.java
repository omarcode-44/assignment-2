import java.util.Scanner;
import java.util.ArrayList;

public class Solution2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1. Читаем начальное количество элементов в списке
        int n = in.nextInt();

        // 2. Создаем ArrayList и заполняем его начальными числами
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(in.nextInt());
        }

        // 3. Читаем количество запросов Q
        int q = in.nextInt();

        // 4. Крутим цикл Q раз, чтобы обработать каждую команду
        for (int i = 0; i < q; i++) {
            String type = in.next(); // Читаем саму команду ("Insert" или "Delete")

            if (type.equals("Insert")) {
                int index = in.nextInt(); // Куда вставить
                int value = in.nextInt(); // Что вставить

                // Встроенный метод ArrayList сам раздвинет элементы
                list.add(index, value);

            } else if (type.equals("Delete")) {
                int index = in.nextInt(); // Откуда удалить

                // Встроенный метод удаляет элемент и сдвигает остальные влево
                list.remove(index);
            }
        }

        // 5. Выводим измененный список в одну строку через пробел
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + (i == list.size() - 1 ? "" : " "));
        }

        in.close(); // Закрываем сканер
    }
}
