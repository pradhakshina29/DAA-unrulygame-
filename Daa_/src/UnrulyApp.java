import javax.swing.*;
import java.awt.*;

public class UnrulyApp extends JFrame {

    Grid grid;
    CellGraph graph;
    Bot bot;
    TileButton[][] btn = new TileButton[Grid.SIZE][Grid.SIZE];
    char pick = 'B';
    boolean human = true;
    JLabel status;

    public UnrulyApp() {
        setupGame();
        initUI();
    }

    private void setupGame() {
        grid = new Grid();
        graph = new CellGraph();
        bot = new Bot(graph);
        human = true;
        pick = 'B';
    }

    private void initUI() {
        setTitle("UNRULY GAME");
        setSize(750, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel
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

        // Restart button
        JButton restart = new JButton("Restart Game");
        restart.addActionListener(e -> restartGame());
        top.add(restart);

        // Solve button
        JButton solveBtn = new JButton("Solve");
        solveBtn.addActionListener(e -> solveBoard());
        top.add(solveBtn);

        add(top, BorderLayout.NORTH);

        // Grid panel
        JPanel gridP = new JPanel(new GridLayout(Grid.SIZE, Grid.SIZE, 8, 8));
        gridP.setBackground(UITheme.BOARD_BG);

        for (int i = 0; i < Grid.SIZE; i++) {
            for (int j = 0; j < Grid.SIZE; j++) {
                TileButton jb = new TileButton();
                jb.setPreferredSize(new Dimension(90, 90));
                int r = i, c = j;
                jb.addActionListener(e -> humanMove(r, c));
                btn[i][j] = jb;
                gridP.add(jb);
            }
        }

        add(gridP, BorderLayout.CENTER);

        // Status bar
        status = new JLabel("Human Turn", SwingConstants.CENTER);
        status.setFont(new Font("Segoe UI", Font.BOLD, 15));
        status.setOpaque(true);
        status.setBackground(UITheme.STATUS_BG);
        status.setForeground(UITheme.STATUS_TEXT);
        status.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        add(status, BorderLayout.SOUTH);

        updateUIBoard();
        setVisible(true);
    }

    private void humanMove(int r, int c) {
        if (!human || !grid.empty(r, c) || grid.isFixed(r, c)) return;

        if (RuleCheck.valid(grid, r, c, pick)) {
            grid.put(r, c, pick);
            grid.setFixed(r, c, true);

            if (!BoardValidator.validatePartial(grid)) {  // ✅ check partial board
                grid.put(r, c, '.');
                grid.setFixed(r, c, false);
                return;
            }

            human = false;
            updateUIBoard();
            status.setText("Bot is thinking...");

            Timer t = new Timer(600, e -> botMove());
            t.setRepeats(false);
            t.start();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid Move!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void botMove() {
        if (human) return;

        if (bot.canMove(grid)) {
            bot.move(grid);

            // mark bot cells as fixed
            for (int r = 0; r < Grid.SIZE; r++) {
                for (int c = 0; c < Grid.SIZE; c++) {
                    if (!grid.empty(r, c) && !grid.isFixed(r, c)) {
                        grid.setFixed(r, c, true);
                    }
                }
            }
        }

        human = true;
        updateUIBoard();
    }

    private void updateUIBoard() {
        boolean boardFull = true;
        boolean humanCanMove = false;

        for (int r = 0; r < Grid.SIZE; r++) {
            for (int c = 0; c < Grid.SIZE; c++) {
                TileButton jb = btn[r][c];
                char ch = grid.get()[r][c];
                jb.setValue(ch);

                if (grid.isFixed(r, c)) {
                    jb.setBackground(UITheme.FIXED);
                } else if (ch == 'B' || ch == 'W') {
                    jb.setBackground(UITheme.EMPTY);
                } else {
                    jb.setBackground(UITheme.EMPTY);
                    boardFull = false;

                    if (human && (RuleCheck.valid(grid, r, c, 'B') || RuleCheck.valid(grid, r, c, 'W'))) {
                        jb.setBackground(UITheme.VALID);
                        jb.setEnabled(true);
                        humanCanMove = true;
                    }
                }
            }
        }

        boolean botCanMove = bot.canMove(grid);
        status.setText(human ? "Human Turn" : "Bot Turn");

        if (boardFull || (!humanCanMove && !botCanMove)) {
            showGameOver();
        }
    }

    // ✅ SOLVER METHOD FIXED – works after any move
    private void solveBoard() {
        Solver.clearDP();

        Grid temp = grid.copy();

        // Only pre-filled original puzzle cells remain fixed
        for (int r = 0; r < Grid.SIZE; r++) {
            for (int c = 0; c < Grid.SIZE; c++) {
                temp.setFixed(r, c, isPreFilledCell(r, c));
            }
        }

        Solver solver = new Solver(temp);

        if (solver.solve()) {
            // copy solved board back to main grid
            for (int r = 0; r < Grid.SIZE; r++) {
                for (int c = 0; c < Grid.SIZE; c++) {
                    grid.put(r, c, temp.get()[r][c]);
                }
            }
            updateUIBoard();
            status.setText("Solved!");
        } else {
            JOptionPane.showMessageDialog(this,
                    "No solution exists for this board!",
                    "Solver",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showGameOver() {
        int b = 0, w = 0;
        for (char[] row : grid.get()) {
            for (char ch : row) {
                if (ch == 'B') b++;
                if (ch == 'W') w++;
            }
        }

        JOptionPane.showMessageDialog(this,
                "Game Over\nBlack: " + b + "\nWhite: " + w);

        Timer t = new Timer(1500, e -> restartGame());
        t.setRepeats(false);
        t.start();
    }

    private void restartGame() {
        setupGame();
        graph.clearCache();
        Solver.clearDP();

        for (int r = 0; r < Grid.SIZE; r++) {
            for (int c = 0; c < Grid.SIZE; c++) {
                btn[r][c].setValue(' ');
                btn[r][c].setBackground(UITheme.EMPTY);
                btn[r][c].setEnabled(true);
            }
        }

        status.setText("Human Turn – Select a cell");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UnrulyApp::new);
    }

    // helper: returns true if the cell was part of the original puzzle
    private boolean isPreFilledCell(int r, int c) {
        return (r == 0 && c == 1) ||
               (r == 1 && c == 0) ||
               (r == 2 && c == 2) ||
               (r == 3 && c == 1) ||
               (r == 4 && c == 0) ||
               (r == 5 && c == 2) ||
               (r == 1 && c == 4) ||
               (r == 2 && c == 5) ||
               (r == 3 && c == 4) ||
               (r == 5 && c == 5);
    }
}