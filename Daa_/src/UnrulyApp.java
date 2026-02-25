import javax.swing.*;
import java.awt.*;

public class UnrulyApp extends JFrame {

    Grid grid = new Grid();
    CellGraph graph = new CellGraph();
    Bot bot = new Bot(graph);

    TileButton[][] btn = new TileButton[Grid.SIZE][Grid.SIZE];
    char pick = 'B';
    boolean human = true;
    JLabel status;

    public UnrulyApp() {
        setTitle("UNRULY GAME");
        setSize(750, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ------ TOP-----PANEL ------
        
        JPanel top = new JPanel();
        JToggleButton b = new JToggleButton("Black", true);
        JToggleButton w = new JToggleButton("White");
        ButtonGroup g = new ButtonGroup();
        g.add(b);
        g.add(w);

        b.addActionListener(e -> pick = 'B');
        w.addActionListener(e -> pick = 'W');

        top.add(new JLabel("Choose Tile:"));
        top.add(b);
        top.add(w);
        add(top, BorderLayout.NORTH);

        // ---------- GRID ----------
        JPanel gridP = new JPanel(new GridLayout(Grid.SIZE, Grid.SIZE, 8, 8));
        gridP.setBackground(UITheme.BOARD_BG);

        for (int i = 0; i < Grid.SIZE; i++) {
            for (int j = 0; j < Grid.SIZE; j++) {
                TileButton jb = new TileButton();
                jb.setPreferredSize(new Dimension(90, 90));
                jb.setBackground(UITheme.EMPTY);

                int r = i, c = j;
                jb.addActionListener(e -> humanMove(r, c));

                btn[i][j] = jb;
                gridP.add(jb);
            }
        }
        add(gridP, BorderLayout.CENTER);

        // ---------- STATUS ----------
        status = new JLabel("Human Turn", SwingConstants.CENTER);
        status.setFont(new Font("Segoe UI", Font.BOLD, 15));
        status.setOpaque(true);
        status.setBackground(UITheme.STATUS_BG);
        status.setForeground(UITheme.STATUS_TEXT);
        status.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        add(status, BorderLayout.SOUTH);

        update();
        setVisible(true);
    }

    // ---------- HUMAN MOVE ----------
    void humanMove(int r, int c) {
        if (!human || !grid.empty(r, c) || grid.isFixed(r, c)) return;

        if (RuleCheck.valid(grid, r, c, pick)) {
            grid.put(r, c, pick);

            // ✅ Divide & Conquer board validation
            if (!BoardValidator.validate(grid)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Board validation failed (Divide & Conquer check)",
                        "Invalid Board State",
                        JOptionPane.ERROR_MESSAGE
                );
                grid.put(r, c, '.'); // rollback
                return;
            }

            human = false;
            update();

            status.setText("Bot is thinking...");
            Timer t = new Timer(900, e -> botMove());
            t.setRepeats(false);
            t.start();

        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Move\nRule constraint violated.",
                    "Invalid Move",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // ---------- BOT MOVE ----------
    void botMove() {
        if (bot.canMove(grid)) {
            bot.move(grid);

            // ✅ Divide & Conquer board validation
            if (!BoardValidator.validate(grid)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Bot caused invalid board state!",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

            human = true;
            update();
        }
    }

    // ---------- UPDATE UI ----------
    void update() {
        boolean boardFull = true;
        boolean humanCanMove = false;
        boolean botCanMove = false;

        for (int r = 0; r < Grid.SIZE; r++) {
            for (int c = 0; c < Grid.SIZE; c++) {
                TileButton jb = btn[r][c];
                char ch = grid.get()[r][c];

                jb.setEnabled(false);
                jb.setValue(ch);

                if (grid.isFixed(r, c)) {
                    jb.setBackground(UITheme.FIXED);
                }
                else if (ch == 'B' || ch == 'W') {
                    jb.setBackground(UITheme.EMPTY);
                }
                else {
                    jb.setBackground(UITheme.EMPTY);
                    boardFull = false;

                    if (human &&
                       (RuleCheck.valid(grid, r, c, 'B') ||
                        RuleCheck.valid(grid, r, c, 'W'))) {

                        jb.setBackground(UITheme.VALID);
                        jb.setEnabled(true);
                        humanCanMove = true;
                    }

                    if (!human && bot.canMove(grid))
                        botCanMove = true;
                }
            }
        }

        status.setText(
                human
                ? "Human Turn – Select a highlighted cell"
                : "Bot Turn"
        );

        boolean noMoves = !humanCanMove && !botCanMove;
        if (boardFull || noMoves) showGameOver();
    }

    // ---------- GAME OVER ----------
    void showGameOver() {
        int b = 0, w = 0;
        for (char[] row : grid.get())
            for (char ch : row) {
                if (ch == 'B') b++;
                if (ch == 'W') w++;
            }

        JOptionPane.showMessageDialog(
                this,
                "Game Over\n\nBlack Tiles: " + b + "\nWhite Tiles: " + w,
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE
        );

        for (int r = 0; r < Grid.SIZE; r++)
            for (int c = 0; c < Grid.SIZE; c++)
                btn[r][c].setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UnrulyApp::new);
    }
}
