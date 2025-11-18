package org.example;

public class FenwickTree {
    private int[] tree;
    private int[] originalArray;
    private boolean isBuilt;
    private int size;
    private static final int MIN_ARRAY_SIZE = 1;
    private static final int MAX_ARRAY_SIZE = 111111; /*обход переполнения*/
    public FenwickTree(int[] arr) {
        build(arr);
    }
    public void build(int[] arr) {
        validateArray(arr);
        this.size = arr.length;
        this.originalArray = new int[size];
        this.tree = new int[size + 1];
        this.isBuilt = true;
        for (int i = 0; i < size; i++) {
            update(i, arr[i]);
        }
    }
    public void update(int index, int delta) {
        validateTreeState();
        validateIndex(index);
        int k = index + 1;
        originalArray[index] += delta;
        while (k <= size) {
            tree[k] += delta;
            k += k & -k;
        }
    }
    public void set(int index, int value) {
        validateTreeState();
        validateIndex(index);
        int delta = value - originalArray[index];
        update(index, delta);
    }
    public int prefixSum(int index) {
        validateTreeState();
        validateIndex(index);
        int k = index + 1;
        int sum = 0;
        while (k > 0) {
            sum += tree[k];
            k -= k & -k;
        }
        return sum;
    }
    public int rangeSum(int left, int right) {
        validateTreeState();
        validateRangeIndices(left, right);
        if (left == 0) {
            return prefixSum(right);
        } else {
            return prefixSum(right) - prefixSum(left - 1);
        }
    }
    public int lowerBound(int targetSum) {
        validateTreeState();
        if (targetSum <= 0) return 0;
        int k = 0;
        int bitMask = highestOneBit(size);
        for (; bitMask > 0; bitMask >>= 1) {
            int nextK = k + bitMask;
            if (nextK <= size && tree[nextK] <= targetSum - 1) {
                targetSum -= tree[nextK];
                k = nextK;
            }
        }
        return k + 1;
    }
    public int lowerBoundZeroIndexed(int targetSum) {
        int result = lowerBound(targetSum);
        return Math.min(result - 1, size - 1);
    }
    public int get(int index) {
        validateTreeState();
        validateIndex(index);
        return originalArray[index];
    }
    public int size() {
        validateTreeState();
        return size;
    }
    public boolean isBuilt() {
        return isBuilt;
    }
    public int getLSB(int number) {
        return number & -number;
    }
    public void printTreeDetails() {
        if (!isBuilt) {
            System.out.println("Дерево не построено!");
            return;
        }
        System.out.println("\nДЕТАЛЬНАЯ ИНФОРМАЦИЯ О ДЕРЕВЕ ФЕНВИКА");
        System.out.println("Исходный массив A (0-индексация):");
        printArrayWithIndices(originalArray, 0, size - 1);
        System.out.println("\nДерево Фенвика T (1-индексация):");
        printArrayWithIndices(tree, 1, size);
        System.out.println("\nПодробная информация по элементам дерева:");
        System.out.println("T[i] | LSB | Отрезок | Элементы | Сумма");
        System.out.println("-----|-----|---------|----------|------");
        for (int i = 1; i <= size; i++) {
            int lsb = getLSB(i);
            int start = i - lsb + 1;
            int start0 = start - 1;
            int end0 = i- 1;
            System.out.printf("T[%-2d] | %-3d | [%d,%d]   | ", i, lsb, start, i);
            if (start == i) {
                System.out.printf("A[%-4d] | ", start0);
            } else {
                System.out.printf("A[%d..%-1d] | ", start0, end0);
            }
            System.out.printf("%d\n", tree[i]);
        }
        System.out.println("\nПрефиксные суммы для проверки:");
        printArrayWithIndicesPrefix();
    }
    public void printTree() {
        if (!isBuilt) {
            System.out.println("Дерево не построено!");
            return;
        }
        System.out.println("\nИсходный массив: " + formatArray(originalArray, 0, originalArray.length));
        System.out.println("Дерево Фенвика:  " + formatArray(tree, 1, tree.length));
    }
    private void printArrayWithIndices(int[] arr, int startIndex, int endIndex) {
        System.out.print("Индекс:   ");
        for (int i = startIndex; i <= endIndex; i++) {
            System.out.printf("%-3d", i);
        }
        System.out.print("\nЗначение: ");
        for (int i = startIndex; i <= endIndex; i++) {
            System.out.printf("%-3d", arr[i]);
        }
        System.out.println();
    }
    private void printArrayWithIndicesPrefix() {
        System.out.print("Индекс:   ");
        for (int i = 0; i < size; i++) {
            System.out.printf("%-3d", i);
        }
        System.out.print("\nPrefix:   ");
        for (int i = 0; i < size; i++) {
            System.out.printf("%-3d", prefixSum(i));
        }
        System.out.println();
    }
    private String formatArray(int[] arr, int start, int end) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = start; i < end; i++) {
            sb.append(arr[i]);
            if (i < end - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
    private int highestOneBit(int n) {
        n |= (n >> 1);
        n |= (n >> 2);
        n |= (n >> 4);
        n |= (n >> 8);
        n |= (n >> 16);
        return n - (n >>> 1);
    }
    private void validateArray(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Массив не может быть пуст");
        }
        if (arr.length < MIN_ARRAY_SIZE) {
            throw new IllegalArgumentException("Размер массива слишком мал: " + arr.length);
        }
        if (arr.length > MAX_ARRAY_SIZE) {
            throw new IllegalArgumentException("Размер массива слишком велик: " + arr.length);
        }
    }
    private void validateTreeState() {
        if (!isBuilt) {
            throw new IllegalStateException("Дерево не было построено");
        }
    }
    private void validateIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Индекс вне границ: " + index);
        }
    }
    private void validateRangeIndices(int left, int right) {
        if (left < 0 || right >= size || left > right) {
            throw new IllegalArgumentException(
                    String.format("Некорректный диапазон [%d, %d]", left, right)
            );
        }
    }
}