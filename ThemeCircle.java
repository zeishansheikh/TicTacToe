import javax.swing.*;
import java.awt.*;

public class ThemeCircle extends JButton {
    private GameTheme theme;
    private boolean isSelected;

    public ThemeCircle(GameTheme theme, boolean selected) {
        this.theme = theme;
        this.isSelected = selected;
        setToolTipText(theme.name);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setPreferredSize(new Dimension(32, 32));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public GameTheme getTheme() {
        return theme;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int size = Math.min(getWidth(), getHeight()) - 6;
        int x = (getWidth() - size) / 2;
        int y = (getHeight() - size) / 2;

        // Draw selection ring
        if (isSelected) {
            g2.setColor(theme.menuBtnPrimary);
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawOval(x - 3, y - 3, size + 6, size + 6);
        }

        // Draw split color circle representing the theme
        g2.setClip(new java.awt.geom.Ellipse2D.Double(x, y, size, size));
        
        // Left side: background/primary color
        g2.setColor(theme.bgStart);
        g2.fillRect(x, y, size / 2, size);
        
        // Right side: accent/menu button color
        g2.setColor(theme.menuBtnPrimary);
        g2.fillRect(x + size / 2, y, size / 2, size);

        // Clear clip to draw the border
        g2.setClip(null);
        g2.setColor(new Color(255, 255, 255, 120));
        g2.setStroke(new BasicStroke(1));
        g2.drawOval(x, y, size, size);

        g2.dispose();
    }
}
