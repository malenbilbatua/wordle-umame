package eus.ehu.adsi.wordle;

import eus.ehu.adsi.wordle.json.Json11;

import javax.swing.*;
import java.awt.*;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;

public class LehenengoPantaila extends JFrame {

    private static final Icon TICK_BERDEA = new ImageIcon(Objects.requireNonNull(
            LehenengoPantaila.class.getResource("/tick-berdea.png")));

    private final Game game;
    private final Sistema sistema = new Sistema();
    private final JTextField erabiltzaileIzena = new JTextField(18);
    private final JPasswordField gakoa = new JPasswordField(18);

    // ===== Marco Mateos =====
    public LehenengoPantaila(Game pGame) {
        this.game = pGame;
        setTitle("Wordle - Saioa hasi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel form = new JPanel(new GridLayout(2, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
        form.add(new JLabel("Erabiltzaile-izena:"));
        form.add(erabiltzaileIzena);
        form.add(new JLabel("Pasahitza:"));
        form.add(gakoa);

        JButton loginBotoia = new JButton("Saioa hasi");
        JButton erregistratuBotoia = new JButton("Erregistratu");
        JButton berreskuratuBotoia = new JButton("Pasahitza berreskuratu");
        loginBotoia.addActionListener(e -> login());
        erregistratuBotoia.addActionListener(e -> erregistratu());
        berreskuratuBotoia.addActionListener(e -> pasahitzaBerreskuratu());

        JPanel aukerak = new JPanel(new FlowLayout());
        aukerak.add(loginBotoia);
        aukerak.add(erregistratuBotoia);
        aukerak.add(berreskuratuBotoia);

        JPanel panela = new JPanel(new BorderLayout());
        panela.add(form, BorderLayout.CENTER);
        panela.add(aukerak, BorderLayout.SOUTH);
        setContentPane(panela);
        getRootPane().setDefaultButton(loginBotoia);
        pack();
        setLocationRelativeTo(null);
    }

    // ===== Marco Mateos =====
    private void login() {
        int userId = sistema.identifikatu(erabiltzaileIzena.getText(), new String(gakoa.getPassword()));
        if (userId < 0) {
            erakutsiErrorea("Erabiltzaile-izena edo pasahitza okerra da, edo kontua desaktibatuta dago.");
            return;
        }
        dispose();
        WordleFrame frame = new WordleFrame(game, userId);
        frame.setVisible(true);
    }

    // ===== Marco Mateos =====
    private void erregistratu() {
        JTextField erabiltzaileIzena = new JTextField(18);
        JTextField email = new JTextField(18);
        JComboBox<String> galdera = new JComboBox<>(new String[] {
                "Zein izan zen zure lehen maskota?",
                "Zein hiritan jaio zinen?",
                "Zein da zure lehen eskolaren izena?",
                "Zein da zure amaren izena?",
                "Zein da zure aitaren izena?",
                "Zein da zure lehenengo lagunaren izena?",
                "Nola deitzen zen zure irakaslea gogokoena?",
                "Zein da zure bideojoko gogokoena?",
                "Zein da zure film gogokoena?"
        });
        JTextField erantzuna = new JTextField(18);
        JTextField jaiotzeData = new JTextField("yyyy-MM-dd", 18);
        JPasswordField pasahitza = new JPasswordField(18);
        JPasswordField konfirmaketa = new JPasswordField(18);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 6));
        form.add(new JLabel("Erabiltzaile-izena:"));
        form.add(erabiltzaileIzena);
        form.add(new JLabel("Posta elektronikoa:"));
        form.add(email);
        form.add(new JLabel("Galdera pertsonala:"));
        form.add(galdera);
        form.add(new JLabel("Erantzuna:"));
        form.add(erantzuna);
        form.add(new JLabel("Jaiotze-data (yyyy-MM-dd):"));
        form.add(jaiotzeData);
        form.add(new JLabel("Pasahitza:"));
        form.add(pasahitza);
        form.add(new JLabel("Pasahitza berretsi:"));
        form.add(konfirmaketa);

        int choice = JOptionPane.showConfirmDialog(this, form, "Erabiltzaile berria sortu",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) {
            return;
        }

        Date hartutakoData;
        try {
            hartutakoData = java.sql.Date.valueOf(LocalDate.parse(jaiotzeData.getText().trim()));
        } catch (DateTimeException e) {
            erakutsiErrorea("Jaiotze-data yyyy-MM-dd formatuan sartu behar da.");
            return;
        }

        Json11 registration = new Json11(
                erabiltzaileIzena.getText(),
                email.getText(),
                (String) galdera.getSelectedItem(),
                erantzuna.getText(),
                hartutakoData,
                new String(pasahitza.getPassword()),
                new String(konfirmaketa.getPassword()));
        if (sistema.konprobatuSortuta(registration) == null) {
            erakutsiErrorea("Ezin izan da kontua sortu. Egiaztatu eremu guztiak, pasahitzak eta erabiltzaile-izena.");
            return;
        }
        erakutsiArrakasta("Kontua sortu da. Saioa hasteko prest zaude.");
    }

    // ===== Marco Mateos =====
    private void pasahitzaBerreskuratu() {
        JTextField erabiltzaileIzena = new JTextField(18);
        JTextField erantzuna = new JTextField(18);
        JPasswordField pasahitza = new JPasswordField(18);
        JPasswordField konfirmaketa = new JPasswordField(18);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 6));
        form.add(new JLabel("Erabiltzaile-izena:"));
        form.add(erabiltzaileIzena);
        form.add(new JLabel("Galderaren erantzuna:"));
        form.add(erantzuna);
        form.add(new JLabel("Pasahitz berria:"));
        form.add(pasahitza);
        form.add(new JLabel("Pasahitz berria berretsi:"));
        form.add(konfirmaketa);

        int choice = JOptionPane.showConfirmDialog(this, form, "Pasahitza berreskuratu",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) {
            return;
        }
        int userId = sistema.berreskuratuPasahitza(erabiltzaileIzena.getText(), erantzuna.getText(),
                new String(pasahitza.getPassword()), new String(konfirmaketa.getPassword()));
        if (userId >= 0) {
            erakutsiArrakasta("Pasahitza eguneratu da.");
        } else {
            erakutsiErrorea("Ezin izan da pasahitza berreskuratu. Egiaztatu datuak eta berrespen-pasahitza.");
        }
    }

    // ===== Marco Mateos =====
    private void erakutsiMezua(String pMezua) {
        JOptionPane.showOptionDialog(this, pMezua, "Mezua", JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE, null, new Object[] {"Itzuli"}, "Itzuli");
    }

    // ===== Marco Mateos =====
    private void erakutsiErrorea(String pMezua) {
        JOptionPane.showOptionDialog(this, pMezua, "Errorea", JOptionPane.DEFAULT_OPTION,
                JOptionPane.WARNING_MESSAGE, null, new Object[] {"Itzuli"}, "Itzuli");
    }
    
    // ===== Marco Mateos =====
    private void erakutsiArrakasta(String pMezua) {
        JOptionPane.showOptionDialog(this, pMezua, "Arrakasta", JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE, TICK_BERDEA, new Object[] {"Itzuli"}, "Itzuli");
    }
}
