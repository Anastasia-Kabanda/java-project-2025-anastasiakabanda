package game;

import city.cs.engine.UserView;
import city.cs.engine.World;
import java.awt.Graphics2D;

public class GameView extends UserView {

    private GameWorld world;

    public GameView(World w, int width, int height) {
        super(w, width, height);
    }

    protected void paintForeground(Graphics2D g){
        g.drawString("Score: " + world.getScore(), 10, 20);
    }
}
