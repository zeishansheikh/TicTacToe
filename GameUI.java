import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class GameUI extends JFrame implements ActionListener {

    private PremiumButton[][] buttons = new PremiumButton[3][3];
    private GameLogic game = new GameLogic();
    private AIPlayer ai = new AIPlayer();

    private boolean vsAI;
    private char currentPlayer = 'X';
    private boolean aiThinking = false;

    private JLabel statusLabel;
    private PremiumButton backBtn;
    private JPanel mainPanel;

    public GameUI(boolean vsAI) {
        this.vsAI = vsAI;

        setTitle("Tic Tac Toe - Luxury Edition");
        setSize(500, 600); // Restored original size
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main Panel with Gradient & Theme decorations
        mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, StartScreen.currentTheme.bgStart, 
                        0, getHeight(), StartScreen.currentTheme.bgEnd);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                
                // Draw custom theme-specific background patterns
                ThemeDecorator.drawDecorations(g2, StartScreen.currentTheme, getWidth(), getHeight());
            }
        };
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        statusLabel = new JLabel("Player X's Turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Serif", Font.BOLD, 32));
        statusLabel.setForeground(StartScreen.currentTheme.titleColor);
        headerPanel.add(statusLabel, BorderLayout.CENTER);
        headerPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        // Grid Panel for Game Board
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(3, 3, 15, 15));
        gridPanel.setOpaque(false);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new PremiumButton("", StartScreen.currentTheme.cellPrimary, StartScreen.currentTheme.cellShadow);
                buttons[i][j].setFont(new Font("Serif", Font.BOLD, 64)); // Larger font for X/O
                buttons[i][j].addActionListener(this);
                gridPanel.add(buttons[i][j]);
            }
        }

        // Footer with Back Button (Theme Selector removed as requested)
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setOpaque(false);
        footerPanel.setBorder(new EmptyBorder(25, 0, 0, 0));
        
        backBtn = new PremiumButton("Back to Menu", StartScreen.currentTheme.backBtnPrimary, StartScreen.currentTheme.backBtnShadow);
        backBtn.setPreferredSize(new Dimension(200, 50));
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        backBtn.addActionListener(e -> {
            new StartScreen();
            dispose();
        });
        footerPanel.add(backBtn);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(gridPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        
        // Initial theme styling setup
        applyTheme(StartScreen.currentTheme);
        
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (aiThinking) return; // Prevent clicks while AI is calculating

        PremiumButton b = (PremiumButton) e.getSource();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (b == buttons[i][j] && game.isMoveValid(i, j)) {

                    makeMove(i, j, currentPlayer);

                    if (checkGameState()) return;

                    // AI MODE
                    if (vsAI) {
                        aiThinking = true;
                        statusLabel.setText("Computer's Turn...");
                        // Use Timer for slightly delayed AI move to show smooth transition
                        Timer timer = new Timer(500, new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent evt) {
                                int[] move = ai.bestMove(game);
                                if (move[0] != -1 && move[1] != -1) {
                                    makeMove(move[0], move[1], 'O');
                                }
                                aiThinking = false;
                                checkGameState();
                            }
                        });
                        timer.setRepeats(false);
                        timer.start();
                    }
                    // FRIEND MODE
                    else {
                        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                        statusLabel.setText("Player " + currentPlayer + "'s Turn");
                    }
                }
            }
        }
    }

    private void makeMove(int r, int c, char player) {
        game.makeMove(r, c, player);
        buttons[r][c].setText("" + player);
        if (player == 'X') {
            buttons[r][c].setCustomTextColor(StartScreen.currentTheme.playerX);
        } else {
            buttons[r][c].setCustomTextColor(StartScreen.currentTheme.playerO);
        }
    }

    private boolean checkGameState() {
        if (game.checkWin('X')) {
            statusLabel.setText("Player X Wins!");
            showEndDialog("Player X Wins!");
            return true;
        } else if (game.checkWin('O')) {
            String msg = vsAI ? "Computer Wins!" : "Player O Wins!";
            statusLabel.setText(msg);
            showEndDialog(msg);
            return true;
        } else if (game.isFull()) {
            statusLabel.setText("It's a Draw!");
            showEndDialog("It's a Draw!");
            return true;
        }
        
        if (vsAI && !aiThinking) {
            statusLabel.setText("Player X's Turn");
        }
        return false;
    }

    private void applyTheme(GameTheme theme) {
        StartScreen.currentTheme = theme; // Synchronize current global selection
        
        statusLabel.setForeground(theme.titleColor);
        backBtn.setColors(theme.backBtnPrimary, theme.backBtnShadow);
        backBtn.setCustomTextColor(theme.textLight);
        
        // Update all grid cells colors
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setColors(theme.cellPrimary, theme.cellShadow);
                
                // Repaint current symbols with theme colors
                if (game.board[i][j] == 'X') {
                    buttons[i][j].setCustomTextColor(theme.playerX);
                } else if (game.board[i][j] == 'O') {
                    buttons[i][j].setCustomTextColor(theme.playerO);
                } else {
                    buttons[i][j].setCustomTextColor(theme.textLight);
                }
            }
        }
        
        mainPanel.repaint();
    }

    private void showEndDialog(String message) {
        // Custom elegant dialog styling matching active theme
        UIManager.put("OptionPane.background", StartScreen.currentTheme.bgStart);
        UIManager.put("Panel.background", StartScreen.currentTheme.bgStart);
        UIManager.put("OptionPane.messageFont", new Font("Serif", Font.BOLD, 22));
        UIManager.put("OptionPane.messageForeground", StartScreen.currentTheme.titleColor);
        
        JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
        
        // Reset game
        game.resetBoard();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }
        currentPlayer = 'X';
        statusLabel.setText("Player X's Turn");
    }
}
