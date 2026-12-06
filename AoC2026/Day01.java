import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day01 {
    public static void Run(List<String> input)  {
        Map<String, Integer> histogram = createHistogram(input);
        List<Map.Entry<String, Integer>> pairs = new ArrayList<>(histogram.entrySet());
        Collections.sort(pairs,(pair1, pair2) -> Integer.compare(pair2.getValue(), pair1.getValue()));

        P1(pairs);
        P2(pairs);
    }   
    
    /* Part 1: find the 3 most common id's in the list, multiply them together  */
    public static void P1(List<Map.Entry<String, Integer>> pairs)
    {

        Integer value = Integer.parseInt(pairs.get(0).getKey())
            * Integer.parseInt(pairs.get(1).getKey())
            * Integer.parseInt(pairs.get(2).getKey());
        System.out.println("Day 1 part 1: "+ value);
    }

    /* Part 1: find the 3 least common id's in the list, multiply them together  */
    public static void P2(List<Map.Entry<String, Integer>> pairs)
    {
        int lastindex = pairs.size()-1;
        Integer value = Integer.parseInt(pairs.get(lastindex).getKey())
            * Integer.parseInt(pairs.get(lastindex-1).getKey())
            * Integer.parseInt(pairs.get(lastindex-2).getKey());

            System.out.println("Day 1 part 2: "+ value);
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
