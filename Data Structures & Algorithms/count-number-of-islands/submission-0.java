class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length, cols = grid[0].length, count=0;
        boolean isVisited[][] = new boolean[rows][cols];
        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                if(grid[i][j]=='1' && !isVisited[i][j]) {
                    count++;
                    helper(grid, isVisited, i, j);
                }
            }
        }
        return count;
    }
    private void helper(char[][] grid, boolean[][] isVisited, int r, int c) {
        if(r>=grid.length || r<0 || c>=grid[0].length || c<0 || isVisited[r][c] || grid[r][c]!='1') {
            return;
        }
        isVisited[r][c] = true;
        helper(grid, isVisited, r+1, c);
        helper(grid, isVisited, r-1, c);
        helper(grid, isVisited, r, c+1);
        helper(grid, isVisited, r, c-1);
    }
}
