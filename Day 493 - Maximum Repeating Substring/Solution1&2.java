// LeetCode 1668: Maximum Repeating Substring
// Day 493 | Difficulty: Easy

class Solution {

    // Approach 1: Repeated Concatenation
    // Time: O(kn + k²m)
    // Space: O(km)

    public int maxRepeating1(String sequence, String word) {

        String repeated = "";
        int count = 0;

        while (sequence.contains(repeated + word)) {
            repeated += word;
            count++;
        }

        return count;
    }


    // Approach 2: Maximum-Bound Search
    // Time: O(k(n + km))
    // Space: O(km)

    public int maxRepeating2(String sequence, String word) {

        int max = sequence.length() / word.length();

        for (int k = max; k >= 1; k--) {

            if (sequence.contains(word.repeat(k))) {
                return k;
            }
        }

        return 0;
    }
}
