package Task;

import java.util.InputMismatchException;
import java.util.Scanner;

public class T2_3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        byte[] array = null;
        long sum = 0;

        try {
            // Ввод размера массива
            System.out.print("Введите размер массива: ");
            int size = scanner.nextInt();

            if (size <= 0) {
                throw new IllegalArgumentException("Размер массива должен быть положительным");
            }

            array = new byte[size];

            // Ввод элементов массива
            System.out.println("Введите элементы массива (от -128 до 127):");
            for (int i = 0; i < size; i++) {
                System.out.print("Элемент [" + i + "]: ");

                if (!scanner.hasNextByte()) {
                    throw new NumberFormatException("Введённое значение выходит за пределы типа byte (-128..127)");
                }
                array[i] = scanner.nextByte();
            }

            // Вычисление суммы
            for (byte num : array) {
                // Проверка на переполнение при сложении
                if (sum + num > Byte.MAX_VALUE * 10L) {
                    throw new ArithmeticException("Возможно переполнение при суммировании");
                }
                sum += num;
            }

            // Проверка на переполнение итоговой суммы
            if (sum > Byte.MAX_VALUE || sum < Byte.MIN_VALUE) {
                System.out.println("Внимание: Сумма " + sum + " выходит за пределы типа byte!");
            }

            System.out.println("Сумма элементов массива: " + sum);

            // Демонстрация приведения к byte (с потерей данных)
            byte byteSum = (byte) sum;
            if (byteSum != sum) {
                System.out.println("При приведении к byte получается: " + byteSum + " (произошла потеря данных)");
            }

        } catch (InputMismatchException e) {
            System.err.println("Ошибка: Введена строка вместо числа!");
            scanner.nextLine(); // очистка буфера
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: " + e.getMessage());
        } catch (ArithmeticException e) {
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
