import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01 {
    public static void Run(List<String> input)  {
        P1(input);
    }   
    
    /* Part 1: find the 3 most common id's in teh list, multiply them together  */
    public static void P1(List<String>input)
    {
        Map<String, Integer> histogram = createHistogram(input);
        List<Map.Entry<String, Integer>> pairs = new ArrayList<>(histogram.entrySet());
        Collections.sort(pairs,(pair1, pair2) -> Integer.compare(pair2.getValue(), pair1.getValue()));

        Integer value = Integer.parseInt(pairs.get(0).getKey())
            * Integer.parseInt(pairs.get(1).getKey())
            * Integer.parseInt(pairs.get(2).getKey());
        System.out.println("Day 1 part 1: "+ value);
    }

    // Build the histogram map: key = value, value = frequency
    private static Map<String, Integer> createHistogram(List<String> input) {
        Map<String, Integer> histogram = new HashMap<>();
        for (String id : input) {
            if (!id.isBlank())
                histogram.put(id, histogram.getOrDefault(id, 0) + 1);
        }
        return histogram;
    }
}
