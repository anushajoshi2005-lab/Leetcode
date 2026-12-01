class Solution {
    public boolean checkValidGrid(int[][] grid) {
        if(grid[0][0] != 0) return false;     
        return check(grid,0,0,0);
    }
    //directions-
    //  r= right   l = left
    //  u = up     d = down
    public boolean check(int[][] grid , int r,int c ,int x){
        int n = grid.length;
        if(x==n*n-1) return true;
        //2u 1r       
        int i = r -2;     //r = row
        int j = c+1;      // c = column
        if(i>=0 && j<n && grid[i][j] == x+1){    
            return check(grid , i,j,x+1);
        }
        //2 1l
        i = r -2;
        j = c-1;
        if(i>=0 && j>=0 && grid[i][j] == x+1){
            return check(grid , i,j,x+1);
        }
        //2u 1r
        i = r + 2;
        j = c+1;
        if(i<n && j<n && grid[i][j] == x+1){
            return check(grid , i,j,x+1);
        }
        //2d 1l
        i = r +2;
        j = c-1;
        if(i<n && j>=0 && grid[i][j] == x+1){
            return check(grid , i,j,x+1);
        }
        //2r 1u
        i = r-1;
        j = c+2;
        if(i>=0 && j<n && grid[i][j] == x+1){
            return check(grid , i,j,x+1);
        }
        //2r 1d
        i = r+1;
        j = c+2;
        if(i<n && j<n && grid[i][j] == x+1){
            return check(grid , i,j,x+1);
        }
        //2l 1u
        i = r-1;
        j = c-2;
        if(i>=0 && j>=0 && grid[i][j] == x+1){
            return check(grid , i,j,x+1);
        }
        //2l 1d
        i = r+1;
        j = c-2;
        if(i<n && j>=0 && grid[i][j] == x+1){
            return check(grid , i,j,x+1);
        }
        return false;
    }
}