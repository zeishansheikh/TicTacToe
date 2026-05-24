import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class StartScreen extends JFrame {

    public static GameTheme currentTheme = GameTheme.LUXURY_OLIVE;

    private JLabel title;
    private JLabel titleShadow;
    private PremiumButton aiBtn;
    private PremiumButton friendBtn;
    private ThemeToggleButton toggleThemeBtn;
    private JPanel panel;
    private JLabel themeLabel;
    private List<ThemeCircle> themeCircles = new ArrayList<>();
    private JPanel swatchesPanel;

    public StartScreen() {
        setTitle("Tic Tac Toe - Luxury Edition");
        setSize(550, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Gradient Background Panel with theme patterns
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, currentTheme.bgStart,
                        getWidth(), getHeight(), currentTheme.bgEnd);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                
                // Draw custom theme-specific background patterns
                ThemeDecorator.drawDecorations(g2, currentTheme, getWidth(), getHeight());
            }
        };

        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);

        // Title
        title = new JLabel("TIC TAC TOE");
        title.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 48));
        title.setForeground(currentTheme.titleColor);
        
        // Title shadow effect for 3D feel
        titleShadow = new JLabel("TIC TAC TOE");
        titleShadow.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 48));
        titleShadow.setForeground(currentTheme.titleShadow);
        
        JPanel titlePanel = new JPanel(null);
        titlePanel.setPreferredSize(new Dimension(350, 70));
        titlePanel.setOpaque(false);
        
        titleShadow.setBounds(4, 4, 350, 60);
        title.setBounds(0, 0, 350, 60);
        
        titlePanel.add(title);
        titlePanel.add(titleShadow);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(titlePanel, gbc);

        // Buttons using our Premium 3D Button
        aiBtn = new PremiumButton("Play with Computer", currentTheme.menuBtnPrimary, currentTheme.menuBtnShadow);
        aiBtn.setPreferredSize(new Dimension(280, 55));
        friendBtn = new PremiumButton("Play with Friend", currentTheme.menuBtnPrimary, currentTheme.menuBtnShadow);
        friendBtn.setPreferredSize(new Dimension(280, 55));

        gbc.gridy = 1;
        panel.add(aiBtn, gbc);

        gbc.gridy = 2;
        panel.add(friendBtn, gbc);

        // Bottom Container Panel for Theme Toggle + Swatches
        JPanel bottomContainerPanel = new JPanel();
        bottomContainerPanel.setLayout(new BoxLayout(bottomContainerPanel, BoxLayout.Y_AXIS));
        bottomContainerPanel.setOpaque(false);

        // Toggle Button panel (for centering)
        JPanel togglePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        togglePanel.setOpaque(false);
        toggleThemeBtn = new ThemeToggleButton();
        togglePanel.add(toggleThemeBtn);
        bottomContainerPanel.add(togglePanel);

        // Theme selection panel (hidden by default)
        swatchesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        swatchesPanel.setOpaque(false);
        swatchesPanel.setVisible(false);

        themeLabel = new JLabel("Theme: ");
        themeLabel.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 16));
        themeLabel.setForeground(currentTheme.titleColor);
        swatchesPanel.add(themeLabel);

        for (GameTheme t : GameTheme.values()) {
            ThemeCircle circle = new ThemeCircle(t, t == currentTheme);
            circle.addActionListener(e -> {
                applyTheme(t);
            });
            themeCircles.add(circle);
            swatchesPanel.add(circle);
        }
        bottomContainerPanel.add(swatchesPanel);

        // Action for toggle button
        toggleThemeBtn.addActionListener(e -> {
            boolean visible = !swatchesPanel.isVisible();
            swatchesPanel.setVisible(visible);
            revalidate();
            repaint();
        });

        gbc.gridy = 3;
        panel.add(bottomContainerPanel, gbc);

        add(panel);

        // Actions
        aiBtn.addActionListener(e -> {
            new GameUI(true);
            dispose();
        });

        friendBtn.addActionListener(e -> {
            new GameUI(false);
            dispose();
        });

        // Initialize colors correctly
        applyTheme(currentTheme);

        setVisible(true);
    }

    private void applyTheme(GameTheme theme) {
        currentTheme = theme;
        
        // Update Title colors
        title.setForeground(theme.titleColor);
        titleShadow.setForeground(theme.titleShadow);
        
        // Update Menu buttons colors
        aiBtn.setColors(theme.menuBtnPrimary, theme.menuBtnShadow);
        aiBtn.setCustomTextColor(theme.textLight);
        friendBtn.setColors(theme.menuBtnPrimary, theme.menuBtnShadow);
        friendBtn.setCustomTextColor(theme.textLight);
        
        // Update Theme label color
        themeLabel.setForeground(theme.titleColor);
        
        // Update swatch selections
        for (ThemeCircle tc : themeCircles) {
            tc.setSelected(tc.getTheme() == currentTheme);
        }
        
        // Repaint the main background panel
        panel.repaint();
    }
}
