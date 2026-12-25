class Solution:
    def countAsterisks(self, s: str) -> int:
        count = 0
        inside_pair = False

        for ch in s:
            if ch == '|':
                inside_pair = not inside_pair
            elif ch == '*' and not inside_pair:
                count += 1

        return count
