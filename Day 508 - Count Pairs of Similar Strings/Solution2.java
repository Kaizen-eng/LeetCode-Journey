import java.util.*;

class SetSolution {
    public int similarPairs(String[] words) {
        Map<Set<Character>, Integer> map = new HashMap<>();
        int count = 0;

        for (String word : words) {
            Set<Character> set = new HashSet<>();

            for (char ch : word.toCharArray()) {
                set.add(ch);
            }

            count += map.getOrDefault(set, 0);
            map.put(set, map.getOrDefault(set, 0) + 1);
        }

        return count;
    }
}
