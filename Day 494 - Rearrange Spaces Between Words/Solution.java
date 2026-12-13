class Solution {
    public String reorderSpaces(String text) {

        int spaces = 0;

        for (char ch : text.toCharArray()) {
            if (ch == ' ') {
                spaces++;
            }
        }

        String[] words = text.trim().split("\\s+");

        if (words.length == 1) {
            return words[0] + " ".repeat(spaces);
        }

        int gaps = words.length - 1;

        int spacesPerGap = spaces / gaps;
        int extraSpaces = spaces % gaps;

        StringBuilder str2 = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            str2.append(words[i]);

            if (i < gaps) {
                str2.append(" ".repeat(spacesPerGap));
            }
        }

        str2.append(" ".repeat(extraSpaces));

        return str2.toString();
    }
}
