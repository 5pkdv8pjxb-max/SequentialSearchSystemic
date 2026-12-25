import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    static final int SIZE = 1000;
    static final int MAX_VALUE = 10000;
    static final int DIVISOR = 21;
    static final int NONE = MAX_VALUE + 1;

    static int findMin(Scanner file) {
        int min = NONE, min3 = NONE, min7 = NONE, min21 = NONE;
        int result = Integer.MAX_VALUE;

        // Первое число может быть размером последовательности
        int first = file.nextInt();
        for (int i = 1; i <= SIZE; i++) {
            int number;
            if (i == SIZE && !file.hasNext()) {
                number = first;
            } else {
                if (i == SIZE && first != SIZE) {
                    throw new IllegalArgumentException("Лишние числа в файле");
                }
                number = file.nextInt();
            }

            if (number < 0 || number > MAX_VALUE) {
                throw new IllegalArgumentException("Число вне диапазона от 0 до " + MAX_VALUE);
            }

            // Подбираем пару только из уже прочитанных чисел
            int partner = min21;
            if (number % DIVISOR == 0) partner = min;
            else if (number % 3 == 0) partner = min7;
            else if (number % 7 == 0) partner = min3;

            if (partner != NONE) {
                result = Math.min(result, number * partner);
            }

            min = Math.min(min, number);
            if (number % 3 == 0) min3 = Math.min(min3, number);
            if (number % 7 == 0) min7 = Math.min(min7, number);
            if (number % DIVISOR == 0) min21 = Math.min(min21, number);
        }
        if (file.hasNext()) throw new IllegalArgumentException("Лишние данные в файле");
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Введите путь к файлу: ");
        try (Scanner file = new Scanner(Path.of(input.nextLine().trim()))) {
            System.out.println("Минимальное произведение, кратное " + DIVISOR + ": " + findMin(file));
        } catch (IOException e) {
            System.out.println("Не удалось открыть файл");
        } catch (java.util.NoSuchElementException e) {
            System.out.println("В файле должно быть " + SIZE + " целых чисел");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
