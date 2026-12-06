// Approach : HashSet + Regex Normalization

class Solution {
    public int numDifferentIntegers(String word) {

        Set<String> set = new HashSet<>();

        int i = 0;
        int n = word.length();

        while (i < n) {

            if (Character.isDigit(word.charAt(i))) {

                int start = i;

                while (i < n &&
                       Character.isDigit(word.charAt(i))) {
                    i++;
                }

                String num = word.substring(start, i);

                num = num.replaceFirst("^0+(?!$)", "");

                set.add(num);

            } else {
                i++;
            }
        }

        return set.size();
    }
}
