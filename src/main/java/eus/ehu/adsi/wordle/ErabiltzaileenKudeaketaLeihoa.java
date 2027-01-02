package eus.ehu.adsi.wordle;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class ErabiltzaileenKudeaketaLeihoa extends JDialog {

    private final Sistema sistema;
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[] {"ID", "Erabiltzaile-izena", "Izena", "Posta elektronikoa", "Egoera"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable erabiltzaileTaula = new JTable(model);
    private final JButton aktibatuButton = new JButton("Aktibatu");
    private final JButton desaktibatuButton = new JButton("Desaktibatu");

    // ===== Marco Mateos =====
    public ErabiltzaileenKudeaketaLeihoa(Frame owner, Sistema sistema) {
        super(owner, "Erabiltzaileak kudeatu", true);
        this.sistema = sistema;

        erabiltzaileTaula.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        erabiltzaileTaula.setFillsViewportHeight(true);
        erabiltzaileTaula.getSelectionModel().addListSelectionListener(e -> hautapenaEguneratu());

        aktibatuButton.setEnabled(false);
        desaktibatuButton.setEnabled(false);
        aktibatuButton.addActionListener(e -> erabiltzailearenEgoeraAldatu(true));
        desaktibatuButton.addActionListener(e -> erabiltzailearenEgoeraAldatu(false));

        JButton itzuliButton = new JButton("Itzuli");
        itzuliButton.addActionListener(e -> dispose());

        JPanel botoiak = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botoiak.add(aktibatuButton);
        botoiak.add(desaktibatuButton);
        botoiak.add(itzuliButton);

        JPanel edukia = new JPanel(new BorderLayout(10, 10));
        edukia.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        edukia.add(new JScrollPane(erabiltzaileTaula), BorderLayout.CENTER);
        edukia.add(botoiak, BorderLayout.SOUTH);

        setContentPane(edukia);
        setSize(760, 360);
        setLocationRelativeTo(owner);
        erabiltzaileakKargatu();
    }

    // ===== Marco Mateos =====
    private void erabiltzaileakKargatu() {
        model.setRowCount(0);
        try {
            for (ErabiltzaileLaburpena erabiltzailea : sistema.erabiltzaileGuztiakLortu()) {
                model.addRow(new Object[] {
                        erabiltzailea.id(),
                        erabiltzailea.erabiltzaileIzena(),
                        erabiltzailea.izena(),
                        erabiltzailea.postaElektronikoa(),
                        erabiltzailea.aktibatua() ? "Aktibatuta" : "Desaktibatuta"
                });
            }
        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Errorea", JOptionPane.ERROR_MESSAGE);
        }
        hautapenaEguneratu();
    }

    // ===== Marco Mateos =====
    private void hautapenaEguneratu() {
        int selectedRow = erabiltzaileTaula.getSelectedRow();
        if (selectedRow < 0) {
            aktibatuButton.setEnabled(false);
            desaktibatuButton.setEnabled(false);
            return;
        }

        int modelRow = erabiltzaileTaula.convertRowIndexToModel(selectedRow);
        boolean aktibatuta = "Aktibatuta".equals(model.getValueAt(modelRow, 4));
        aktibatuButton.setEnabled(!aktibatuta);
        desaktibatuButton.setEnabled(aktibatuta);
    }

    // ===== Marco Mateos =====
    private void erabiltzailearenEgoeraAldatu(boolean aktibatuta) {
        int selectedRow = erabiltzaileTaula.getSelectedRow();
        if (selectedRow < 0) {
            return;
        }

        int modelRow = erabiltzaileTaula.convertRowIndexToModel(selectedRow);
        int erabiltzaileId = (Integer) model.getValueAt(modelRow, 0);
        try {
            if (!sistema.erabiltzaileAktibatutaEzarri(erabiltzaileId, aktibatuta)) {
                JOptionPane.showMessageDialog(this, "Erabiltzailea ez da aurkitu.", "Errorea",
                        JOptionPane.ERROR_MESSAGE);
                erabiltzaileakKargatu();
                return;
            }
            erabiltzaileakKargatu();
        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Errorea", JOptionPane.ERROR_MESSAGE);
        }
    }
}
