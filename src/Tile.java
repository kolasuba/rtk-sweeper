public class Tile {

    private final boolean isBomb;
    private boolean revealed;
    private int contacts;
    //each tile = object - stores if revealed and if is bomb + how many bombs in contact with

    public Tile(boolean isBomb) {
        this.isBomb = isBomb;
    }

    public void setContacts(int contacts) {
        if (!isBomb) {
            this.contacts = contacts;
        }
        /**in minesweeper, if a tile is a bomb then we can't really use the information of how many bombs
         * it's touching, doing this I believe will make sure it stays at 0 so if in any case it gets
         * revealed somehow, it won't display a number
         */
    }

    public boolean reveal() {
        if (this.isBomb) {
            return false;
        } else {
            this.revealed = true;
            return true;
        }
        //I've set the logic, so now theoretically any all revealed tiles are bombs
        //I don't quite yet fully understand the implications of this
        //and I might be screwing myself over big time by adding this extra layer
        //we'll see, I suppose
    }

    public int getContacts() {
        return this.contacts;
    }

    public boolean isRevealed() {
        return this.revealed;
    }

    public boolean isABomb() {
        return this.isBomb;
    }

    public void conceal() {
        this.revealed = false;
    }

}//end of class
