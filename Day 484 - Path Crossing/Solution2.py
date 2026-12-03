# Approach : Direction Mapping + Tuple HashSet

class Solution:
    def isPathCrossing(self, path: str) -> bool:
        visited = {(0, 0)}

        x, y = 0, 0

        moves = {
            'N': (0, 1),
            'S': (0, -1),
            'E': (1, 0),
            'W': (-1, 0)
        }

        for direction in path:
            dx, dy = moves[direction]

            x += dx
            y += dy

            position = (x, y)

            if position in visited:
                return True

            visited.add(position)

        return False
