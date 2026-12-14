import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

public class GamePanel extends JPanel {

    private final KeyHandler keyHandler = new KeyHandler();
    private final Player player = new Player();

    public GamePanel() {

        setPreferredSize(new Dimension(1280, 720));

        setBackground(Color.BLACK);
        setDoubleBuffered(true);

        addKeyListener(keyHandler);
        setFocusable(true);

        Timer timer = new Timer(16, e -> {

            update();
            repaint();

        });

        timer.start();
    }

    public void update() {

        player.update(keyHandler);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        player.draw(g);
    }
}
