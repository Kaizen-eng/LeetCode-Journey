
class Solution {
    public String capitalizeTitle(String title) {

        char[] chars = title.toCharArray();
        int n = chars.length;

        int i = 0;

        while (i < n) {

            int start = i;

            // Convert the current word to lowercase
            while (i < n && chars[i] != ' ') {
                chars[i] = Character.toLowerCase(chars[i]);
                i++;
            }

            // Capitalize the first character if length >= 3
            if (i - start >= 3) {
                chars[start] = Character.toUpperCase(chars[start]);
            }

            i++;
        }

        return new String(chars);
    }
}
