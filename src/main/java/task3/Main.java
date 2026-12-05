package task3;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] input = {5, -2, 9, 1, 5};

        ArraySorter sorter = new BubbleSorter(input, true);
        ArraySorter[] sorters = {
                sorter,
                new SelectionSorter(input, false)
        };

        System.out.println("Предметная область: сортировка массивов целых чисел.");
        System.out.println("Исходный массив: " + Arrays.toString(input));
        System.out.println("Сортировщики и результаты:");
        for (ArraySorter current : sorters) {
            System.out.println(current + " -> " + Arrays.toString(current.sort()));
        }

        ArraySorter sameSorter = new BubbleSorter(input, true);
        System.out.println("Первый сортировщик равен такому же: " + sorter.equals(sameSorter));
        System.out.println("hashCode первого сортировщика: " + sorter.hashCode());
        System.out.println("hashCode равного сортировщика: " + sameSorter.hashCode());

        System.out.println("""
                Инкапсуляция: массив и настройки закрыты в классах; входной массив копируется.
                Наследование: BubbleSorter и SelectionSorter наследуют ArraySorter.
                Переопределение: каждый класс реализует свой sort(), а также equals/hashCode/toString.
                Полиморфизм: один цикл вызывает sort() через ссылку типа ArraySorter.
                """);
    }
}
