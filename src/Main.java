import javax.swing.*;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.Random;
import java.awt.Color;
void main() {

    String[] difficulties = {"Easy(N/A)", "Medium", "Hard(N/A)"};
    Random rand = new Random();
    SwingUtilities.invokeLater(() -> {
        JComboBox<String> difficultySelector = new JComboBox<>(difficulties);
        JButton startButton = new JButton("Start");
        JLabel victoryCount = new JLabel("0 Dubs");

        AtomicInteger dubs = new AtomicInteger();   //we're modifying from the another lambda(?) so this is critical

        JFrame frame = new JFrame("RTK's Sweeper");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(655, 655); //smallest(?) ratio that allows for text still

        JPanel panel = new JPanel();

        JPanel mines = new JPanel();
        mines.setLayout(new GridLayout(16, 16));  //just technical buffer setting

        panel.add(difficultySelector);
        panel.add(startButton);
        panel.add(victoryCount);

        frame.add(mines, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.NORTH);

        frame.setVisible(true);

        startButton.addActionListener(e -> {
            mines.removeAll();    //allows user to reset mid-game
            mines.revalidate();
            mines.repaint();
            String diff = (String) difficultySelector.getSelectedItem();
            int bombs;
            int length;
            switch (diff) {
                case "Easy" -> {
                    length = 16;  //9
                    bombs = 40;  //10
                }
                case "Medium" -> {
                    length = 16;
                    bombs = 40;
                }
                case "Hard" -> {
                    length = 16;  //22
                    bombs = 40;  //99
                }
                default -> {
                    length = 16;
                    bombs = 40;
                }
            };
            //victoryCount.setText(dubs + " Dubs");    //schedule feature, maintained win count
            Board ourBoard = new Board(length);
            mines.setLayout(new GridLayout(length, length));
            ArrayList<TileButton> jbuttonRefs = new ArrayList<>();  //allows modification because of the way I made the jbuttons
            for (int i = 0; i < length; i++) {
                for (int j = 0; j < length; j++) {
                    TileButton tile = new TileButton(i, j);
                    jbuttonRefs.add(tile);
                    tile.setBackground(new Color(0, 210, 0));
                    tile.addActionListener(y -> {
                        TileButton temp = (TileButton) y.getSource();
                        if ((ourBoard.getTile(temp.getRow(), temp.getCol())) == null) { //guarantees first input
                            ArrayList<Integer> bombSpots = new ArrayList<>();
                            while (bombSpots.size() < bombs) {
                                boolean isInArray = false;
                                int bombas = rand.nextInt(length * length) + 1;
                                int clicked = (temp.getRow() * length) + temp.getCol() + 1;
                                for (Integer inArray : bombSpots) {
                                    if ((bombas == inArray) || (bombas == clicked)) {
                                        isInArray = true;
                                    }
                                }
                                if (isInArray) {
                                    continue;
                                } else {
                                    bombSpots.add(bombas);
                                }
                            }
                            ourBoard.makeBoard(bombSpots);
                            ourBoard.getTile(temp.getRow(), temp.getCol()).reveal();
                            ourBoard.updateBoard(temp.getRow(), temp.getCol());
                            reColorTiles(jbuttonRefs, length, ourBoard);
                        } else {
                            if (ourBoard.getTile(temp.getRow(), temp.getCol()).reveal()) {
                                ourBoard.getTile(temp.getRow(), temp.getCol()).conceal();  //bypass logic error in the updateBoard method
                                ourBoard.updateBoard(temp.getRow(), temp.getCol());
                                reColorTiles(jbuttonRefs, length, ourBoard);
                                int concealed  = 0;  //variable for win condition
                                for (int m = 0; m < length; m++) {
                                    for (int n = 0; n < length; n++) {
                                        if (!ourBoard.getTile(m, n).isRevealed()) {
                                            concealed++;
                                        }
                                    }
                                }
                                if (concealed == bombs) {  //end game on a win
                                    mines.removeAll();
                                    mines.revalidate();
                                    JLabel gameWon = new JLabel("You Win!");
                                    dubs.getAndIncrement();
                                    mines.add(gameWon);
                                    frame.repaint();
                                }
                            } else {  //end game on a loss
                                mines.removeAll();
                                mines.revalidate();
                                JLabel gameEnd = new JLabel("Game Over, Clicked a Bomb");
                                mines.add(gameEnd);
                                frame.repaint();
                            }
                        }
                    });
                    mines.add(tile);
                }
            }
            mines.repaint();


        });//end of startbutton add action listener




    });//end of swingutilities


}//end of class

public void reColorTiles(ArrayList<TileButton> buttonRefs, int wid, Board minesBoard) {
    for (int m = 0; m < wid; m++) {     //go through all of them and repaint accordingly
        for (int n = 0; n < wid; n++) {
            if (minesBoard.getTile(m, n).isRevealed()) {
                if (minesBoard.getTile(m, n).getContacts() == 0) {

                } else {
                    buttonRefs.get(m * wid + n).setText(String.valueOf(minesBoard.getTile(m, n).getContacts()));

                }
                buttonRefs.get(m * wid + n).setBackground(new Color(170, 210, 0));
            }
        }
    }
}
