import java.awt.*;
import java.awt.geom.Ellipse2D;

public class ThemeDecorator {

    public static void drawDecorations(Graphics g, GameTheme theme, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw general border overlay
        g2.setColor(theme.borderAccent);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(15, 15, width - 30, height - 30, 20, 20);

        switch (theme) {
            case LUXURY_OLIVE:
                // Draw inner double border
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(22, 22, width - 44, height - 44, 15, 15);
                break;

            case CHERRY_BLOSSOM:
                // Draw scattered flowers in corners
                drawFlower(g2, 45, 45, 30);
                drawFlower(g2, width - 60, 70, 24);
                drawFlower(g2, 60, height - 80, 20);
                drawFlower(g2, width - 70, height - 70, 36);
                drawFlower(g2, 35, height / 2 - 20, 16);
                drawFlower(g2, width - 45, height / 2 + 40, 22);
                break;

            case MIDNIGHT_NEON:
                // Draw cyber grids or neon crosshairs in corners
                g2.setColor(new Color(0, 255, 255, 40));
                g2.setStroke(new BasicStroke(1));
                // Grid lines (vertical and horizontal background lines)
                for (int i = 30; i < width; i += 60) {
                    g2.drawLine(i, 20, i, height - 20);
                }
                for (int i = 30; i < height; i += 60) {
                    g2.drawLine(20, i, width - 20, i);
                }
                
                // Draw glowing cross stars
                drawNeonStar(g2, 50, 50, 15);
                drawNeonStar(g2, width - 50, 50, 15);
                drawNeonStar(g2, 50, height - 50, 15);
                drawNeonStar(g2, width - 50, height - 50, 15);
                break;

            case OCEAN_BREEZE:
                // Draw floating bubbles
                drawBubble(g2, 40, 60, 12);
                drawBubble(g2, 60, 40, 24);
                drawBubble(g2, width - 80, 50, 16);
                drawBubble(g2, width - 50, 120, 28);
                drawBubble(g2, 35, height - 120, 20);
                drawBubble(g2, 80, height - 60, 14);
                drawBubble(g2, width - 70, height - 80, 25);
                break;

            case SUNSET_GLOW:
                // Draw radiating sunset rays
                drawSunsetRays(g2, width, height);
                break;

            case FOREST_MYSTIQUE:
                // Draw elegant leaf designs in the corners
                drawLeaf(g2, 40, 45, 14, 30, Math.toRadians(45));
                drawLeaf(g2, width - 45, 50, 12, 26, Math.toRadians(-30));
                drawLeaf(g2, 50, height - 55, 16, 32, Math.toRadians(120));
                drawLeaf(g2, width - 50, height - 45, 14, 28, Math.toRadians(-45));
                break;
        }

        g2.dispose();
    }

    private static void drawFlower(Graphics2D g2, int x, int y, int size) {
        int petalSize = size / 2;
        // Draw 5 pink petals
        g2.setColor(new Color(255, 180, 200, 160));
        for (int i = 0; i < 5; i++) {
            double angle = i * 2 * Math.PI / 5;
            int px = x + (int) (size / 3.0 * Math.cos(angle)) - petalSize / 2;
            int py = y + (int) (size / 3.0 * Math.sin(angle)) - petalSize / 2;
            g2.fillOval(px, py, petalSize, petalSize);
        }
        // Center yellow bulb
        g2.setColor(new Color(255, 235, 130, 220));
        g2.fillOval(x - size / 6, y - size / 6, size / 3, size / 3);
    }

    private static void drawNeonStar(Graphics2D g2, int x, int y, int size) {
        g2.setColor(new Color(0, 255, 255, 140)); // Cyan glow
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawLine(x - size / 2, y, x + size / 2, y);
        g2.drawLine(x, y - size / 2, x, y + size / 2);
        
        g2.setColor(Color.WHITE);
        g2.fillOval(x - 2, y - 2, 4, 4);
    }

    private static void drawBubble(Graphics2D g2, int x, int y, int size) {
        g2.setColor(new Color(255, 255, 255, 60));
        g2.setStroke(new BasicStroke(1f));
        g2.drawOval(x, y, size, size);
        
        // Highlight white dot
        g2.setColor(new Color(255, 255, 255, 150));
        g2.fillOval(x + size / 4, y + size / 4, size / 5 + 1, size / 5 + 1);
    }

    private static void drawSunsetRays(Graphics2D g2, int width, int height) {
        g2.setColor(new Color(255, 255, 255, 22)); // Subtle white overlay
        int cx = width / 2;
        int cy = height + 100;
        int rayCount = 10;
        for (int i = 0; i <= rayCount; i++) {
            double angle = Math.PI + (i * Math.PI / rayCount);
            int x2 = cx + (int) (width * 2 * Math.cos(angle));
            int y2 = cy + (int) (width * 2 * Math.sin(angle));
            g2.setStroke(new BasicStroke(6));
            g2.drawLine(cx, cy, x2, y2);
        }
    }

    private static void drawLeaf(Graphics2D g2, int x, int y, int w, int h, double rotation) {
        Graphics2D gLeaf = (Graphics2D) g2.create();
        gLeaf.translate(x, y);
        gLeaf.rotate(rotation);
        
        // Draw leaf green backing
        gLeaf.setColor(new Color(34, 139, 34, 50));
        gLeaf.fillOval(-w / 2, -h / 2, w, h);
        
        // Leaf stem line
        gLeaf.setColor(new Color(255, 255, 255, 90));
        gLeaf.setStroke(new BasicStroke(1));
        gLeaf.drawLine(0, -h / 2, 0, h / 2);
        
        gLeaf.dispose();
    }
}
