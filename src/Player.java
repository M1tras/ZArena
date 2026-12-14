import java.awt.Color;
import java.awt.Graphics;

public class Player {

    private int x = 100;
    private int y = 100;

    private int size = 32;
    private int speed = 4;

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

    public void draw(Graphics g) {

        g.setColor(Color.WHITE);
        g.fillRect(x, y, size, size);
    }
}
