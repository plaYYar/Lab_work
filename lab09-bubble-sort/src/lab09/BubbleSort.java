package lab09;

import java.util.Arrays;

/**
 * Сортировка массива методом пузырька.
 */
public class BubbleSort {
    public static void main(String[] args) {
        int[] array;
        if (args.length > 0) {
            array = new int[args.length];
            try {
                for (int i = 0; i < args.length; i++) {
                    array[i] = Integer.parseInt(args[i]);
                }
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: все аргументы должны быть целыми числами");
                return;
            }
        } else {
            array = new int[]{5, 2, 9, 1, 5, 6, -3, 0, 12, 4};
        }

        System.out.println("Исходный массив: " + Arrays.toString(array));
        int swaps = bubbleSort(array);
        System.out.println("Отсортированный массив: " + Arrays.toString(array));
        System.out.println("Количество обменов: " + swaps);
    }

    /**
     * Сортирует массив по возрастанию методом пузырька.
     *
     * @param array массив для сортировки (изменяется на месте)
     * @return количество выполненных обменов элементов
     */
    public static int bubbleSort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не задан");
        }
        int swaps = 0;
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            // После i проходов последние i элементов уже стоят на своих местах
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int tmp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = tmp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) {
                break; // массив уже отсортирован — дальше проходить не нужно
            }
        }
        return swaps;
    }
}
