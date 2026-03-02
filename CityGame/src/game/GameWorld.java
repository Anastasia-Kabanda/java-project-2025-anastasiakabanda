package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {

    private Player player;
    private int score = 0;

    public GameWorld(){

        player = new Player(this);
        player.setPosition(new Vec2(0f,-5f));

        // platform
        Platform platform1 = new Platform(this);
        platform1.setPosition(new Vec2(0f,-10f));

        Platform platform2 = new Platform(this);
        platform2.setPosition(new Vec2(8f, -6f));

        Platform platform3 = new Platform(this);
        platform3.setPosition(new Vec2(-6f, -4f));

        // collectible
        Collectible collectible1 = new Collectible(this);
        collectible1.setPosition(new Vec2(7f,-5f));

        Collectible collectible2 = new Collectible(this);
        collectible2.setPosition(new Vec2(-4f,-3f));

        // collision listener
        player.addCollisionListener(new PickupCollision(this));
    }

    public void increaseScore(){
        score++;
    }

    public Player getPlayer(){
        return player;
    }

    public int getScore(){
        return score;
    }
}