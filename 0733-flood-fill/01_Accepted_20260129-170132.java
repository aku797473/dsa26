class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];
        
        // If starting pixel already has the new color, do nothing
        if (original == color) return image;
        
        fill(image, sr, sc, original, color);
        return image;
    }
    
    private void fill(int[][] image, int r, int c, int original, int color) {
        // Boundary check
        if (r < 0 || c < 0 || r >= image.length || c >= image[0].length) return;
        
        // Stop if pixel is not the original color
        if (image[r][c] != original) return;
        
        // Color the pixel
        image[r][c] = color;
        
        // Visit 4 directions
        fill(image, r + 1, c, original, color);
        fill(image, r - 1, c, original, color);
        fill(image, r, c + 1, original, color);
        fill(image, r, c - 1, original, color);
    }
}
