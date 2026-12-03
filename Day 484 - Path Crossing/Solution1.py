# Approach : Conditional Movement + Tuple HashSet

class Solution:
    def isPathCrossing(self, path: str) -> bool:
        visited = {(0, 0)}

        x, y = 0, 0

        for direction in path:
            if direction == 'N':
                y += 1
            elif direction == 'S':
                y -= 1
            elif direction == 'E':
                x += 1
            else:
                x -= 1

            position = (x, y)

            if position in visited:
                return True

            visited.add(position)

        return False
