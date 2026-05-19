package assignment9;
public class Solution {
    public int getNumPaths(int[][] grid) {
        if (grid[0][0] == 0){
            return getNumPathsIndexed(grid, 0, 0);
        }
        return 0;
    }

    public int getNumPathsIndexed(int[][]grid, int i, int j){
        int count = 0;
        int m = grid.length-1;
        int n = grid[0].length-1;
        if (i == m && j == n){
            return count+1;
        }
        else {
            if (canGoDown(grid, i, j)){
                count += getNumPathsIndexed(grid, i+1, j);
            }
            if (canGoRight(grid, i, j)){
                count += getNumPathsIndexed(grid,i, j+1);
            }
        }
        return count;
    }

    private boolean canGoDown(int[][] grid, int i, int j){
        if (grid.length - i > 1){
            if (grid[i+1][j] == 0){
                return true;
            }
        }
        return false;
    }

    private boolean canGoRight(int[][] grid, int i, int j){
        if (grid[0].length - j > 1){
            if (grid[i][j+1] == 0){
                return true;
            }
        }
        return false;
    }
}
