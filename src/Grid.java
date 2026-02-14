



public class Grid {
    private int row ,col ;
    private int [][] grid;

    Grid(int row,int col){
        this.row=row;
        this.col=col;
        grid=new int[row][col];
    }


    public int getCol() {

        return col;
    }

    public int getRow() {
        return row;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int  getCase (int i , int j ){
        return grid[i][j];

    }

    public int[][] getGrid() {
        return grid;
    }

    public void setGrid(int[][] grid) {
        this.grid = grid;

    }
}
