import javax.swing.*;
import java.awt.*;

public class TileButton extends JButton {

    private char value = ' ';

    public TileButton() {
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
    }

    public void setValue(char v) {
        value = v;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        // background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);

        // draw tile
        if (value == 'B' || value == 'W') {
            g2.setColor(value == 'B'
                    ? UITheme.TILE_BLACK
                    : UITheme.TILE_WHITE);

            int pad = 14;
            g2.fillOval(pad, pad,
                    getWidth() - 2 * pad,
                    getHeight() - 2 * pad);
        }
    }
}
