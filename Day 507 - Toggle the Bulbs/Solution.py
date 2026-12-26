
class Solution:
    def toggleBulbs(self, bulbs: list[int]) -> list[int]:

        # Initialize all bulbs as OFF
        is_on = [False] * 101

        # Toggle each bulb
        for bulb in bulbs:
            is_on[bulb] = not is_on[bulb]

        # Collect bulbs that remain ON in ascending order
        result = []

        for i in range(1, 101):
            if is_on[i]:
                result.append(i)

        return result
