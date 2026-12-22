class Solution {
    public int minimizedStringLength(String s) {

        int mask = 0;

        // Track the presence of each character
        for (char ch : s.toCharArray()) {

            int bit = ch - 'a';

            mask |= (1 << bit);
        }

        // Count the distinct characters
        return Integer.bitCount(mask);
    }
}
