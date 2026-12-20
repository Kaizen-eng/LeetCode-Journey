
class Solution:

    # Approach 2: Hash Set (Optimized)
    # Time: O(n) average | Space: O(1)

    def repeatedCharacter(self, s: str) -> str:

        seen = set()

        for ch in s:

            if ch in seen:
                return ch

            seen.add(ch)

        return ' '
