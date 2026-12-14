import java.io.*;
import java.util.*;
import java.util.stream.*;

class Result {
    public static int pairs(int k, List<Integer> arr) {
        Set<Integer> numbers = new HashSet<>(arr);
        int count = 0;

        for (int num : numbers) {
            if (numbers.contains(num + k)) {
                count++;
            }
        }

        return count;
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
             BufferedWriter writer = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")))) {

            String[] firstLine = reader.readLine().trim().split("\\s+");
            int k = Integer.parseInt(firstLine[1]);

            List<Integer> arr = Arrays.stream(reader.readLine().trim().split("\\s+"))
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

            writer.write(String.valueOf(Result.pairs(k, arr)));
            writer.newLine();
        }
    }
}
