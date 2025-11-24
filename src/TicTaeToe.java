import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class TicTaeToe {
    // game window
    int boardWidth=600;
    int  boardHeight=650; //50px for the text panel on top


    JFrame frame = new JFrame("Tic_Tac_Toe"); // "Tic_Tac_Toe" to have a title to the window :)
    JLabel textlabel= new JLabel();
    JPanel textpanel = new JPanel();
    JPanel boardpanel = new JPanel();

    JButton[][] board= new JButton[3][3];
    String playerX= "X";
    String playerO="O";
    String currentPlayer= playerX;
    

    //to check of the winner
    boolean gameOver = false;

    //check of tie
    int turns= 0;

    //to restart
       JButton restart = new JButton("Restart Game");


    TicTaeToe(){
        frame.setVisible(true);
        frame.setSize(boardWidth,boardHeight);
        frame.setLocationRelativeTo(null);//open the frame window at the center
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        textlabel.setBackground(Color.pink);
        textlabel.setForeground(Color.white);
        textlabel.setFont(new Font("Arial", Font.BOLD ,50));
        textlabel.setHorizontalAlignment(JLabel.CENTER); // centre the text
        textlabel.setText("Tic_Tac_Toe");
        textlabel.setOpaque(true);


        textpanel.setLayout(new BorderLayout());
        textpanel.add(textlabel);
        frame.add(textpanel, BorderLayout.NORTH);

        boardpanel.setLayout(new GridLayout(3,3)); // to create 3 by 3 grid
        boardpanel.setBackground(Color.pink);
        frame.add(boardpanel);

        restart.setBackground(Color.white);
        restart.setForeground(Color.pink);
        restart.setFont(new Font("Arial", Font.BOLD ,35));
        restart.setFocusable(false);
        restart.setText("Restart the game :)");
        restart.setFocusable(false);
        restart.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resetGame();
            }
        });

        frame.add(restart, BorderLayout.SOUTH);
       

        for(int r=0 ;r<3;r++){
            for(int c=0 ; c<3;c++){
                JButton tile =new JButton();
                
                board[r][c]=tile;
                boardpanel.add(tile);
                tile.setBackground(Color.PINK);
                tile.setForeground(Color.WHITE);
                tile.setFont(new Font ("arial",Font.BOLD , 120));
                tile.setFocusable(false);
                //tile.setText(currentPlayer);
                tile.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e){
                        if(gameOver) return;
                        JButton tile=(JButton) e.getSource();
                        if(tile.getText() == ""){
                        tile.setText(currentPlayer);
                        turns++;
                        checkWinner();
                        if(!gameOver){
                            currentPlayer= currentPlayer == playerX ? playerO : playerX;
                            textlabel.setText(currentPlayer + " 's turn");
                        }
                      
                        
                        
                        }
                        

                    }
                });

            }
        }


    }

    void checkWinner(){
        //horizontal
        for(int r=0 ;r<3 ; r++){
            if(board[r][0].getText() == "")continue;

            if(board[r][0].getText() == board[r][1].getText()&& board[r][1].getText() == board[r][2].getText()){
                for(int i=0 ; i<3 ; i++){
                    setWinner(board[r][i]);
                }
                gameOver=true;
                return;

            }
        }

        //vertical
        for(int c=0; c<3 ; c++){
            if(board[0][c].getText() == "") continue;
             if(board[0][c].getText() == board[1][c].getText()&& board[1][c].getText() == board[2][c].getText()){
                for(int s=0 ; s<3 ; s++){
                    setWinner(board[s][c]);
                }
                gameOver=true;
                return;

            }
        }
        
        //diagonally
        if(board[0][0].getText() == board[1][1].getText() && board[1][1].getText() == board[2][2].getText() && board[0][0].getText()!= "" ){
             for(int s=0 ; s<3 ; s++){
                    setWinner(board[s][s]);
                }
            gameOver=true;
            return;
    }
        //anti-diagonally
        if(board[0][2].getText() == board[1][1].getText() && board[1][1].getText() == board[2][0].getText() && board[2][0].getText()!= "" ){
             
                    setWinner(board[0][2]);
                    setWinner(board[1][1]);
                    setWinner(board[2][0]);

                
            gameOver=true;
            return;
    }

    if(turns == 9){
        for(int r=0 ;r<3 ;r++){
            for(int c=0 ;c<3 ;c++){
                setTie(board[r][c]);
            }
        }
        gameOver = true;
        
    }

     
    
}
    void setWinner(JButton tile){
        tile.setForeground(Color.PINK);
        tile.setBackground(Color.black);
        textlabel.setText(currentPlayer + "  is the winner!");


     }

     void setTie(JButton tile){
        tile.setBackground(Color.black);
        tile.setForeground(Color.pink);
        textlabel.setText("Tie!" );
     }
     void resetGame() {
        currentPlayer = playerX;
        gameOver = false;
        turns = 0;
        textlabel.setText("Tic Tac Toe");

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c].setText("");
                board[r][c].setForeground(Color.WHITE);
                board[r][c].setBackground(Color.PINK);
            }
        }
    }

}
