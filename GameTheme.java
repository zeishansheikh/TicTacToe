import java.awt.Color;

public enum GameTheme {
    LUXURY_OLIVE(
        "Luxury Olive",
        new Color(255, 253, 240), new Color(225, 220, 200), // bgStart, bgEnd
        new Color(200, 190, 170, 100), // borderAccent
        new Color(85, 107, 47), new Color(200, 190, 170), // titleColor, titleShadow
        new Color(107, 142, 35), new Color(60, 80, 20), // menuBtnPrimary, menuBtnShadow
        new Color(245, 240, 220), new Color(200, 195, 175), // cellPrimary, cellShadow
        new Color(85, 107, 47), new Color(212, 175, 55), // playerX, playerO
        new Color(140, 150, 110), new Color(100, 110, 80), // backBtnPrimary, backBtnShadow
        new Color(255, 253, 240), // textLight
        new Color(85, 107, 47) // textDark
    ),
    CHERRY_BLOSSOM(
        "Cherry Blossom",
        new Color(255, 240, 245), new Color(255, 205, 225), // Lavender blush to soft pink
        new Color(240, 180, 200, 100),
        new Color(199, 21, 133), new Color(240, 180, 200), // Medium violet red, shadow
        new Color(255, 105, 180), new Color(180, 50, 110), // Hot pink primary, shadow
        new Color(255, 230, 238), new Color(240, 190, 205), // light pink cell, shadow
        new Color(199, 21, 133), new Color(219, 112, 147), // X: dark pink, O: pale violet red
        new Color(219, 112, 147), new Color(170, 70, 100), // backBtn
        new Color(255, 253, 240),
        new Color(199, 21, 133)
    ),
    MIDNIGHT_NEON(
        "Midnight Neon",
        new Color(10, 10, 30), new Color(25, 15, 50), // dark blue to dark violet
        new Color(100, 50, 150, 100),
        new Color(0, 255, 255), new Color(75, 0, 130), // Cyan title, Indigo shadow
        new Color(138, 43, 226), new Color(75, 0, 130), // Blue-violet primary, shadow
        new Color(25, 25, 60), new Color(15, 15, 40), // dark cell, darker shadow
        new Color(0, 255, 255), new Color(255, 0, 127), // X: Cyan, O: Neon Pink
        new Color(75, 0, 130), new Color(40, 0, 80),
        new Color(0, 255, 255),
        new Color(0, 255, 255)
    ),
    OCEAN_BREEZE(
        "Ocean Breeze",
        new Color(224, 255, 255), new Color(135, 206, 235), // Light cyan to sky blue
        new Color(100, 180, 220, 100),
        new Color(0, 100, 80), new Color(175, 218, 230), // Deep teal title, light blue shadow
        new Color(0, 128, 128), new Color(0, 70, 70), // Teal, dark teal shadow
        new Color(240, 255, 255), new Color(180, 220, 225), // Azure cell
        new Color(0, 100, 80), new Color(255, 127, 80), // X: deep teal, O: coral
        new Color(70, 130, 180), new Color(40, 80, 120),
        new Color(240, 255, 255),
        new Color(0, 100, 80)
    ),
    SUNSET_GLOW(
        "Sunset Glow",
        new Color(255, 240, 220), new Color(255, 180, 150), // light cream orange to sunset orange
        new Color(230, 140, 100, 100),
        new Color(180, 50, 0), new Color(240, 170, 130), // Crimson/burnt orange title, shadow
        new Color(255, 99, 71), new Color(180, 40, 20), // Tomato primary, shadow
        new Color(255, 245, 230), new Color(230, 195, 175),
        new Color(180, 50, 0), new Color(255, 165, 0), // X: Crimson, O: Orange
        new Color(220, 100, 80), new Color(160, 60, 40),
        new Color(255, 253, 240),
        new Color(180, 50, 0)
    ),
    FOREST_MYSTIQUE(
        "Forest Mystique",
        new Color(220, 235, 220), new Color(160, 190, 160), // Pale green to sage green
        new Color(130, 160, 130, 100),
        new Color(34, 139, 34), new Color(150, 180, 150), // Forest green, shadow
        new Color(46, 139, 87), new Color(20, 80, 45), // Sea green, shadow
        new Color(235, 245, 235), new Color(185, 210, 185),
        new Color(34, 139, 34), new Color(218, 165, 32), // X: Forest green, O: Goldenrod
        new Color(85, 107, 47), new Color(55, 77, 27),
        new Color(245, 255, 245),
        new Color(34, 139, 34)
    );

    public final String name;
    public final Color bgStart;
    public final Color bgEnd;
    public final Color borderAccent;
    public final Color titleColor;
    public final Color titleShadow;
    public final Color menuBtnPrimary;
    public final Color menuBtnShadow;
    public final Color cellPrimary;
    public final Color cellShadow;
    public final Color playerX;
    public final Color playerO;
    public final Color backBtnPrimary;
    public final Color backBtnShadow;
    public final Color textLight;
    public final Color textDark;

    GameTheme(String name, Color bgStart, Color bgEnd, Color borderAccent,
              Color titleColor, Color titleShadow, Color menuBtnPrimary, Color menuBtnShadow,
              Color cellPrimary, Color cellShadow, Color playerX, Color playerO,
              Color backBtnPrimary, Color backBtnShadow, Color textLight, Color textDark) {
        this.name = name;
        this.bgStart = bgStart;
        this.bgEnd = bgEnd;
        this.borderAccent = borderAccent;
        this.titleColor = titleColor;
        this.titleShadow = titleShadow;
        this.menuBtnPrimary = menuBtnPrimary;
        this.menuBtnShadow = menuBtnShadow;
        this.cellPrimary = cellPrimary;
        this.cellShadow = cellShadow;
        this.playerX = playerX;
        this.playerO = playerO;
        this.backBtnPrimary = backBtnPrimary;
        this.backBtnShadow = backBtnShadow;
        this.textLight = textLight;
        this.textDark = textDark;
    }
}
