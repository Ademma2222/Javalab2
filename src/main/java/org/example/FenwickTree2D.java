package org.example;
public class FenwickTree2D {
    private final int[][] tree;
    private final int rows;
    private final int cols;
    private final int[][] originalMatrix;
    public FenwickTree2D(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            throw new IllegalArgumentException("Матрица не может быть пустой");
        }
        this.rows = matrix.length;
        this.cols = matrix[0].length;
        this.tree = new int[rows + 1][cols + 1];
        this.originalMatrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(matrix[i], 0, originalMatrix[i], 0, cols);
        }
        build(matrix);
    }
    private void build(int[][] matrix) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int ii = i + 1;
                int jj = j + 1;
                while (ii <= rows) {
                    int tempJ = jj;
                    while (tempJ <= cols) {
                        tree[ii][tempJ] += originalMatrix[i][j];
                        tempJ += tempJ & -tempJ;
                    }
                    ii += ii & -ii;
                }
            }
        }
    }
    public void update(int row, int col, int delta) {
        int i = row + 1;
        int j = col + 1;
        originalMatrix[row][col] += delta;
        while (i <= rows) {
            int tempJ = j;
            while (tempJ <= cols) {
                tree[i][tempJ] += delta;
                tempJ += tempJ & -tempJ;
            }
            i += i & -i;
        }
    }
    public void set(int row, int col, int value) {
        int delta = value - originalMatrix[row][col];
        update(row, col, delta);
    }
    public int prefixSum(int row, int col) {
        int sum = 0;
        int i = row + 1;
        int j = col + 1;
        while (i > 0) {
            int tempJ = j;
            while (tempJ > 0) {
                sum += tree[i][tempJ];
                tempJ -= tempJ & -tempJ;
            }
            i -= i & -i;
        }
        return sum;
    }
    public int rectangleSum(int row1, int col1, int row2, int col2) {
        return prefixSum(row2, col2)
                - prefixSum(row1 - 1, col2)
                - prefixSum(row2, col1 - 1)
                + prefixSum(row1 - 1, col1 - 1);
    }
    public int get(int row, int col) {
        return originalMatrix[row][col];
    }
    public int getRows() {
        return rows;
    }
    public int getCols() {
        return cols;
    }
    public void printTreeDetails() {
        System.out.println("\nДЕТАЛЬНАЯ ИНФОРМАЦИЯ О 2D ДЕРЕВЕ ФЕНВИКА");
        System.out.println("Исходная матрица (0-индексация):");
        printMatrix(originalMatrix, false);
        System.out.println("\nДерево Фенвика (1-индексация):");
        printMatrix(tree, true);
        System.out.println("\nПодробная информация:");
        System.out.println("T[i][j] покрывает прямоугольник [(i-LSB(i)+1)-1, (j-LSB(j)+1)-1] до [i-1, j-1]");
        System.out.println("\nПримеры покрытия:");
        System.out.println("T[2][2] покрывает: [0,0] до [1,1]");
        System.out.println("T[2][3] покрывает: [0,2] до [1,2]");
        System.out.println("T[3][2] покрывает: [2,0] до [2,1]");
        System.out.println("T[3][3] покрывает: [2,2] до [2,2]");
    }
    public void printTree() {
        System.out.println("\nИсходная матрица:");
        printMatrix(originalMatrix, false);
        System.out.println("Дерево Фенвика:");
        printMatrix(tree, true);
    }
    private void printMatrix(int[][] matrix, boolean isTree) {
        int startRow = isTree ? 1 : 0;
        int startCol = isTree ? 1 : 0;
        int endRow = isTree ? rows : rows - 1;
        int endCol = isTree ? cols : cols - 1;
        System.out.print("     ");
        for (int j = startCol; j <= endCol; j++) {
            System.out.printf("%4d", j);
        }
        System.out.println();
        System.out.print("     ");
        for (int j = startCol; j <= endCol; j++) {
            System.out.print("----");
        }
        System.out.println();
        for (int i = startRow; i <= endRow; i++) {
            System.out.printf("%2d | ", i);
            for (int j = startCol; j <= endCol; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}