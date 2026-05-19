package ecse250.assignment3;

import java.awt.Color;

public class PerimeterGoal extends Goal {

    public PerimeterGoal(Color c) {
        super(c);
    }

    @Override
    public int score(Block board) {
        Color[][] unitGrid = board.flatten();
        int perimeterCount = 0;

        perimeterCount += this.countRow(unitGrid, 0);
        perimeterCount += this.countRow(unitGrid, unitGrid.length-1);
        perimeterCount += this.countCol(unitGrid, 0);
        perimeterCount += this.countCol(unitGrid, unitGrid[0].length-1);

        return perimeterCount;
    }

    public int countRow(Color[][] unitGrid, int row){
        int count = 0;
        for (int j = 0; j < unitGrid[row].length; j++){
            if (unitGrid[row][j] == this.targetGoal){
                count += 1;
            }
        }
        return count;
    }

    public int countCol(Color[][] unitGrid, int col){
        int count = 0;
        for (int i = 0; i < unitGrid.length; i++){
            if (unitGrid[i][col] == this.targetGoal){
                count += 1;
            }
        }
        return count;
    }

    @Override
    public String description() {
        return "Place the highest number of " + GameColors.colorToString(targetGoal)
                + " unit cells along the outer perimeter of the board. Corner cell count twice toward the final score!";
    }

}
