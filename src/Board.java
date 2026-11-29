import java.util.ArrayList;

/** decently simple, just declare and initialize
 *
 */
public class Board {

    private Tile[][] tiles;

    public Board(int length) {
        tiles = new Tile[length][length];
    }

    public Tile getTile(int row, int col) {
        return tiles[row][col];
    }

    public void makeBoard(ArrayList<Integer> bombs) {
        int spot = 1;
        boolean bomb = false;
        for (int i = 0; i < tiles.length; i++) {
            for (int j = 0; j < tiles[i].length; j++) {
                for (Integer danger : bombs) {
                    if (spot == danger) {
                        bomb = true;
                        break;
                    }
                }
                if (bomb) {
                    tiles[i][j] = new Tile(true);
                } else {
                    tiles[i][j] = new Tile(false);
                }
                spot++;
                bomb = false;
            }
        }
        numberTiles();
    }

    public void numberTiles() {
        int contacts = 0;
        for (int i = 0; i < (tiles.length); i++) {
            for (int j = 0; j < (tiles[i].length); j++) {
                try {
                    if (tiles[i - 1][j - 1].isABomb()) {
                        contacts++;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {

                }
                try {
                    if (tiles[i - 1][j].isABomb()) {
                        contacts++;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {

                }

                try {
                    if (tiles[i - 1][j + 1].isABomb()) {
                        contacts++;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {

                }

                try {
                    if (tiles[i][j - 1].isABomb()) {
                        contacts++;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {

                }

                try {
                    if (tiles[i][j + 1].isABomb()) {
                        contacts++;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {

                }

                try {
                    if (tiles[i + 1][j - 1].isABomb()) {
                        contacts++;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {

                }

                try {
                    if (tiles[i + 1][j].isABomb()) {
                        contacts++;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {

                }

                try {
                    if (tiles[i + 1][j + 1].isABomb()) {
                        contacts++;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {

                }

                tiles[i][j].setContacts(contacts);
                contacts = 0;
            }
        }

    }

    public void updateBoard(int row, int col) {
        if (tiles[row][col].isRevealed()) {
            return;
        }

        tiles[row][col].reveal();

        if (tiles[row][col].getContacts() > 0) {
            return;
        } else {
            try {   //here I choose to check them individually, it's just what I'm familiar with
		    //don't wanna try something new that might screw everything up
                Tile checkTile = tiles[row - 1][col - 1];
                updateBoard(row - 1, col - 1);
            } catch (ArrayIndexOutOfBoundsException e) {

            }
            try {
                Tile checkTile = tiles[row - 1][col];
                updateBoard(row - 1, col);
            } catch (ArrayIndexOutOfBoundsException e) {

            }
            try {
                Tile checkTile = tiles[row - 1][col + 1];
                updateBoard(row - 1, col + 1);
            } catch (ArrayIndexOutOfBoundsException e) {

            }
            try {
                Tile checkTile = tiles[row][col - 1];
                updateBoard(row, col - 1);
            } catch (ArrayIndexOutOfBoundsException e) {

            }
            try {
                Tile checkTile = tiles[row][col + 1];
                updateBoard(row, col + 1);
            } catch (ArrayIndexOutOfBoundsException e) {

            }
            try {
                Tile checkTile = tiles[row + 1][col - 1];
                updateBoard(row + 1, col - 1);
            } catch (ArrayIndexOutOfBoundsException e) {

            }
            try {
                Tile checkTile = tiles[row + 1][col];
                updateBoard(row + 1, col);
            } catch (ArrayIndexOutOfBoundsException e) {

            }
            try {
                Tile checkTile = tiles[row + 1][col + 1];
                updateBoard(row + 1, col + 1);
            } catch (ArrayIndexOutOfBoundsException e) {

            }
        }

    }

}//end of class
