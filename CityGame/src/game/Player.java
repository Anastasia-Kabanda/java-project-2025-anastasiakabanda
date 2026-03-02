package game;

import city.cs.engine.*;

public class Player extends Walker {

    private static final Shape playerShape = new BoxShape(0.5f,1f);

    private BodyImage rightImage =
            new BodyImage("data/player.png", 2f);

    private BodyImage leftImage =
            new BodyImage("data/player_left.png", 2f);

    private boolean facingRight = true;

    public Player(World world) {
        super(world, playerShape);
        addImage(rightImage);
    }

    public void moveLeft(){
        startWalking(-5);

        if(facingRight){
            removeAllImages();
            addImage(leftImage);
            facingRight = false;
        }
    }

    public void moveRight(){
        startWalking(5);

        if(!facingRight){
            removeAllImages();
            addImage(rightImage);
            facingRight = true;
        }
    }
}