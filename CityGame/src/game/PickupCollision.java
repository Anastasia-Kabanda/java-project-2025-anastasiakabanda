package game;

import city.cs.engine.*;

public class PickupCollision implements CollisionListener {

    private GameWorld world;

    public PickupCollision(GameWorld w){
        this.world = w;
    }

    @Override
    public void collide(CollisionEvent e) {

        if (e.getOtherBody() instanceof Collectible){
            e.getOtherBody().destroy();
            world.increaseScore();
        }
    }
}