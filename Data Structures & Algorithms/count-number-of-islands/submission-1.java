class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length, cols = grid[0].length, count=0;
        
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(grid[i][j]=='1') {
                    count++;
                    helper(grid, i, j);
                }
            }
        }
        return count;
    }
    private void helper(char[][] grid, int r, int c) {
        if(r>=grid.length || r<0 || c>=grid[0].length || c<0 || grid[r][c]!='1') {
            return;
        }
        grid[r][c] = '0';
        helper(grid, r+1, c);
        helper(grid, r-1, c);
        helper(grid, r, c+1);
        helper(grid, r, c-1);
    }
}
