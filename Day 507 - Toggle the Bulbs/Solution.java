
import java.util.*;

class Solution {
    public List<Integer> toggleBulbs(int[] bulbs) {

        boolean[] isOn = new boolean[101];

        // Toggle each bulb
        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }

        // Collect bulbs that remain ON
        List<Integer> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }

        return result;
    }
}
