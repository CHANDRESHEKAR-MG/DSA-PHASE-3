class grid{
    static void dfs(int[][] grid, boolean[][] vis, int row, int col){
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length
                || grid[row][col] == 0 || vis[row][col]){
            return;
        }

        vis[row][col] = true;
        dfs(grid, vis, row + 1, col);
        dfs(grid, vis, row - 1, col);
        dfs(grid, vis, row, col + 1);
        dfs(grid, vis, row, col - 1);
    }

    public static void main(String args[]){
        int grid[][] = {{1, 1, 1, 0},
                        {0, 1, 1, 1},
                        {1, 0, 1, 0},
                        {1, 0, 1, 1}};
        int rows = grid.length;
        int cols = grid[0].length;
        boolean vis[][] = new boolean[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                vis[i][j] = false;
            }
        }
        int count = 0;
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j] == 1 && !vis[i][j]){
                    count++;
                    dfs(grid, vis, i, j);
                }
            }
        }
        System.out.println("Number of islands: "+count);
    }
}