import java.util.Arrays;

class Solution {
    public int minimizedStringLength(String s) {

        // Step 1: Convert string into character array
        char[] arr = s.toCharArray();

        // Step 2: Sort the characters
        Arrays.sort(arr);

        // Step 3: Count distinct characters
        int count = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] != arr[i - 1]) {
                count++;
            }
        }

        return count;
    }
}
