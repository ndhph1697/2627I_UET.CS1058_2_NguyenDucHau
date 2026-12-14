import java.io.*;
import java.util.*;
import java.util.stream.*;

class Result {

    // Cách 1: Bảng băm (HashMap) + Sắp xếp
    public static List<Integer> missingNumbersHash(List<Integer> arr, List<Integer> brr) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : brr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        for (int num : arr) {
            freq.put(num, freq.get(num) - 1);
        }

        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > 0) {
                result.add(entry.getKey());
            }
        }

        Collections.sort(result);
        return result;
    }

    // Cách 2: Sắp xếp (Sorting) + Hai con trỏ
    public static List<Integer> missingNumbersSort(List<Integer> arr, List<Integer> brr) {
        Collections.sort(arr);
        Collections.sort(brr);

        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (j < brr.size()) {
            if (i < arr.size() && arr.get(i).equals(brr.get(j))) {
                i++;
            } else if (result.isEmpty() || !result.get(result.size() - 1).equals(brr.get(j))) {
                result.add(brr.get(j));
            }
            j++;
        }

        return result;
    }

    // Cách 3: Sắp xếp đếm (Counting Sort)
    public static List<Integer> missingNumbersCounting(List<Integer> arr, List<Integer> brr) {
        int min = Collections.min(brr);
        int[] freq = new int[101];

        for (int num : brr) {
            freq[num - min]++;
        }
        for (int num : arr) {
            freq[num - min]--;
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                result.add(min + i);
            }
        }

        return result;
    }

    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
        return missingNumbersCounting(arr, brr);
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
             BufferedWriter writer = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")))) {

            reader.readLine();
            List<Integer> arr = Arrays.stream(reader.readLine().trim().split("\\s+"))
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

            reader.readLine();
            List<Integer> brr = Arrays.stream(reader.readLine().trim().split("\\s+"))
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

            List<Integer> result = Result.missingNumbers(arr, brr);

            writer.write(result.stream().map(String::valueOf).collect(Collectors.joining(" ")));
            writer.newLine();
        }
    }
}
