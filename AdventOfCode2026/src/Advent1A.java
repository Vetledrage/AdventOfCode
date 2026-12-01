import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Advent1A {
    public static void solve() throws IOException {
        Map<String, Integer> counts = new HashMap<>();
        try (BufferedReader reader = Files.newBufferedReader(Path.of("src/csv/input.csv"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                counts.put(line, counts.getOrDefault(line, 0) + 1);
            }
        }
        var top = new ArrayList<>(counts.entrySet());
        top.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        int sum=1;
        for (int i = 0; i < Math.min(3, top.size()); i++) {
            System.out.println(sum *= Integer.parseInt(top.get(i).getKey()));
        }
    }
}
//236: 7
//952: 6
//738: 6
