package game;

import city.cs.engine.*;

public class Platform extends StaticBody {

    private static final Shape shape = new BoxShape(3,0.5f);
    private static final BodyImage image =
            new BodyImage("data/platform.png",1f);

    public Platform(World world) {
        super(world, shape);
        addImage(image);
        addImage(image);
    }

}