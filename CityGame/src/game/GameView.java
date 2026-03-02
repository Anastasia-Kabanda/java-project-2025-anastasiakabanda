package game;

import city.cs.engine.UserView;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.ImageIcon;

public class GameView extends UserView {

    private GameWorld world;
    private Image background;

    public GameView(GameWorld w, int width, int height) {
        super(w, width, height);
        this.world = w;
        background = new ImageIcon("data/background.png").getImage();
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    @Override
    protected void paintForeground(Graphics2D g){

        // Draw coins
        for(int i = 0; i < world.getScore(); i++){
            g.drawImage(
                    new javax.swing.ImageIcon("data/collect.png").getImage(),
                    10 + i*35,   // spacing between coins
                    10,          // vertical position
                    32,          // width of each coin
                    32,          // height of each coin
                    this
            );
        }
    }
}