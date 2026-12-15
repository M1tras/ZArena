import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class Player {

    private int x = 100;
    private int y = 100;

    private int size = 32;
    private int speed = 4;
    private int health = 100;

    private double angle = 0;

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getSize() {
        return size;
    }

    public void update(KeyHandler keyHandler) {

        if (keyHandler.up) {
            y -= speed;
        }

        if (keyHandler.down) {
            y += speed;
        }

        if (keyHandler.left) {
            x -= speed;
        }

        if (keyHandler.right) {
            x += speed;
        }
    }

    public void aim(MouseHandler mouseHandler) {

        double centerX = x + size / 2.0;
        double centerY = y + size / 2.0;

        double dx = mouseHandler.mouseX - centerX;
        double dy = mouseHandler.mouseY - centerY;

        angle = Math.atan2(dy, dx);
    }

    public Bullet shoot() {

        double centerX = x + size / 2.0;
        double centerY = y + size / 2.0;

        double barrelLength = size / 2.0 + 24;

        double bulletX = centerX +
            Math.cos(angle) * barrelLength;

        double bulletY = centerY +
            Math.sin(angle) * barrelLength;

        return new Bullet(bulletX, bulletY, angle);
    }

    public void draw(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(x + size / 2.0, y + size / 2.0);
        g2.rotate(angle);

        // Player body
        g2.setColor(Color.WHITE);
        g2.fillRect(-size / 2, -size / 2, size, size);

        // Direction indicator / weapon
        g2.setColor(Color.GRAY);
        g2.fillRect(size / 2, -4, 24, 8);

        g2.dispose();
    }
}
