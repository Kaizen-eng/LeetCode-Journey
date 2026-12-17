class Solution:
    def findOcurrences(self, text: str, first: str, second: str) -> list[str]:

        arr = text.split()
        result = []

        for i in range(len(arr) - 2):

            if arr[i] == first and arr[i + 1] == second:
                result.append(arr[i + 2])

        return result
