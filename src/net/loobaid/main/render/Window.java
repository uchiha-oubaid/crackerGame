package net.loobaid.main.render;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;

public class Window extends Canvas implements Runnable {
    private static final int GAME_WIDTH = 800;
    private static final int GAME_HEIGHT = (GAME_WIDTH / 5) * 3;
    private static final String GAME_TITLE = "cracker game 0.0.1-alpha";
    private static final BufferedImage image = new BufferedImage(GAME_WIDTH, GAME_HEIGHT,
            BufferedImage.TYPE_4BYTE_ABGR);
    private int tickCount;
    private boolean running = true;

    private void start() {
        running = true;
        new Thread(this).start();
    }

    private void stop() {
        running = false;
    }

    @Override
    public void run() {
        double drawInterval = 1000000000 / 60.0;
        double delta = 0;
        long lastTime = System.nanoTime();
        long thisTime;
        int frames = 0; // this what will display the frames of the game
        while (running) {
            thisTime = System.nanoTime();
            delta += (thisTime - lastTime) / drawInterval;
            lastTime = thisTime;
            while (delta >= 1) {
                tick();
                delta--;
                render();
            }
            {
                frames++;
            }

            if (System.nanoTime() - lastTime > 1000) {
                lastTime += 1000;
                System.out.println("Fps: " + frames);
                frames = 0;
            }
        }
    }

    private void render() {
        // the buffer strategy (IDK what it does)
        BufferStrategy bs = getBufferStrategy();
        if (bs == null){
            createBufferStrategy(3);
            return;
        }

        // the graphics here...
        Graphics g = bs.getDrawGraphics();
        g.setColor(Color.BLACK);
        g.drawImage(image, 0, 0, null);
        g.dispose();
        bs.show();
    }

    private void tick() { tickCount++; }

    public static void main(String[] args) {
        Window window = new Window();
        window.setMinimumSize(new Dimension(GAME_WIDTH, GAME_HEIGHT));
        window.setMaximumSize(new Dimension(GAME_WIDTH, GAME_HEIGHT));
        window.setPreferredSize(new Dimension(GAME_WIDTH, GAME_HEIGHT));

        JFrame frame = new JFrame(Window.GAME_TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(window);
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // the game loop will run here...
        window.start();
    }
}
