import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Solution {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Использование: java Solution <numbers_file>");
            return;
        }

        List<String> lines = Files.readAllLines(Paths.get(args[0]));
        List<Integer> numbers = new ArrayList<>();
        for (String line : lines) {
            numbers.add(Integer.parseInt(line.trim()));
        }

        if (numbers.isEmpty()) {
            System.out.println(0);
            return;
        }

        Collections.sort(numbers);
        int size = numbers.size();
        int medianValue;
        if (size % 2 == 1) {
            medianValue = numbers.get(size / 2);
        } else {
            medianValue = numbers.get(size / 2 - 1);
        }

        long totalMoves = 0;
        for (int num : numbers) {
            totalMoves += Math.abs(num - medianValue);
        }

        if (totalMoves > 20) {
            System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
        } else {
            System.out.println(totalMoves);
        }
    }
}