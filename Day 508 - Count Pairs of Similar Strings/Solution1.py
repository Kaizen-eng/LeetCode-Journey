from typing import List

class Solution:
    def similarPairs(self, words: List[str]) -> int:
        freq = {}
        count = 0

        for word in words:
            mask = 0

            for ch in word:
                mask |= (1 << (ord(ch) - ord('a')))

            count += freq.get(mask, 0)
            freq[mask] = freq.get(mask, 0) + 1

        return count
