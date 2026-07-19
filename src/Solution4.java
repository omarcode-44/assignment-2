import java.util.Stack;

public class Solution4 {

    // 1. Основная рекурсивная функция для опустошения стека
    public static void reverseStack(Stack<Integer> stack) {
        // Базовый случай: если стек пустой, останавливаемся
        if (stack.isEmpty()) {
            return;
        }

        // Достаем верхний элемент и запоминаем его в локальной памяти функции
        int top = stack.pop();

        // Рекурсивно вызываем этот же метод для оставшихся элементов
        reverseStack(stack);

        // Когда стек полностью опустел на самом глубоком шаге рекурсии,
        // начинаем вставлять запомненные элементы на самое дно
        insertAtBottom(stack, top);
    }

    // 2. Вспомогательная рекурсивная функция для вставки элемента на самое дно
    private static void insertAtBottom(Stack<Integer> stack, int element) {
        // Если стек пустой, то текущее дно — здесь. Просто пушим элемент.
        if (stack.isEmpty()) {
            stack.push(element);
            return;
        }

        // Если в стеке что-то есть, временно убираем верхний элемент
        int top = stack.pop();

        // Рекурсивно идём глубже, пока не дойдём до пустого дна
        insertAtBottom(stack, element);

        // Возвращаем убранный элемент обратно наверх
        stack.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        // Заполняем стек тестовыми данными из условия: 9 1 3 5 7
        stack.push(9);
        stack.push(1);
        stack.push(3);
        stack.push(5);
        stack.push(7);

        System.out.println("Исходный стек (верхний элемент справа): " + stack);

        // Переворачиваем
        reverseStack(stack);

        System.out.print("Результат реверса: ");
        // Выводим элементы, доставая их из стека
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
    }
}
