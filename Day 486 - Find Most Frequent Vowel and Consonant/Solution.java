class Solution {
    public int maxFreqSum(String s) {

        boolean[] isVowel = new boolean[26];

        for (char ch : new char[]{'a', 'e', 'i', 'o', 'u'}) {
            isVowel[ch - 'a'] = true;
        }

        int[] freq = new int[26];

        int maxVowel = 0;
        int maxConsonant = 0;

        for (char ch : s.toCharArray()) {

            int index = ch - 'a';
            freq[index]++;

            if (isVowel[index]) {
                maxVowel = Math.max(maxVowel, freq[index]);
            } else {
                maxConsonant = Math.max(maxConsonant, freq[index]);
            }
        }

        return maxVowel + maxConsonant;
    }
}
