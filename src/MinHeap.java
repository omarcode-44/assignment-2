import java.util.Arrays;

public class MinHeap {
    private int[] heap;
    private int size;

    // Конструктор: принимает обычный массив и превращает его в кучу
    public MinHeap(int[] array) {
        this.heap = Arrays.copyOf(array, array.length);
        this.size = array.length;
        buildMinHeap(); // Запускаем построение кучи
    }

    // Метод, который строит Min-Heap снизу вверх
    private void buildMinHeap() {
        // Начинаем с последнего родителя (size / 2 - 1) и идем к корню (0)
        for (int i = (size / 2) - 1; i >= 0; i--) {
            minHeapify(i);
        }
    }

    // Тот самый метод heapify (проталкивание элемента вниз)
    private void minHeapify(int index) {
        int leftChild = 2 * index + 1;  // Индекс левого ребенка
        int rightChild = 2 * index + 2; // Индекс правого ребенка
        int smallest = index;           // Изначально считаем родителя самым маленьким

        // Если левый ребенок меньше текущего самого маленького — запоминаем его
        if (leftChild < size && heap[leftChild] < heap[smallest]) {
            smallest = leftChild;
        }

        // Если правый ребенок еще меньше — запоминаем его
        if (rightChild < size && heap[rightChild] < heap[smallest]) {
            smallest = rightChild;
        }

        // Если кто-то из детей оказался меньше родителя
        if (smallest != index) {
            // Меняем их местами в массиве
            int swap = heap[index];
            heap[index] = heap[smallest];
            heap[smallest] = swap;

            // Рекурсивно опускаемся ниже, чтобы проверить новую позицию элемента
            minHeapify(smallest);
        }
    }

    // Метод для удобного вывода массива в консоль
    public void printHeap() {
        System.out.println(Arrays.toString(heap));
    }

    public static void main(String[] args) {
        // Произвольный тестовый массив
        int[] data = {41, 77, 74, 22, 44, 12, 37};

        MinHeap myHeap = new MinHeap(data);

        System.out.print("Массив после buildMinHeap: ");
        myHeap.printHeap();
    }
}