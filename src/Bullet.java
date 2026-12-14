import java.awt.Color;
import java.awt.Graphics;

public class Bullet {

    private double x;
    private double y;

    private double velocityX;
    private double velocityY;

    private double speed = 12;
    private int size = 6;

    public Bullet(double x, double y, double angle) {

        this.x = x;
        this.y = y;

        velocityX = Math.cos(angle) * speed;
        velocityY = Math.sin(angle) * speed;
    }

    public void update() {

        x += velocityX;
        y += velocityY;
    }

    public void draw(Graphics g) {

        g.setColor(Color.YELLOW);

        g.fillOval(
            (int) x - size / 2,
            (int) y - size / 2,
            size,
            size
        );
    }

    public boolean isOutside(int width, int height) {

        return x < 0 || x > width ||
            y < 0 || y > height;
    }
}
