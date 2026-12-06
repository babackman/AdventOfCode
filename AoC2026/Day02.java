import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day02 {
    public static void Run(List<String> input)  {
        P1(input.get(0));
    }

    private static void P1(String input){
        char current = 'r'; // always starts at r
        Map<String,Integer> distances = P1_distances();
        int totalDistance=0;
        for (char next:input.toCharArray())
        {
            String transition=""+current+next;
            int step = distances.get(transition);
            totalDistance += step;
            current=next;
        }

        System.out.println("Day2 part 1: "+totalDistance);
    }

    /* Return the distances from a current waypoint to the given next 
     * waypoint in a repeating sequence of roygbvroygbv...
     * Map key is current and next concatenated, value is distance
    */
    private static Map<String, Integer>  P1_distances()
    {
        Map<String, Integer> distances =new HashMap<String, Integer>(){{
            put("rr",6);
            put("ro",1);
            put("ry",2);
            put("rg",3);
            put("rb",4);
            put("rv",5);

            put("or",5);
            put("oo",6);
            put("oy",1);
            put("og",2);
            put("ob",3);
            put("ov",4);

            put("yr",4);
            put("yo",5);
            put("yy",6);
            put("yg",1);
            put("yb",2);
            put("yv",3);

            put("gr",3);
            put("go",4);
            put("gy",5);
            put("gg",6);
            put("gb",1);
            put("gv",2);

            put("br",2);
            put("bo",3);
            put("by",4);
            put("bg",5);
            put("bb",6);
            put("bv",1);

            put("vr",1);
            put("vo",2);
            put("vy",3);
            put("vg",4);
            put("vb",5);
            put("vv",6);
        }};

        return distances;
    }
}