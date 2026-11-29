import javax.swing.JButton;
/** This should fix the issue of not knowing coords, very barebones class
 * that adds something small but crucial
 *
 * the way I made the jbuttons for the actual minesweeper tiles made it impossible to reference them after
 * so this fixes that
 *
 */
public class TileButton extends JButton{

    private int row;
    private int col;

    public TileButton(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}//end of class

