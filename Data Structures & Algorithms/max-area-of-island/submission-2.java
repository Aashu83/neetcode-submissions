class Solution {
    private int maxarea = 0;
    private int dfs(int row,int col,boolean[][]vis,int[][]grid)
    {
        int m = grid.length;
        int n = grid[0].length;
        vis[row][col] = true;
        int count = 1;
        int[] dx = {0,0,1,-1};
        int[] dy = {1,-1,0,0};
        for(int k=0;k<4;k++)
        {
            int nx = row + dx[k];
            int ny = col + dy[k];
            if(nx>=0 && nx<m & ny>=0 && ny<n && grid[nx][ny] == 1 && !vis[nx][ny])
            {
                count += dfs(nx,ny,vis,grid);
            }
        }
        maxarea = Math.max(maxarea,count);
        return count;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][]vis = new boolean[m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j] == 1 && !vis[i][j])
                {
                    dfs(i,j,vis,grid);
                }
            }
        }
        return maxarea;
    }
}
