class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        return convert(firstWord) + convert(secondWord) == convert(targetWord);
    }

    private int convert(String word) {
        int value = 0;

        for (char ch : word.toCharArray()) {
            value = value * 10 + (ch - 'a');
        }

        return value;
    }
}
