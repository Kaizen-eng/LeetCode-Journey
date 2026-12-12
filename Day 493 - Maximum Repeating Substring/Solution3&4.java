// LeetCode 1668: Maximum Repeating Substring
// Day 493 | Difficulty: Easy

class Solution2 {

    // Approach 3: Dynamic Programming
    // Time: O(nm)
    // Space: O(n)

    public int maxRepeating1(String sequence, String word) {

        int n = sequence.length();
        int m = word.length();

        int[] dp = new int[n + 1];
        int maxCount = 0;

        for (int i = m; i <= n; i++) {

            if (sequence.substring(i - m, i).equals(word)) {

                dp[i] = dp[i - m] + 1;

                maxCount = Math.max(maxCount, dp[i]);
            }
        }

        return maxCount;
    }


    // Approach 4: Greedy String Matching
    // Time: O(n²)
    // Space: O(1)

    public int maxRepeating2(String sequence, String word) {

        int n = sequence.length();
        int maxCount = 0;

        for (int i = 0; i < n; i++) {

            int count = 0;
            int j = i;

            while (j + word.length() <= n &&
                   sequence.startsWith(word, j)) {

                count++;
                j += word.length();
            }

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }
}
