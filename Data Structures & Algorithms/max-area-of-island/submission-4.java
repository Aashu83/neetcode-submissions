class Solution {
    private int maxarea = 0;
    private int bfs(int row,int col,boolean[][]vis,int[][]grid)
    {
        int m = grid.length;
        int n = grid[0].length;
        vis[row][col] = true;
        int count = 1;
        int[] dx = new int[]{0,0,1,-1};
        int[] dy = new int[]{1,-1,0,0};
        Queue<int[]>q = new LinkedList<>();
        q.offer(new int[]{row,col});
        while(!q.isEmpty())
        {
            int[] arr = q.poll();
            int x = arr[0];
            int y = arr[1];
            for(int k=0;k<4;k++)
            {
                int nx = x + dx[k];
                int ny = y + dy[k];
                if(nx>=0 && nx<m && ny>=0 && ny<n && grid[nx][ny] == 1 && !vis[nx][ny])
                {
                    vis[nx][ny] = true;
                    q.offer(new int[]{nx,ny});
                    count++;
                }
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
                bfs(i,j,vis,grid);
            }
        }
     }   
     return maxarea;
    }
}
