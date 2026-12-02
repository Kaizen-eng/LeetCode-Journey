class Solution {
    public boolean checkIfPangram(String sentence) {

        boolean[] alphabet = new boolean[26];
        int count = 0;

        for (char ch : sentence.toCharArray()) {

            int index = ch - 'a';

            if (!alphabet[index]) {
                alphabet[index] = true;
                count++;
            }

            if (count == 26) {
                return true;
            }
        }

        return false;
    }
}
