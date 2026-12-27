from typing import List

class SetSolution:
    def similarPairs(self, words: List[str]) -> int:
        freq = {}
        count = 0

        for word in words:
            key = frozenset(word)

            count += freq.get(key, 0)
            freq[key] = freq.get(key, 0) + 1

        return count
