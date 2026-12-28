package eus.ehu.adsi.wordle;

import java.awt.BorderLayout;
import java.awt.Frame;
import java.text.SimpleDateFormat;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import eus.ehu.adsi.wordle.json.Json31;

// Eguneko Hitzaren erregistroa erakusten duen leihoa
public class EgunekoHitzaErregistroLeihoa extends JDialog {

    // === Asier Valdelvira ===
    public EgunekoHitzaErregistroLeihoa(Frame jabea, Json31[] erregistroa) {
        super(jabea, "Eguneko Hitza - Erregistroa", true); // true: leiho modala

        String[] zutabeak = {"Data", "Hitza", "Asmatuta", "Saiakerak"};
        DefaultTableModel eredua = new DefaultTableModel(zutabeak, 0) {
            @Override
            public boolean isCellEditable(int errenkada, int zutabea) {
                return false; // taula irakurtzeko bakarrik da
            }
        };

        SimpleDateFormat formatua = new SimpleDateFormat("yyyy/MM/dd");
        int jokatuak = 0;
        int asmatuak = 0;

        for (Json31 eguna : erregistroa) {
            boolean jokatuta = eguna.getSaiakerak() > 0;
            if (jokatuta) {
                jokatuak++;
                if (eguna.isAsmatuta()) {
                    asmatuak++;
                }
            }
            eredua.addRow(new Object[] {
                    formatua.format(eguna.getData()),
                    eguna.getHitza(),
                    !jokatuta ? "EZ JOKATUTA" : eguna.isAsmatuta() ? "Bai" : "Ez",
                    jokatuta ? eguna.getSaiakerak() + "/" + Game.MAX_ATTEMPTS : "-"
            });
        }

        // Estatistikak (zeroz ez zatitzeko egiaztapena)
        int ehunekoa = jokatuak == 0 ? 0 : Math.round(100f * asmatuak / jokatuak);
        JLabel estatistikak = new JLabel("Jokatuak: " + jokatuak
                + "    Asmatuak: " + asmatuak
                + "    Garaipen-tasa: %" + ehunekoa, SwingConstants.CENTER);

        JButton itzuli = new JButton("Itzuli");
        itzuli.addActionListener(e -> dispose());
        JPanel behekoa = new JPanel();
        behekoa.add(itzuli);

        JPanel edukia = new JPanel(new BorderLayout(10, 10));
        edukia.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        edukia.add(estatistikak, BorderLayout.NORTH);
        edukia.add(new JScrollPane(new JTable(eredua)), BorderLayout.CENTER);
        edukia.add(behekoa, BorderLayout.SOUTH);

        setContentPane(edukia);
        setSize(500, 350);
        setLocationRelativeTo(jabea);
    }
}
