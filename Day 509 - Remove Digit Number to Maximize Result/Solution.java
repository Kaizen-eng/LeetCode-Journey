class Solution {

    public String removeDigit(String number, char digit) {

        int n = number.length();
        int removeIndex = -1;

        for (int i = 0; i < n; i++) {

            if (number.charAt(i) == digit) {

                removeIndex = i;

                if (i + 1 < n &&
                    number.charAt(i + 1) > digit) {
                    break;
                }
            }
        }

        return number.substring(0, removeIndex) + number.substring(removeIndex + 1);
        
    }

}
