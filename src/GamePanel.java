
import javax.swing.JPanel;
import javax.swing.Timer;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import java.util.ArrayList;
import java.util.List;

public class GamePanel extends JPanel {

    private final KeyHandler keyHandler = new KeyHandler();
    private final MouseHandler mouseHandler = new MouseHandler();
    private final Player player = new Player();
    private final Zombie zombie  = new Zombie(500, 300);

    private final List<Bullet> bullets = new ArrayList<>();

    private long lastShotTime = 0;
    private long fireDelay = 200;

    public GamePanel() {

        setPreferredSize(new Dimension(1280, 720));

        setBackground(Color.BLACK);
        setDoubleBuffered(true);
        setFocusable(true);

        addKeyListener(keyHandler);

        addMouseMotionListener(mouseHandler);
        addMouseListener(mouseHandler);

        Timer timer = new Timer(16, e -> {

            update();
            repaint();

        });

        timer.start();
    }

    public void update() {

        // Player movement
        player.update(keyHandler);

        // Player rotation
        player.aim(mouseHandler);

        // Zombie movement
        zombie.update(player);

        // Shooting
        long currentTime = System.currentTimeMillis();

        if (mouseHandler.shooting &&
            currentTime - lastShotTime >= fireDelay) {

            bullets.add(player.shoot());

            lastShotTime = currentTime;
        }

        // Move every bullet
        for (Bullet bullet : bullets) {

            bullet.update();
        }

        // Remove bullets outside the window
        bullets.removeIf(bullet ->
            bullet.isOutside(getWidth(), getHeight())
        );
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        zombie.draw(g);

        player.draw(g);

        for (Bullet bullet : bullets) {

            bullet.draw(g);
        }
    }
}
