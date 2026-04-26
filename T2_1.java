package Task;

import java.util.InputMismatchException;
import java.util.Scanner;

public class T2_1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = null;

        try {
            // Ввод размера массива
            System.out.print("Введите размер массива: ");
            int size = scanner.nextInt();

            if (size <= 0) {
                throw new IllegalArgumentException("Размер массива должен быть положительным");
            }

            array = new int[size];

            // Ввод элементов массива
            System.out.println("Введите элементы массива (целые числа):");
            for (int i = 0; i < size; i++) {
                System.out.print("Элемент [" + i + "]: ");
                array[i] = scanner.nextInt();
            }

            // Вычисление среднего арифметического положительных элементов
            int sum = 0;
            int count = 0;

            for (int num : array) {
                if (num > 0) {
                    sum += num;
                    count++;
                }
            }

            if (count == 0) {
                throw new ArithmeticException("В массиве нет положительных элементов");
            }

            double average = (double) sum / count;
            System.out.println("Среднее значение положительных элементов: " + average);

        } catch (InputMismatchException e) {
            System.err.println("Ошибка: Введена строка вместо числа!");
            scanner.nextLine(); // очистка буфера
        } catch (ArithmeticException e) {
            System.err.println("Ошибка: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Неизвестная ошибка: " + e.getMessage());
        } finally {
            System.out.println("Программа завершена.");
            scanner.close();
        }
    }
}
