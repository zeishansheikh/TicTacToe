import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PremiumButton extends JButton {
    private Color primaryColor;
    private Color shadowColor;
    private Color hoverColor;
    private boolean isPressed = false;
    private boolean isHovered = false;
    private Color customTextColor = new Color(255, 253, 240); // Creamy text

    public PremiumButton(String text, Color primary, Color shadow) {
        super(text);
        this.primaryColor = primary;
        this.shadowColor = shadow;
        this.hoverColor = brighten(primary, 1.15f);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setFont(new Font("SansSerif", Font.BOLD, 20));
        setForeground(customTextColor);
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

    private Color brighten(Color c, float factor) {
        int r = Math.min(255, (int)(c.getRed() * factor));
        int g = Math.min(255, (int)(c.getGreen() * factor));
        int b = Math.min(255, (int)(c.getBlue() * factor));
        return new Color(r, g, b);
    }

    public void setCustomTextColor(Color color) {
        this.customTextColor = color;
        setForeground(color);
        repaint();
    }

    public void setColors(Color primary, Color shadow) {
        this.primaryColor = primary;
        this.shadowColor = shadow;
        this.hoverColor = brighten(primary, 1.15f);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int arc = 25;
        int maxShadow = 8;
        int shadowDepth = isPressed ? 2 : maxShadow;
        int yOffset = isPressed ? (maxShadow - 2) : 0;

        // Draw shadow
        g2.setColor(shadowColor);
        g2.fillRoundRect(0, yOffset + shadowDepth, width, height - shadowDepth - yOffset, arc, arc);

        // Draw main body
        g2.setColor(isHovered ? hoverColor : primaryColor);
        g2.fillRoundRect(0, yOffset, width, height - maxShadow, arc, arc);

        // Draw text
        if (getText() != null && !getText().isEmpty()) {
            FontMetrics fm = g2.getFontMetrics();
            int textX = (width - fm.stringWidth(getText())) / 2;
            int textY = yOffset + (height - maxShadow - fm.getHeight()) / 2 + fm.getAscent();
            
            g2.setColor(customTextColor);
            g2.drawString(getText(), textX, textY);
        }

        g2.dispose();
    }
}
