import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Point2D;

public class ThemeToggleButton extends JButton {
    private boolean isHovered = false;
    private boolean isPressed = false;

    public ThemeToggleButton() {
        setToolTipText("Choose Theme");
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setPreferredSize(new Dimension(50, 50));
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                isPressed = true;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                isPressed = false;
                repaint();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                isPressed = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int size = Math.min(getWidth(), getHeight()) - 10;
        int x = (getWidth() - size) / 2;
        int y = (getHeight() - size) / 2;
        
        int yOffset = isPressed ? 2 : 0;
        int shadowDepth = isPressed ? 1 : 4;

        // Draw shadow circle
        g2.setColor(new Color(20, 20, 20, 70));
        g2.fillOval(x, y + yOffset + shadowDepth, size, size);

        // Draw main gradient circle
        g2.setClip(new java.awt.geom.Ellipse2D.Double(x, y + yOffset, size, size));
        
        // Multi-color linear gradient representing the theme palettes
        Point2D start = new Point2D.Float(x, y + yOffset);
        Point2D end = new Point2D.Float(x + size, y + yOffset + size);
        float[] fractions = {0.0f, 0.25f, 0.5f, 0.75f, 1.0f};
        Color[] colors = {
            new Color(255, 105, 180), // Cherry Blossom Pink
            new Color(138, 43, 226),  // Midnight Neon Purple
            new Color(0, 191, 255),   // Ocean Breeze Light Blue
            new Color(255, 99, 71),    // Sunset Glow Orange
            new Color(46, 139, 87)     // Forest Mystique Green
        };
        
        LinearGradientPaint gp = new LinearGradientPaint(start, end, fractions, colors);
        g2.setPaint(gp);
        g2.fillRect(x, y + yOffset, size, size);
        g2.setClip(null);

        // Draw selection ring / highlight on hover
        if (isHovered) {
            g2.setColor(new Color(255, 255, 255, 200));
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawOval(x - 2, y + yOffset - 2, size + 4, size + 4);
        } else {
            g2.setColor(new Color(255, 255, 255, 120));
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawOval(x, y + yOffset, size, size);
        }

        // Draw a paint palette center symbol
        int cx = x + size / 2;
        int cy = y + yOffset + size / 2;
        g2.setColor(Color.WHITE);
        g2.fillOval(cx - 7, cy - 7, 5, 5);
        g2.fillOval(cx + 2, cy - 7, 5, 5);
        g2.fillOval(cx - 7, cy + 2, 5, 5);
        g2.fillOval(cx + 2, cy + 2, 5, 5);

        g2.dispose();
    }
}
