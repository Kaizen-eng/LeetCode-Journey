# ☕ Solution.java

```java
class Solution {
    public String makeFancyString(String s) {
        StringBuilder result = new StringBuilder();
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            if (i > 0 && current == s.charAt(i - 1)) {
                count++;
            } else {
                count = 1;
            }

            if (count <= 2) {
                result.append(current);
            }
        }

        return result.toString();
    }
}
```

### Complexity Analysis

- **Time:** O(n)
- **Space:** O(n)

**Approach:** Greedy + StringBuilder
