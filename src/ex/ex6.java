package ex;

import java.util.Random;

public class ex6 {
    public static void main(String[] args) {
        int[][] original = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        Random rand = new Random();
        int rowToDel = rand.nextInt(original.length);
        int colToDel = rand.nextInt(original[0].length);

        System.out.println("Исходная матрица:");
        printMatr(original);
        System.out.println("Удалянм строку " + rowToDel + " и колонку " + colToDel);

        int[][] reduced = new int[original.length - 1][original[0].length - 1];
        int newRow = 0;

        for (int i = 0; i < original.length; i++) {
            if (i == rowToDel) {
                continue;
            }

            int newCol = 0;
            for (int j = 0; j < original[0].length; j++) {
                if (j == colToDel) {
                    continue;
                }

                reduced[newRow][newCol] = original[i][j];
                newCol++;
            }
            newRow++;
        }

        System.out.println("Обрезанная матрица:");
        printMatr(reduced);
    }

    static void printMatr(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
