package eus.ehu.adsi.wordle;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Locale;

public class DatuHasieratzailea {

    public static void hasieratu() {
        DBKudeatzailea.sortuTaulak();
        kargatuHitzak();
        sortuProbaErabiltzailea();
    }

    // words.txt fitxategiko hitzak HITZA taulan sartu
    private static void kargatuHitzak() {
        String sql = "INSERT OR IGNORE INTO HITZA (hitza) VALUES (?)";

        try (InputStream input = DatuHasieratzailea.class.getResourceAsStream("/words.txt");
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(input, StandardCharsets.UTF_8));
             Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false); // transakzio bakarra: askoz azkarragoa
            String lerroa;
            while ((lerroa = reader.readLine()) != null) {
                String hitza = lerroa.trim().toUpperCase(Locale.ROOT);
                if (!hitza.isEmpty()) {
                    ps.setString(1, hitza);
                    ps.executeUpdate();
                }
            }
            conn.commit();
        } catch (IOException | SQLException e) {
            throw new IllegalStateException("Ezin izan dira hitzak kargatu", e);
        }
    }

    // Behin-behinekoa: identifikazioa prest egon arte
    private static void sortuProbaErabiltzailea() {
        String sql = "INSERT OR IGNORE INTO ERABILTZAILEA (izena, erabiltzaileIzena, pasahitza) "
                   + "VALUES ('Proba', 'proba', 'proba')";

        try (Connection conn = DBKudeatzailea.konektatu();
             Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da proba erabiltzailea sortu", e);
        }
    }
}
