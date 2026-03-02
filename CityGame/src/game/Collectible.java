package game;

import city.cs.engine.*;

public class Collectible extends StaticBody {

    private static final Shape shape = new CircleShape(0.5f);
    private static final BodyImage image =
            new BodyImage("data/collect.png",1f);

    public Collectible(World world) {
        super(world, shape);
        addImage(image);
    }

}