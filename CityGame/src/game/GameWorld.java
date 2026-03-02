package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import game.Player;
import game.Platform;
import game.Collectible;
import game.PickupCollision;

public class GameWorld extends World {

    private Player player;
    private int score = 0;

    public GameWorld(){

        player = new Player(this);
        player.setPosition(new Vec2(0,-5));

        // platform
        Platform p = new Platform(this);
        p.setPosition(new Vec2(0,-10));

        // collectible
        Collectible c = new Collectible(this);
        c.setPosition(new Vec2(0,-7));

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