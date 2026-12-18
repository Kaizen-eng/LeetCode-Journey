
class Solution {
    public String capitalizeTitle(String title) {

        String lower = title.toLowerCase();
        StringBuilder result = new StringBuilder();

        int start = 0;

        for (int i = 0; i < lower.length(); i++) {

            if (i == lower.length() - 1 || lower.charAt(i + 1) == ' ') {

                int length = i - start + 1;

                for (int j = start; j <= i; j++) {

                    char ch = lower.charAt(j);

                    if (j == start && length >= 3) {
                        ch = Character.toUpperCase(ch);
                    }

                    result.append(ch);
                }

                if (i != lower.length() - 1) {
                    result.append(' ');
                }

                start = i + 2;
            }
        }

        return result.toString();
    }
}
