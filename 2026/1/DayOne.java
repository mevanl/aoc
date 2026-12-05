import java.io.IOException;
import java.util.Map;
import java.util.HashMap;
import java.nio.file.Path;
import java.nio.file.Files;

public class DayOne {
    public static void main(String[] args) {
        System.out.println("Advent of Code: Day One!\n");

        Path inputFilePath = Path.of("input.txt");
        Map<Integer, Integer> occurencesMap = new HashMap<Integer, Integer>();

        try {
            Files.readAllLines(inputFilePath)
                    .stream()
                    .mapToInt(Integer::parseInt)
                    .boxed()
                    .toList()
                    .forEach(num -> {
                        if (occurencesMap.containsKey(num)) {
                            Integer currentValue = occurencesMap.get(num);
                            occurencesMap.put(num, ++currentValue);
                        } else {
                            occurencesMap.put(num, 1);
                        }
                    });

            Integer[] topThreeKeys = occurencesMap.entrySet()
                    .stream()
                    // .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()) // part 1
                    .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                    .limit(3)
                    .map(Map.Entry::getKey)
                    .toArray(Integer[]::new);

            Integer total = topThreeKeys[0] * topThreeKeys[1] * topThreeKeys[2];
            System.out.println("total: " + total);

        } catch (IOException _) {
            System.err.println("IO exception reading the input file.");
        }

    }
}