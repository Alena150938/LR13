package Task;

import java.util.InputMismatchException;
import java.util.Scanner;

public class T2_2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Ввод размеров матрицы
            System.out.print("Введите количество строк: ");
            int rows = scanner.nextInt();
            System.out.print("Введите количество столбцов: ");
            int cols = scanner.nextInt();

            if (rows <= 0 || cols <= 0) {
                throw new IllegalArgumentException("Размеры матрицы должны быть положительными");
            }

            int[][] matrix = new int[rows][cols];

            // Заполнение матрицы
            System.out.println("Введите элементы матрицы:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print("Matrix[" + i + "][" + j + "]: ");
                    matrix[i][j] = scanner.nextInt();
                }
            }

            // Вывод матрицы
            System.out.println("\nИсходная матрица:");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.print(matrix[i][j] + "\t");
                }
                System.out.println();
            }

            // Ввод номера столбца для вывода
            System.out.print("\nВведите номер столбца для вывода (от 0 до " + (cols - 1) + "): ");
            int columnNumber = scanner.nextInt();

            if (columnNumber < 0 || columnNumber >= cols) {
                throw new ArrayIndexOutOfBoundsException("Столбца с номером " + columnNumber + " не существует");
            }

            // Вывод столбца
            System.out.println("\nСтолбец " + columnNumber + ":");
            for (int i = 0; i < rows; i++) {
                System.out.println("Строка " + i + ": " + matrix[i][columnNumber]);
            }

        } catch (InputMismatchException e) {
            System.err.println("Ошибка: Введена строка вместо числа!");
            scanner.nextLine(); // очистка буфера
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Ошибка: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Неизвестная ошибка: " + e.getMessage());
        } finally {
            System.out.println("\nПрограмма завершена.");
            scanner.close();
        }
    }
}
