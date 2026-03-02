package game;

import city.cs.engine.*;


import javax.swing.JFrame;

import java.awt.*;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Your main game entry point
 */
public class Game {


    /** Initialise a new Game. */
    public Game() {

        //1. make your game world
        GameWorld world = new GameWorld();


        //2. make a view to look into the game world (adjusted to use GameView instead)
        GameView view = new GameView(world, 500, 500);
        //optional: draw a 1-metre grid over the view
        //view.setGridResolution(1);


        //3. create a Java window (frame) and add the game
        //   view to it
        final JFrame frame = new JFrame("City Game");
        frame.add(view);

        // add keyboard controls
        view.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e){
                if(e.getKeyCode() == KeyEvent.VK_LEFT){
                    world.getPlayer().moveLeft();
                }
                if(e.getKeyCode() == KeyEvent.VK_RIGHT){
                    world.getPlayer().moveRight();
                }
                if(e.getKeyCode() == KeyEvent.VK_SPACE){
                    world.getPlayer().jump(10);
                }
            }

            public void keyReleased(KeyEvent e){
                if(e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_RIGHT){
                    world.getPlayer().stopWalking();
                }
            }
        });

        // enable the frame to quit the application
        // when the x button is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        // don't let the frame be resized
        frame.setResizable(false);
        // size the frame to fit the world view
        frame.pack();
        // finally, make the frame visible
        frame.setVisible(true);

        view.requestFocus();

        //optional: uncomment this to make a debugging view
        //  JFrame debugView = new DebugViewer(world, 500, 500);

        // start our game world simulation!
        world.start();


    }

    /** Run the game. */
    public static void main(String[] args) {

        new Game();
    }
}
