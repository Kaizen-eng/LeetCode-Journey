// Approach : HashSet + Manual Normalization

class Solution {
    public int numDifferentIntegersManual(String word) {

        Set<String> set = new HashSet<>();

        int i = 0;
        int n = word.length();

        while (i < n) {

            if (!Character.isDigit(word.charAt(i))) {
                i++;
                continue;
            }

            int start = i;

            while (i < n &&
                   Character.isDigit(word.charAt(i))) {
                i++;
            }

            int first = start;

            while (first < i &&
                   word.charAt(first) == '0') {
                first++;
            }

            if (first == i) {
                first = i - 1;
            }

            set.add(word.substring(first, i));
        }

        return set.size();
    }
}
