package org.example;
import java.util.Scanner;

public class Main {
    private static FenwickTree tree;
    private static FenwickTree2D tree2d;
    private static Scanner scanner;
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        System.out.println("ДЕМОНСТРАЦИЯ ДЕРЕВА ФЕНВИКА\n");
        showMainMenu();
        scanner.close();
    }
    private static void showMainMenu() {
        while (true) {
            System.out.println("\nГЛАВНОЕ МЕНЮ");
            System.out.println("1. Работа с 1D деревом Фенвика");
            System.out.println("2. Работа с 2D деревом Фенвика");
            System.out.println("3. Демонстрация всех функций");
            System.out.println("0. Выход");
            System.out.print("Выберите опцию: ");
            int choice = readIntInput();
            switch (choice) {
                case 1 -> workWith1DTree();
                case 2 -> workWith2DTree();
                case 3 -> demonstrateAllFunctions();
                case 0 -> {
                    System.out.println("До свидания");
                    return;
                }
                default -> System.out.println("Неверный выбор");
            }
        }
    }
    private static void workWith1DTree() {
        if (tree == null) {
            System.out.print("Введите размер массива: ");
            int size = readIntInput(1, 1000);
            int[] array = new int[size];
            System.out.println("Введите элементы массива:");
            for (int i = 0; i < size; i++) {
                System.out.print("Элемент [" + i + "]: ");
                array[i] = readIntInput();
            }
            tree = new FenwickTree(array);
            System.out.println("Дерево Фенвика построено");
            tree.printTreeDetails();
        }
        while (true) {
            System.out.println("\n1D ДЕРЕВО ФЕНВИКА");
            System.out.println("Текущий массив: " + getArrayString());
            System.out.println("1. Префиксная сумма (дерево) - сумма от начала до индекса");
            System.out.println("2. Сумма на отрезке (дерево) - сумма между двумя индексами");
            System.out.println("3. Обновить элемент (массив+дерево) - добавить значение к элементу");
            System.out.println("4. Установить значение элемента (массив+дерево) - заменить элемент");
            System.out.println("5. Получить значение элемента (массив) - прочитать элемент массива");
            System.out.println("6. Бинарный поиск (дерево) - найти индекс по сумме");
            System.out.println("7. Показать размер (дерево)");
            System.out.println("8. Показать LSB числа (вспомогательная)");
            System.out.println("9. Показать дерево (кратко)");
            System.out.println("10. Показать дерево (детально)");
            System.out.println("0. Назад в главное меню");
            System.out.print("Выберите опцию: ");
            int choice = readIntInput();
            switch (choice) {
                case 1 -> calculatePrefixSum();
                case 2 -> calculateRangeSum();
                case 3 -> updateElement();
                case 4 -> setElement();
                case 5 -> getElement();
                case 6 -> binarySearch();
                case 7 -> showSize();
                case 8 -> showLSB();
                case 9 -> tree.printTree();
                case 10 -> tree.printTreeDetails();
                case 0 -> { return; }
                default -> System.out.println("Неверный выбор");
            }
        }
    }
    private static void workWith2DTree() {
        if (tree2d == null) {
            System.out.print("Введите количество строк: ");
            int rows = readIntInput(1, 10);
            System.out.print("Введите количество столбцов: ");
            int cols = readIntInput(1, 10);
            int[][] matrix = new int[rows][cols];
            System.out.println("Введите элементы матрицы:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print("Элемент [" + i + "][" + j + "]: ");
                    matrix[i][j] = readIntInput();
                }
            }
            tree2d = new FenwickTree2D(matrix);
            System.out.println("2D Дерево Фенвика построено");
            tree2d.printTreeDetails();
        }
        while (true) {
            System.out.println("\n2D ДЕРЕВО ФЕНВИКА");
            System.out.println("Размер: " + tree2d.getRows() + "x" + tree2d.getCols());
            System.out.println("1. Префиксная сумма (дерево) - сумма от [0,0] до [row,col]");
            System.out.println("2. Сумма прямоугольника (дерево) - сумма в прямоугольнике");
            System.out.println("3. Обновить элемент (массив+дерево) - добавить значение");
            System.out.println("4. Установить значение элемента (массив+дерево) - заменить элемент");
            System.out.println("5. Получить значение элемента (массив) - прочитать элемент");
            System.out.println("6. Показать дерево (кратко)");
            System.out.println("7. Показать дерево (детально)");
            System.out.println("0. Назад в главное меню");
            System.out.print("Выберите опцию: ");

            int choice = readIntInput();

            switch (choice) {
                case 1 -> calculate2DPrefixSum();
                case 2 -> calculate2DRectangleSum();
                case 3 -> update2DElement();
                case 4 -> set2DElement();
                case 5 -> get2DElement();
                case 6 -> tree2d.printTree();
                case 7 -> tree2d.printTreeDetails();
                case 0 -> { return; }
                default -> System.out.println("Неверный выбор");
            }
        }
    }
    private static int read1DIndex() {
        System.out.print("Введите индекс (0-" + (tree.size() - 1) + "): ");
        return readIntInput(0, tree.size() - 1);
    }
    private static void calculatePrefixSum() {
        if (tree == null) {
            System.out.println("Ошибка, сначала создайте дерево.");
            return;
        }
        int index = read1DIndex();
        int result = tree.prefixSum(index);
        System.out.println("Префиксная сумма [0, " + index + "] = " + result);
        printOperationSource("дерева Фенвика");
        tree.printTree();
    }
    private static void calculateRangeSum() {
        if (tree == null) {
            System.out.println("Ошибка, сначала создайте дерево.");
            return;
        }
        System.out.print("Введите левую границу (0-" + (tree.size() - 1) + "): ");
        int left = readIntInput(0, tree.size() - 1);
        System.out.print("Введите правую границу (" + left + "-" + (tree.size() - 1) + "): ");
        int right = readIntInput(left, tree.size() - 1);

        int result = tree.rangeSum(left, right);
        System.out.println("Сумма на отрезке [" + left + ", " + right + "] = " + result);
        printOperationSource("дерева Фенвика");
        tree.printTree();
    }
    private static void updateElement() {
        if (tree == null) {
            System.out.println("Ошибка, сначала создайте дерево.");
            return;
        }
        int index = read1DIndex();
        System.out.print("Введите значение для добавления к текущему: ");
        int delta = readIntInput();

        int oldValue = tree.get(index);
        tree.update(index, delta);
        System.out.println("Элемент [" + index + "] обновлен: " + oldValue + " → " + tree.get(index));
        printOperationSource("массива и дерева Фенвика");
        tree.printTree();
    }
    private static void setElement() {
        if (tree == null) {
            System.out.println("Ошибка, сначала создайте дерево.");
            return;
        }
        int index = read1DIndex();
        System.out.print("Введите новое значение (замена): ");
        int value = readIntInput();
        int oldValue = tree.get(index);
        tree.set(index, value);
        System.out.println("Элемент [" + index + "] установлен: " + oldValue + " → " + value);
        printOperationSource("массива и дерева Фенвика");
        tree.printTree();
    }
    private static void getElement() {
        if (tree == null) {
            System.out.println("Ошибка, сначала создайте дерево.");
            return;
        }
        int index = read1DIndex();
        int value = tree.get(index);
        System.out.println("Элемент массива [" + index + "] = " + value);
        printOperationSource("исходного массива");
    }
    private static void binarySearch() {
        if (tree == null) {
            System.out.println("Ошибка, сначала создайте дерево.");
            return;
        }
        System.out.println("БИНАРНЫЙ ПОИСК ПО ПРЕФИКСНЫМ СУММАМ");
        System.out.println("Находит первый индекс i, где сумма A[0]+A[1]+...+A[i] ≥ целевой суммы");
        System.out.print("\nВведите целевую сумму для поиска: ");
        int target = readIntInput();
        int result = tree.lowerBoundZeroIndexed(target);
        int prefixSumAtResult = tree.prefixSum(result);
        System.out.println("\nРезультат поиска:");
        System.out.println("Найден индекс: " + result);
        System.out.println("Префиксная сумма до этого индекса: " + prefixSumAtResult);
        System.out.println("Элемент в этом индексе: " + tree.get(result));
        tree.printTree();
    }
    private static void showSize() {
        if (tree == null) {
            System.out.println("Ошибка, сначала создайте дерево.");
            return;
        }
        System.out.println("Размер дерева: " + tree.size());
        System.out.println("Дерево построено: " + tree.isBuilt());
        tree.printTree();
    }
    private static void showLSB() {
        System.out.print("Введите число для вычисления LSB: ");
        int number = readIntInput();
        int lsb = tree.getLSB(number);
        System.out.println("LSB(" + number + ") = " + lsb);
        System.out.println("Бинарно: " + Integer.toBinaryString(number) + " & " +
                Integer.toBinaryString(-number) + " = " + Integer.toBinaryString(lsb));
    }
    private static void calculate2DPrefixSum() {
        if (tree2d == null) {
            System.out.println("Ошибка, сначала создайте дерево.");
            return;
        }
        int[] coords = read2DCoordinates();
        int row = coords[0];
        int col = coords[1];
        int result = tree2d.prefixSum(row, col);
        System.out.println("Префиксная сумма [0,0] до [" + row + "," + col + "] = " + result);
        printOperationSource("дерева Фенвика");
        tree2d.printTree();
    }
    private static void calculate2DRectangleSum() {
        System.out.println("Введите координаты верхнего левого угла:");
        int row1 = readCoordinate("Строка", 0, tree2d.getRows() - 1);
        int col1 = readCoordinate("Столбец", 0, tree2d.getCols() - 1);
        System.out.println("Введите координаты нижнего правого угла:");
        int row2 = readCoordinate("Строка", row1, tree2d.getRows() - 1);
        int col2 = readCoordinate("Столбец", col1, tree2d.getCols() - 1);
        int result = tree2d.rectangleSum(row1, col1, row2, col2);
        System.out.println("Сумма прямоугольника [" + row1 + "," + col1 + "] до [" + row2 + "," + col2 + "] = " + result);
        System.out.println("(Результат получен из дерева Фенвика)");
        tree2d.printTree();
    }
    private static void update2DElement() {
        int[] coords = read2DCoordinates();
        int row = coords[0];
        int col = coords[1];
        System.out.print("Введите значение для добавления: ");
        int delta = readIntInput();
        tree2d.update(row, col, delta);
        System.out.println("Элемент [" + row + "][" + col + "] обновлен на " + delta);
        printOperationSource("матрицы и дерева Фенвика");
        tree2d.printTree();
    }
    private static void set2DElement() {
        int[] coords = read2DCoordinates();
        int row = coords[0];
        int col = coords[1];
        System.out.print("Введите новое значение: ");
        int value = readIntInput();
        int oldValue = tree2d.get(row, col);
        tree2d.set(row, col, value);
        System.out.println("Элемент [" + row + "][" + col + "] установлен: " + oldValue + " → " + value);
        printOperationSource("матрицы и дерева Фенвика");
        tree2d.printTree();
    }
    private static void get2DElement() {
        int[] coords = read2DCoordinates();
        int row = coords[0];
        int col = coords[1];
        int value = tree2d.get(row, col);
        System.out.println("Элемент матрицы [" + row + "][" + col + "] = " + value);
        printOperationSource("исходной матрицы");
    }
    private static String getArrayString() {
        if (tree == null) return "не построен";
        StringBuilder sb = new StringBuilder("[");
        int displaySize = Math.min(tree.size(), 10);
        for (int i = 0; i < displaySize; i++) {
            sb.append(tree.get(i));
            if (i < displaySize - 1) sb.append(", ");
        }
        if (tree.size() > 10) sb.append(", ...");
        sb.append("]");
        return sb.toString();
    }
    private static int readCoordinate(String coordinateName, int min, int max) {
        System.out.print(coordinateName + " (" + min + "-" + max + "): ");
        return readIntInput(min, max);
    }
    private static int[] read2DCoordinates() {
        System.out.print("Введите строку (0-" + (tree2d.getRows() - 1) + "): ");
        int row = readIntInput(0, tree2d.getRows() - 1);
        System.out.print("Введите столбец (0-" + (tree2d.getCols() - 1) + "): ");
        int col = readIntInput(0, tree2d.getCols() - 1);
        return new int[]{row, col};
    }
    private static void printOperationSource(String source) {
        System.out.println("(Результат получен из " + source + ")");
    }
    private static int readIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка, введите целое число: ");
            }
        }
    }
    private static int readIntInput(int min, int max) {
        while (true) {
            int value = readIntInput();
            if (value >= min && value <= max) {
                return value;
            }
            System.out.print("Ошибка, введите число от " + min + " до " + max + ": ");
        }
    }
    private static void demonstrateAllFunctions() {
        System.out.println("\nДЕМОНСТРАЦИЯ ВСЕХ ФУНКЦИЙ");
        System.out.println("\n--- 1D Дерево Фенвика ---");
        int[] array = {2, 1, 1, 3, 2, 3, 4, 5, 6, 7, 8, 9};
        tree = new FenwickTree(array);
        System.out.println("Исходный массив: [2, 1, 1, 3, 2, 3, 4, 5, 6, 7, 8, 9]");
        tree.printTreeDetails();
        System.out.println("\n1. Префиксная сумма prefixSum(5):");
        System.out.println("   A[0]+A[1]+A[2]+A[3]+A[4]+A[5] = 2+1+1+3+2+3 = " + tree.prefixSum(5));
        System.out.println("\n2. Сумма на отрезке rangeSum(2, 7):");
        System.out.println("   A[2]+A[3]+A[4]+A[5]+A[6]+A[7] = 1+3+2+3+4+5 = " + tree.rangeSum(2, 7));
        System.out.println("\n3. Обновление элемента update(3, 2):");
        System.out.println("   Добавляем 2 к A[3] (было 3, стало 5)");
        tree.update(3, 2);
        tree.printTree();
        System.out.println("\n4. Установка значения set(0, 5):");
        System.out.println("   Заменяем A[0] на 5 (было 2)");
        tree.set(0, 5);
        tree.printTree();
        System.out.println("\n5. Бинарный поиск lowerBoundZeroIndexed(10):");
        System.out.println("   Ищем первый индекс где префиксная сумма ≥ 10");
        int searchResult = tree.lowerBoundZeroIndexed(10);
        System.out.println("   Результат: индекс " + searchResult);
        System.out.println("   Префиксная сумма: " + tree.prefixSum(searchResult));
        System.out.println("\n--- 2D Дерево Фенвика ---");
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        tree2d = new FenwickTree2D(matrix);
        tree2d.printTreeDetails();
        System.out.println("\n1. Префиксная сумма prefixSum(1, 1):");
        System.out.println("   Сумма от [0,0] до [1,1] = 1+2+4+5 = " + tree2d.prefixSum(1, 1));
        System.out.println("\n2. Сумма прямоугольника rectangleSum(0, 0, 1, 1):");
        System.out.println("   Сумма в [0,0]-[1,1] = 1+2+4+5 = " + tree2d.rectangleSum(0, 0, 1, 1));
        System.out.println("\n3. Обновление элемента update(0, 0, 2):");
        System.out.println("   Добавляем 2 к элементу [0,0] (было 1, стало 3)");
        tree2d.update(0, 0, 2);
        tree2d.printTree();
        System.out.println("\nДемонстрация завершена");
        tree = null;
        tree2d = null;
    }
}