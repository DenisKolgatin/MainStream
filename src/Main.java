import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> intList = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);
        ArrayList<Integer> numbers = new ArrayList<>(intList);

        // 1. Отфильтровать положительные числа
        ArrayList<Integer> positive = new ArrayList<>();
        for (Integer num : numbers) {
            if (num > 0) {
                positive.add(num);
            }
        }

        // 2. Среди положительных найти четные
        ArrayList<Integer> evenPositive = new ArrayList<>();
        for (Integer num : positive) {
            if (num % 2 == 0) {
                evenPositive.add(num);
            }
        }

        // 3. Отсортировать по возрастанию
        Collections.sort(evenPositive);

        // 4. Вывести результат
        for (Integer num : evenPositive) {
            System.out.println(num);
        }
    }
}
