class Solution {

    public boolean halvesAreAlike(String s) {

        int a_count = 0, b_count = 0;
        int mid = s.length() / 2;

        for (int i = 0; i < mid; i++) {
            if ("aeiouAEIOU".indexOf(s.charAt(i)) != -1) {
                a_count++;
            }
        }

        for (int i = mid; i < s.length(); i++) {
            if ("aeiouAEIOU".indexOf(s.charAt(i)) != -1) {
                b_count++;
            }
        }

        return a_count == b_count;
    }
  
}
