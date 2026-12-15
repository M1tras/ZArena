import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Graphics;

public class Zombie {

    private double x;
    private double y;

    private int size = 32;
    private double speed = 1.5;

    private double angle;

    public Zombie(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void update(Player player) {

        double dx = player.getX() + player.getSize() / 2.0
            - (x + size / 2.0);

        double dy = player.getY() + player.getSize() / 2.0
            - (y + size / 2.0);

        double distance = Math.sqrt(dx * dx + dy * dy);

        double stopDistance = (size + player.getSize()) / 2.0;

        if (distance > stopDistance) {

            double movement = Math.min(speed, distance - stopDistance);

            x += (dx / distance) * movement;
            y += (dy / distance) * movement;

            if (distance > 0) {
                angle = Math.atan2(dy, dx);
            }
        }
    }

    public void draw(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(x + size / 2.0, y + size / 2.0);
        g2.rotate(angle);

        // Zombie body
        g2.setColor(Color.GREEN);
        g2.fillRect(-size / 2, -size / 2, size, size);

        // Arms
        g2.setColor(new Color(70, 120, 40));

        g2.fillRect(size / 2, -14, 14, 8);
        g2.fillRect(size / 2, 6, 14, 8);

        g2.dispose();
    }

}
