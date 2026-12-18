
class Solution:
    def capitalizeTitle(self, title: str) -> str:

        chars = list(title)
        n = len(chars)

        i = 0

        while i < n:

            start = i

            # Convert the current word to lowercase
            while i < n and chars[i] != ' ':
                chars[i] = chars[i].lower()
                i += 1

            # Capitalize the first character if length >= 3
            if i - start >= 3:
                chars[start] = chars[start].upper()

            i += 1

        return ''.join(chars)
