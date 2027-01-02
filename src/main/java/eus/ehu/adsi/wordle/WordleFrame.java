package eus.ehu.adsi.wordle;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class WordleFrame extends JFrame {

    // Laukien hasierako ertza (hutsik daudenak eta grisak)
    private static final LineBorder ERTZ_ARRUNTA = new LineBorder(Color.GRAY, 1);

    private final Game game;

    private final JLabel[][] cells;
    private final StringBuilder unekoHitza = new StringBuilder(); // uneko errenkadan idazten ari den hitza
    private JPanel board;
    private JButton tryButton;
    private JButton newGameButton;
    private JButton egunekoHitzaButton;
    private JLabel message;
    private boolean egunekoPartida; // uneko partida eguneko hitzarena da?
    private JLabel azpititulua;     // "Eguneko Hitza" idazteko
    private JButton itzuliButton;
    private JButton erabiltzaileakKudeatuButton;
    private final int userId;

    private final Sistema sistema = new Sistema();
    
    // PROBA: zenbat egun aurreratu (0 = gaur)
    //private static final int PROBA_EGUNAK = 1;
    // =======================================================

    public WordleFrame(Game game, int userId) {
        this.game = game;
        this.userId = userId;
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
        board.requestFocusInWindow();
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
        board = new JPanel(
                new GridLayout(Game.MAX_ATTEMPTS, Game.WORD_LENGTH, 5, 5));

        Font font = new Font(Font.SANS_SERIF, Font.BOLD, 24);

        for (int row = 0; row < Game.MAX_ATTEMPTS; row++) {
            for (int column = 0; column < Game.WORD_LENGTH; column++) {
                JLabel cell = new JLabel("", SwingConstants.CENTER);
                cell.setPreferredSize(new Dimension(55, 55));
                cell.setOpaque(true);
                cell.setBackground(Color.WHITE);
                cell.setForeground(Color.BLACK);
                cell.setBorder(ERTZ_ARRUNTA);
                cell.setFont(font);

                cells[row][column] = cell;
                board.add(cell);
            }
        }

        // Teklatua taulak berak jasotzen du
        board.setFocusable(true);
        board.addKeyListener(new TaulaTeklatua());

        // FlowLayout-ek taularen tamaina errespetatzen du: laukiak beti karratuak (1:1)
        JPanel edukiontzia = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        edukiontzia.add(board);
        return edukiontzia;
    }

    private JPanel createControls() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JPanel inputPanel = new JPanel(new FlowLayout());

        tryButton = new JButton("Probatu");
        newGameButton = new JButton("Partida Berria");
        newGameButton.setEnabled(false);

        egunekoHitzaButton = new JButton("Eguneko Hitza");
        erabiltzaileakKudeatuButton = new JButton("Erabiltzaileak kudeatu");


        inputPanel.add(tryButton);
        inputPanel.add(newGameButton);
        inputPanel.add(egunekoHitzaButton);
         if (sistema.administratzaileaDa(userId)) {
            inputPanel.add(erabiltzaileakKudeatuButton);
            erabiltzaileakKudeatuButton.addActionListener(
                    e -> new ErabiltzaileenKudeaketaLeihoa(this, sistema).setVisible(true));
        }

        message = new JLabel(initialMessage());
        message.setAlignmentX(Component.CENTER_ALIGNMENT);

        tryButton.addActionListener(e -> submitWord());
        newGameButton.addActionListener(e -> resetGame());
        egunekoHitzaButton.addActionListener(e -> playEgunekoHitza());

        itzuliButton = new JButton("Itzuli");
        itzuliButton.setEnabled(false); // eguneko partidan bakarrik
        itzuliButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        itzuliButton.addActionListener(e -> resetGame());

        // Botoiek ez diote fokua kentzen taulari, beti idatzi ahal izateko
        for (JButton botoia : new JButton[] {
                tryButton, newGameButton, egunekoHitzaButton, itzuliButton, erabiltzaileakKudeatuButton}) {
            botoia.setFocusable(false);
        }

        panel.add(inputPanel);
        panel.add(message);
        panel.add(Box.createVerticalStrut(8));
        panel.add(itzuliButton);

        return panel;
    }

    private void submitWord() {
        try {
            Attempt attempt = game.tryWord(unekoHitza.toString());
            int row = game.getAttempts().size() - 1;
            paintAttempt(row, attempt);

            unekoHitza.setLength(0);

            if (egunekoPartida) {
                sistema.gordeSaiakera(userId, row, attempt.getWord());
            }

            if (game.isFinished()) {
                finishGame();
            } else {
                message.setText("Geratzen diren saiakerak:" + game.getRemainingAttempts());
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            message.setText(e.getMessage());
        }
    }

    private void idatziLetra(char letra) {
        String normalized = String.valueOf(letra).toUpperCase(Locale.ROOT);

        if (game.isFinished() || unekoHitza.length() == Game.WORD_LENGTH
                || !normalized.matches("[A-ZÑ]")) {
            return;
        }

        cells[game.getAttempts().size()][unekoHitza.length()].setText(normalized);
        unekoHitza.append(normalized);
    }

    private void ezabatuLetra() {
        if (game.isFinished() || unekoHitza.length() == 0) {
            return;
        }

        unekoHitza.setLength(unekoHitza.length() - 1);
        cells[game.getAttempts().size()][unekoHitza.length()].setText("");
    }

    private void paintAttempt(int row, Attempt attempt) {
        for (int column = 0; column < Game.WORD_LENGTH; column++) {
            JLabel cell = cells[row][column];
            cell.setText(String.valueOf(attempt.getWord().charAt(column)));

            LetterResult result = attempt.getResults().get(column);

            if (result == LetterResult.CORRECT) {
                cell.setBackground(new Color(106, 170, 100));
                cell.setForeground(Color.WHITE);
                cell.setBorder(new LineBorder(cell.getBackground().darker(), 2));
            } else if (result == LetterResult.PRESENT) {
                cell.setBackground(new Color(201, 180, 88));
                cell.setForeground(Color.WHITE);
                cell.setBorder(new LineBorder(cell.getBackground().darker(), 2));
            } else {
                cell.setBackground(new Color(120, 124, 126));
                cell.setForeground(Color.WHITE);
            }
        }
    }

    private void finishGame() {
        tryButton.setEnabled(false);
        newGameButton.setEnabled(true);
        egunekoHitzaButton.setEnabled(true);

        boolean egunekoaZen = egunekoPartida;
        itzuliButton.setEnabled(false);

        // Eguneko partida bada, emaitza gorde
        if (egunekoPartida) {
            sistema.gordeEgunekoEmaitza(userId, game.hasWon(), game.getAttempts().size());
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

        if (!sistema.hasiEgunekoHitza(userId, new java.util.Date())) {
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
        for (String saiakera : sistema.lortuAurrerapena(userId)) {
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
                    sistema.lortuEgunekoHitzenErregistroa(userId)).setVisible(true);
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
                cell.setBorder(ERTZ_ARRUNTA);
            }
        }

        tryButton.setEnabled(true);
        newGameButton.setEnabled(false);
        unekoHitza.setLength(0);
        board.requestFocusInWindow();
        message.setText(initialMessage());
    }

    private String initialMessage() {
        return "Sartu " + Game.WORD_LENGTH + " letrako hitz bat.";
    }

    private class TaulaTeklatua extends KeyAdapter {

        @Override
        public void keyTyped(KeyEvent e) {
            // Lasterbideak (Cmd+Q, Ctrl+C...) ez dira letra gisa hartzen
            if (!e.isMetaDown() && !e.isControlDown()) {
                idatziLetra(e.getKeyChar());
            }
        }

        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
                ezabatuLetra();
            } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !game.isFinished()) {
                submitWord();
            }
        }
    }
}
