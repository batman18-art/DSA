import java.util.*;

class Solution {
    public List<String> commonChars(String[] words) {

        List<String> result = new ArrayList<>();

        List<HashMap<Character, Integer>> maps = new ArrayList<>();

        // Create frequency maps for all strings except first
        for (int i = 1; i < words.length; i++) {

            HashMap<Character, Integer> map = new HashMap<>();

            for (char ch : words[i].toCharArray()) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }

            maps.add(map);
        }

        // Traverse first string
        for (char ch : words[0].toCharArray()) {

            boolean found = true;

            // Check character in every map
            for (HashMap<Character, Integer> map : maps) {

                if (map.getOrDefault(ch, 0) == 0) {
                    found = false;
                    break;
                }
            }

            // If found in every map, add and decrease frequency
            if (found) {

                result.add(String.valueOf(ch));

                for (HashMap<Character, Integer> map : maps) {
                    map.put(ch, map.get(ch) - 1);
                }
            }
        }

        return result;
    }
}