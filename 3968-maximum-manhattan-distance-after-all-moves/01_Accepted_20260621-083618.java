class Solution {
    public int maxDistance(String moves) {
        int x = 0, y = 0, blank = 0;

        for (char ch : moves.toCharArray()) {
            switch (ch) {
                case 'U':
                    y++;
                    break;
                case 'D':
                    y--;
                    break;
                case 'L':
                    x--;
                    break;
                case 'R':
                    x++;
                    break;
                case '_':
                    blank++;
                    break;
            }
        }

        return Math.abs(x) + Math.abs(y) + blank;
    }
}