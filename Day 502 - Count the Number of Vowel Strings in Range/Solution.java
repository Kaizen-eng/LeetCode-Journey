/**
 * LeetCode 2586: Count the Number of Vowel Strings in Range
 * Day 502 — Easy
 *
 * Approach: Single Pass Traversal
 * Time Complexity: O(right - left + 1)
 * Auxiliary Space: O(1)
 */

class Solution {

    public int vowelStrings(String[] words, int left, int right) {

        int count = 0;

        for (int i = left; i <= right; i++) {

            String word = words[i];

            if (isVowel(word.charAt(0)) &&
                isVowel(word.charAt(word.length() - 1))) {

                count++;
            }
        }

        return count;
    }

    private boolean isVowel(char ch) {
        return "aeiou".indexOf(ch) != -1;
    }
}
