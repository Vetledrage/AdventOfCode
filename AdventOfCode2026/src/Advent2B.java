import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Advent2B {
    private static final String COLORS = "roygbv";
    private static final String SORT_ORDER = "rvbgyo";
    public static void solve() throws IOException {
        String input = Files.readString(Path.of("src/csv/input2.csv")).strip();
        List<Character> instructions = new ArrayList<>();
        for (char color : input.toCharArray()) {
            instructions.add(color);
        }
        instructions.sort(Comparator.comparingInt(SORT_ORDER::indexOf));
        int sum = getSum(instructions);
        System.out.println(sum);
    }
    private static int getSum(List<Character> instructions) {
        int sum = 0;
        int previousIndex = COLORS.indexOf('r');

        for (char color : instructions) {
            int currentIndex = COLORS.indexOf(color);
            if (currentIndex == -1) {
                throw new IllegalArgumentException("Unknown color: " + color);
            }
            int distance = (currentIndex - previousIndex + COLORS.length()) % COLORS.length();
            if (distance == 0) {
                // The next waypoint of the same color is a full cycle ahead.
                distance = COLORS.length();
            }
            sum += distance;
            previousIndex = currentIndex;
        }
        return sum;
    }
}
