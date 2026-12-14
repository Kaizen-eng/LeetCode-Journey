// LeetCode 1374. Generate a String With Characters That Have Odd Counts
// Difficulty: Easy
// Day: 495

class Solution {

    // Approach 1: Direct String Construction
    public String generateTheString(int n) {
        if (n % 2 == 0) {
            return "a".repeat(n - 1) + "b";
        }

        return "a".repeat(n);
    }
}


// Approach 2: StringBuilder Construction

class Solution2 {
    public String generateTheString(int n) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            sb.append('a');
        }

        if (n % 2 == 0) {
            sb.setCharAt(n - 1, 'b');
        }

        return sb.toString();
    }
}
