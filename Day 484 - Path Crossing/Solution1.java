// Approach :String-Based Coordinate HashSet

class Solution {
    public boolean isPathCrossing(String path) {
        Set<String> visited = new HashSet<>();

        int x = 0;
        int y = 0;

        visited.add(x + "," + y);

        for (char direction : path.toCharArray()) {
            switch (direction) {
                case 'N' -> y++;
                case 'S' -> y--;
                case 'E' -> x++;
                case 'W' -> x--;
            }

            String position = x + "," + y;

            if (visited.contains(position)) {
                return true;
            }

            visited.add(position);
        }

        return false;
    }
}
