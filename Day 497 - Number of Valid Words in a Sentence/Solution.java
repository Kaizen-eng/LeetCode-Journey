class Solution {

    public int countValidWords(String sentence) {
        String[] tokens = sentence.split(" +");
        int count = 0;

        for (String token : tokens) {
            if (!token.isEmpty() && isValid(token)) {
                count++;
            }
        }

        return count;
    }

    private boolean isValid(String token) {
        int hyphenCount = 0;
        int punctuationCount = 0;
        int n = token.length();

        for (int i = 0; i < n; i++) {
            char ch = token.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                continue;
            }

            else if (ch == '-') {
                hyphenCount++;

                if (hyphenCount > 1 || i == 0 || i == n - 1) {
                    return false;
                }

                if (!(token.charAt(i - 1) >= 'a' &&
                      token.charAt(i - 1) <= 'z') ||
                    !(token.charAt(i + 1) >= 'a' &&
                      token.charAt(i + 1) <= 'z')) {
                    return false;
                }
            }

            else if (ch == '!' || ch == '.' || ch == ',') {
                punctuationCount++;

                if (punctuationCount > 1 || i != n - 1) {
                    return false;
                }
            }

            else {
                return false;
            }
        }

        return true;
    }
}
