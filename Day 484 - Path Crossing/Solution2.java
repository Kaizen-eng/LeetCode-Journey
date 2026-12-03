// Approach : Long-Based Coordinate Encoding

class Solution {
    public boolean isPathCrossing(String path) {
        Set<Long> visited = new HashSet<>();

        int x = 0;
        int y = 0;

        visited.add(encode(x, y));

        for (char direction : path.toCharArray()) {
            switch (direction) {
                case 'N' -> y++;
                case 'S' -> y--;
                case 'E' -> x++;
                case 'W' -> x--;
            }

            long position = encode(x, y);

            if (!visited.add(position)) {
                return true;
            }
        }

        return false;
    }

    private long encode(int x, int y) {
        return ((long) x << 32) | (y & 0xffffffffL);
    }
}
