class Solution:
    def minimizedStringLength(self, s: str) -> int:

        mask = 0

        # Track the presence of each character
        for ch in s:

            bit = ord(ch) - ord('a')

            mask |= (1 << bit)

        # Count the set bits
        return mask.bit_count()
