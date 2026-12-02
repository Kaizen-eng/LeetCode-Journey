class Solution {
    public boolean checkIfPangram(String sentence) {

        boolean[] alphabet = new boolean[26];

        for (char ch : sentence.toCharArray()) {
            alphabet[ch - 'a'] = true;
        }

        for (boolean present : alphabet) {
            if (!present) {
                return false;
            }
        }

        return true;
    }
}
