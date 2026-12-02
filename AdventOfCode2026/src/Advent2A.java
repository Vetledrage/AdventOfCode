import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Advent2A {
    private static final String COLORS = "roygbv";

    public static void solve() throws IOException {
        String input = Files.readString(Path.of("src/csv/input2.csv")).strip();
        int sum = 0;
        int previousIndex = COLORS.indexOf('r');
        for (char color : input.toCharArray()) {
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
        System.out.println(sum);
    }
}



