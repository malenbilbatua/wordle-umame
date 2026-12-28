package eus.ehu.adsi.wordle;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.AbstractDocument;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class WordleFrame extends JFrame {

    private final Game game;

    private final JLabel[][] cells;
    private JTextField input;
    private JButton tryButton;
    private JButton newGameButton;
    private JButton egunekoHitzaButton;
    private JLabel message;
    private boolean egunekoPartida; // uneko partida eguneko hitzarena da?
    private JLabel azpititulua;     // "Eguneko Hitza" idazteko
    private JButton itzuliButton;

    private final Sistema sistema = new Sistema();
    
    // === Behin-behinekoa: identifikazioa prest egon arte ===
    private static final int PROBA_ERAB_ID = 1;
    // PROBA: zenbat egun aurreratu (0 = gaur)
    //private static final int PROBA_EGUNAK = 1;
    // =======================================================

    public WordleFrame(Game game) {
        this.game = game;
        this.cells = new JLabel[Game.MAX_ATTEMPTS][Game.WORD_LENGTH];

        setTitle("Wordle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        content.add(createHeader(), BorderLayout.NORTH);
        content.add(createBoard(), BorderLayout.CENTER);
        content.add(createControls(), BorderLayout.SOUTH);

        setContentPane(content);
        pack();
        setLocationRelativeTo(null);
    }

    private JComponent createHeader() {
        JLabel title = new JLabel("WORDLE", SwingConstants.CENTER);
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));

        // Hutsunea (" ") uzten da, leihoaren tamaina ez aldatzeko
        azpititulua = new JLabel(" ", SwingConstants.CENTER);
        azpititulua.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));

        JPanel goiburua = new JPanel(new GridLayout(2, 1));
        goiburua.add(title);
        goiburua.add(azpititulua);
        return goiburua;
    }

    private JPanel createBoard() {
        JPanel board = new JPanel(
                new GridLayout(Game.MAX_ATTEMPTS, Game.WORD_LENGTH, 5, 5));

        Font font = new Font(Font.SANS_SERIF, Font.BOLD, 24);

        for (int row = 0; row < Game.MAX_ATTEMPTS; row++) {
            for (int column = 0; column < Game.WORD_LENGTH; column++) {
                JLabel cell = new JLabel("", SwingConstants.CENTER);
                cell.setPreferredSize(new Dimension(55, 55));
                cell.setOpaque(true);
                cell.setBackground(Color.WHITE);
                cell.setBorder(new LineBorder(Color.GRAY, 1));
                cell.setFont(font);

                cells[row][column] = cell;
                board.add(cell);
            }
        }

        return board;
    }

    private JPanel createControls() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JPanel inputPanel = new JPanel(new FlowLayout());

        input = new JTextField(Game.WORD_LENGTH + 1);
        ((AbstractDocument) input.getDocument()).setDocumentFilter(new WordFilter());

        tryButton = new JButton("Probatu");
        newGameButton = new JButton("Partida Berria");
        newGameButton.setEnabled(false);

        egunekoHitzaButton = new JButton("Eguneko Hitza");

        inputPanel.add(input);
        inputPanel.add(tryButton);
        inputPanel.add(newGameButton);
        inputPanel.add(egunekoHitzaButton);

        message = new JLabel(initialMessage());
        message.setAlignmentX(Component.CENTER_ALIGNMENT);

        tryButton.addActionListener(e -> submitWord());
        input.addActionListener(e -> submitWord());
        newGameButton.addActionListener(e -> resetGame());
        egunekoHitzaButton.addActionListener(e -> playEgunekoHitza());

        itzuliButton = new JButton("Itzuli");
        itzuliButton.setEnabled(false); // eguneko partidan bakarrik
        itzuliButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        itzuliButton.addActionListener(e -> resetGame());

        panel.add(inputPanel);
        panel.add(message);
        panel.add(Box.createVerticalStrut(8));
        panel.add(itzuliButton);

        return panel;
    }

    private void submitWord() {
        try {
            Attempt attempt = game.tryWord(input.getText());
            int row = game.getAttempts().size() - 1;
            paintAttempt(row, attempt);

            input.setText("");

            if (egunekoPartida) {
                sistema.gordeSaiakera(PROBA_ERAB_ID, row, attempt.getWord());
            }

            if (game.isFinished()) {
                finishGame();
            } else {
                message.setText("Geratzen diren saiakerak:" + game.getRemainingAttempts());
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            message.setText(e.getMessage());
        }

        input.requestFocusInWindow();
    }

    private void paintAttempt(int row, Attempt attempt) {
        for (int column = 0; column < Game.WORD_LENGTH; column++) {
            JLabel cell = cells[row][column];
            cell.setText(String.valueOf(attempt.getWord().charAt(column)));

            LetterResult result = attempt.getResults().get(column);

            if (result == LetterResult.CORRECT) {
                cell.setBackground(new Color(106, 170, 100));
                cell.setForeground(Color.WHITE);
            } else if (result == LetterResult.PRESENT) {
                cell.setBackground(new Color(201, 180, 88));
                cell.setForeground(Color.WHITE);
            } else {
                cell.setBackground(new Color(120, 124, 126));
                cell.setForeground(Color.WHITE);
            }
        }
    }

    private void finishGame() {
        input.setEnabled(false);
        tryButton.setEnabled(false);
        newGameButton.setEnabled(true);
        egunekoHitzaButton.setEnabled(true);

        boolean egunekoaZen = egunekoPartida;
        itzuliButton.setEnabled(false);

        // Eguneko partida bada, emaitza gorde
        if (egunekoPartida) {
            sistema.gordeEgunekoEmaitza(PROBA_ERAB_ID, game.hasWon(), game.getAttempts().size());
            egunekoPartida = false;
        }

        if (game.hasWon()) {
            message.setText("Asmatu duzu " + game.getAttempts().size() + " saiakeratan!");
        } else {
            message.setText("Ez duzu asmatu! Hitza hau zen: " + game.getTargetWord());
        }

        if (egunekoaZen) {
            erakutsiEmaitza();
        }
    }

    // === Asier Valdelvira ===
    private void playEgunekoHitza() {
        
        /* FROGA
        java.util.Date eguna = new java.util.Date(
                System.currentTimeMillis() + PROBA_EGUNAK * 86_400_000L);
        if (!sistema.hasiEgunekoHitza(PROBA_ERAB_ID, eguna)) {
        */

        if (!sistema.hasiEgunekoHitza(PROBA_ERAB_ID, new java.util.Date())) {
            erakutsiAbisua("Eguneko Hitza",
                    "Eguneko Hitza dagoeneko jokatu duzu!\nItzuli bihar hurrengo hitza jokatzeko.",
                    "Itzuli");
            return;
        }
        game.startNewGame(sistema.getEgunekoHitza());
        clearBoard();
        egunekoPartida = true;
        azpititulua.setText("Eguneko Hitza - " + new SimpleDateFormat("yyyy/MM/dd").format(sistema.getEgunekoData()));
        // Eguneko partida bitartean ezin da berriro hasi
        egunekoHitzaButton.setEnabled(false);
        itzuliButton.setEnabled(true);
        berreskuratuAurrerapena();
    }


    // === Asier Valdelvira ===
    private void berreskuratuAurrerapena() {
    // Gaur lehenago egindako saiakerak berriro taulan jarri
        for (String saiakera : sistema.lortuAurrerapena(PROBA_ERAB_ID)) {
            Attempt attempt = game.tryWord(saiakera);
            paintAttempt(game.getAttempts().size() - 1, attempt);
        }

        if (game.isFinished()) {
            finishGame();
        } else {
            message.setText("Geratzen diren saiakerak: " + game.getRemainingAttempts());
        }
    }

    // === Asier Valdelvira ===
    private void erakutsiEmaitza() {
    // Eguneko partida amaitzean agertzen den leihoa
        String izenburua = game.hasWon()
                ? "Gaurko hitza asmatu duzu!"
                : "Gaurko hitza ez duzu asmatu!";
        String mezua = izenburua
                + "\n\nData: " + new SimpleDateFormat("yyyy/MM/dd").format(sistema.getEgunekoData())
                + "\nHitza: " + game.getTargetWord()
                + "\nSaiakerak: " + game.getAttempts().size() + "/" + Game.MAX_ATTEMPTS;

        erakutsiAbisua("Eguneko Hitza", mezua, game.hasWon() ? "Jarraitu" : "Itzuli");
    }

    // === Asier Valdelvira ===
    private void erakutsiAbisua(String izenburua, String mezua, String itzuliTestua) {
    // Bi botoiko leihoa: erregistroa ikusi edo itzuli
        String[] aukerak = {"Eguneko Hitzen erregistroa", itzuliTestua};

        // Erregistrotik itzultzean, leiho hau berriro agertzen da
        while (JOptionPane.showOptionDialog(this, mezua, izenburua,
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, aukerak, aukerak[1]) == 0) {
            new EgunekoHitzaErregistroLeihoa(this,
                    sistema.lortuEgunekoHitzenErregistroa(PROBA_ERAB_ID)).setVisible(true);
        }
    }

    private void resetGame() {
        game.startNewGame();
        egunekoPartida = false;
        azpititulua.setText(" ");
        itzuliButton.setEnabled(false);
        clearBoard();
        egunekoHitzaButton.setEnabled(true);
    }

    private void clearBoard() {
        for (int row = 0; row < Game.MAX_ATTEMPTS; row++) {
            for (int column = 0; column < Game.WORD_LENGTH; column++) {
                JLabel cell = cells[row][column];
                cell.setText("");
                cell.setBackground(Color.WHITE);
                cell.setForeground(Color.BLACK);
            }
        }

        input.setEnabled(true);
        tryButton.setEnabled(true);
        newGameButton.setEnabled(false);
        input.setText("");
        input.requestFocusInWindow();
        message.setText(initialMessage());
    }

    private String initialMessage() {
        return "Sartu " + Game.WORD_LENGTH + " letrako hitz bat.";
    }

    private static class WordFilter extends DocumentFilter {

        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                throws BadLocationException {
            replace(fb, offset, 0, string, attr);
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {
            String normalized = text == null ? "" : text.toUpperCase(Locale.ROOT);
            String current = fb.getDocument().getText(0, fb.getDocument().getLength());
            int newLength = current.length() - length + normalized.length();

            if (newLength <= Game.WORD_LENGTH && normalized.matches("[A-ZÑ]*")) {
                fb.replace(offset, length, normalized, attrs);
            }
        }
    }
}
