package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Player extends Walker {

    private static final Shape playerShape = new BoxShape(0.5f,1f);
    private static final BodyImage image =
            new BodyImage("data/player.png", 2f);

    public Player(World world) {
        super(world, playerShape);
        addImage(image);
    }

}