package ecse250.assignment3;

import java.awt.Color;

public class BlobGoal extends Goal {

    public BlobGoal(Color c) {
        super(c);
    }

    @Override
    public int score(Block board) {
        Color[][] unitGrid = board.flatten();
        boolean[][] visited = new boolean[unitGrid.length][unitGrid.length];
        int score = 0;

        for (int i = 0; i < unitGrid.length; i++){
            for (int j = 0; j < unitGrid[0].length; j++){
                int newScore = 0;
                if (visited[i][j] == false){
                    newScore = undiscoveredBlobSize(i, j, unitGrid, visited);
                }
                if (newScore > score) score = newScore;
            }
        }
        return score;

    }

    @Override
    public String description() {
        return "Create the largest connected blob of " + GameColors.colorToString(targetGoal)
                + " blocks, anywhere within the block";
    }


    public int undiscoveredBlobSize(int i, int j, Color[][] unitCells, boolean[][] visited) {
        int blobSize = 0;
        if (unitCells[i][j] != this.targetGoal){
            return blobSize;
        }
        else if (visited[i][j] == false) {
            blobSize = 1;
            visited[i][j] = true;
            if (i != 0) blobSize += this.undiscoveredBlobSize(i-1, j, unitCells, visited);
            if (i != unitCells.length-1) blobSize += this.undiscoveredBlobSize(i+1, j, unitCells, visited);
            if (j != unitCells[0].length-1) blobSize += this.undiscoveredBlobSize(i, j+1, unitCells, visited);
            if (j != 0) blobSize += this.undiscoveredBlobSize(i, j-1, unitCells, visited);

        }
        return blobSize;

    }

}
