
class Solution {

    // Approach 1: Brute Force
    // Time: O(n²) | Space: O(1)

    public char repeatedCharacterBruteForce(String s) {

        for (int i = 0; i < s.length(); i++) {

            for (int j = 0; j < i; j++) {

                if (s.charAt(i) == s.charAt(j)) {
                    return s.charAt(i);
                }
            }
        }

        return ' ';
    }

}
