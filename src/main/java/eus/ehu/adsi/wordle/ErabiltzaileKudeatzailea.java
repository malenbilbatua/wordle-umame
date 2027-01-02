package eus.ehu.adsi.wordle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import eus.ehu.adsi.wordle.json.Json;
import eus.ehu.adsi.wordle.json.Json11;
import eus.ehu.adsi.wordle.json.Json12;
import eus.ehu.adsi.wordle.json.Json31;
import eus.ehu.adsi.wordle.json.Json41;
import eus.ehu.adsi.wordle.json.Json42;
import eus.ehu.adsi.wordle.json.Json51;
import eus.ehu.adsi.wordle.json.Json52;
import eus.ehu.adsi.wordle.json.Json63;

public class ErabiltzaileKudeatzailea {

    private static ErabiltzaileKudeatzailea nireErabiltzaileKudeatzailea = null;
    private ArrayList<Erabiltzailea> erabiltzaileZerrenda;

    private ErabiltzaileKudeatzailea() {
        erabiltzaileZerrenda = new ArrayList<Erabiltzailea>();
    }

    public static ErabiltzaileKudeatzailea getErabiltzaileKudeatzailea() {
        if (nireErabiltzaileKudeatzailea == null) {
            nireErabiltzaileKudeatzailea = new ErabiltzaileKudeatzailea();
        }
        return nireErabiltzaileKudeatzailea;
    }

    public void erabiltzaileBerriaGehitu(Erabiltzailea pErabiltzaile) {
        erabiltzaileZerrenda.add(pErabiltzaile);
    }

    public Erabiltzailea erabiltzaileaAurkitu(int erabiltzaileId) {
        for (Erabiltzailea erabiltzaile : erabiltzaileZerrenda) {
            if (erabiltzaile.getErabId() == erabiltzaileId) {
                return erabiltzaile;
            }
        }
        return null;
    }

     // ===== Marco Mateos =====
    public int identifikatu(String pErabiltzaileIzena, String pPasahitza) {
        String sql = "SELECT idErab FROM ERABILTZAILEA "
                   + "WHERE lower(erabiltzaileIzena) = lower(?) AND pasahitza = ? "
                   + "AND desaktibatuta = 0";
        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pErabiltzaileIzena == null ? "" : pErabiltzaileIzena.trim());
            ps.setString(2, pPasahitza == null ? "" : pPasahitza);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt("idErab") : -1;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da erabiltzailea identifikatu", e);
        }
    }

    // ===== Marco Mateos =====
    public boolean berreskuratuPasahitza(String pErabiltzaileIzena, String pErantzuna,
            String pPasahitzaBerria, String pPasahitzaBerriaErrepikatu) {
        if (hutsik(pErabiltzaileIzena) || hutsik(pErantzuna) || hutsik(pPasahitzaBerria)
                || !pPasahitzaBerria.equals(pPasahitzaBerriaErrepikatu)) {
            return false;
        }
        String sql = "UPDATE ERABILTZAILEA SET pasahitza = ? "
                   + "WHERE lower(erabiltzaileIzena) = lower(?) "
                   + "AND lower(pasahitzaErantzuna) = lower(?) AND desaktibatuta = 0";
        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pPasahitzaBerria);
            ps.setString(2, pErabiltzaileIzena.trim());
            ps.setString(3, pErantzuna.trim());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da pasahitza berreskuratu", e);
        }
    }

    // ===== Marco Mateos =====
    public boolean konprobatu(Json11 pJson) {
        if (pJson == null || hutsik(pJson.getErabiltzaileIzena()) || hutsik(pJson.getEmaila())
                || hutsik(pJson.getGalderaPertsonala()) || hutsik(pJson.getErantzuna())
                || pJson.getJaioData() == null || hutsik(pJson.getPasahitza())
                || !pJson.getPasahitza().equals(pJson.getPasahitzaKonfirmaketa())) {
            return false;
        }
        return izenaEgiaztatu(pJson.getErabiltzaileIzena()) == -1;
    }

    // ===== Marco Mateos =====
    public boolean erabiltzaileBerriaSortu(Json11 pJson) {
        if (!konprobatu(pJson)) {
            return false;
        }
        String username = pJson.getErabiltzaileIzena().trim().toLowerCase(java.util.Locale.ROOT);
        String sql = """
                INSERT INTO ERABILTZAILEA
                    (izena, erabiltzaileIzena, pasahitza, pasahitzaGaldera,
                     pasahitzaErantzuna, postaElektronikoa, jaiotzeData)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, username);
            ps.setString(3, pJson.getPasahitza());
            ps.setString(4, pJson.getGalderaPertsonala().trim());
            ps.setString(5, pJson.getErantzuna().trim().toLowerCase(java.util.Locale.ROOT));
            ps.setString(6, pJson.getEmaila().trim());
            ps.setString(7, new SimpleDateFormat("yyyy-MM-dd").format(pJson.getJaioData()));
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                return false;
            }
            throw new IllegalStateException("Ezin izan da erabiltzailea sortu", e);
        }
    }

    // ===== Marco Mateos =====
    public int izenaEgiaztatu(String pErabiltzaileIzena) {
        if (hutsik(pErabiltzaileIzena)) {
            return -1;
        }
        String sql = "SELECT idErab FROM ERABILTZAILEA "
                   + "WHERE lower(erabiltzaileIzena) = lower(?)";
        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pErabiltzaileIzena.trim());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt("idErab") : -1;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da erabiltzaile-izena egiaztatu", e);
        }
    }

    // ===== Marco Mateos =====
    public String getErabiltzaileIzena(int pErabiltzaileId) {
        String sql = "SELECT erabiltzaileIzena FROM ERABILTZAILEA WHERE idErab = ?";
        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pErabiltzaileId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("erabiltzaileIzena") : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da erabiltzaile-izena lortu", e);
        }
    }

    // ===== Marco Mateos =====
    public boolean administratzaileaDa(int pErabiltzaileId) {
        String sql = "SELECT 1 FROM ERABILTZAILEA "
                   + "WHERE idErab = ? AND adminDa = 1 AND desaktibatuta = 0";
        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pErabiltzaileId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da administratzaile-rola egiaztatu", e);
        }
    }

    // ==== Marco Mateos =====
    public List<ErabiltzaileLaburpena> erabiltzaileGuztiakLortu() {
        String sql = """
                SELECT idErab, izena, erabiltzaileIzena, postaElektronikoa, desaktibatuta
                FROM ERABILTZAILEA
                WHERE adminDa = 0
                ORDER BY idErab
                """;
        List<ErabiltzaileLaburpena> erabiltzaileak = new ArrayList<>();
        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    erabiltzaileak.add(new ErabiltzaileLaburpena(
                            rs.getInt("idErab"),
                            rs.getString("izena"),
                            rs.getString("erabiltzaileIzena"),
                            rs.getString("postaElektronikoa"),
                            rs.getInt("desaktibatuta") == 0));
                }
                return erabiltzaileak;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan dira erabiltzaileak lortu", e);
        }
    }
    
    // ==== Marco Mateos =====
    public boolean erabiltzaileAktibatutaEzarri(int erabiltzaileId, boolean aktibatuta) {
        String sql = "UPDATE ERABILTZAILEA SET desaktibatuta = ? WHERE idErab = ?";
        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, aktibatuta ? 0 : 1);
            ps.setInt(2, erabiltzaileId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da erabiltzailearen egoera aldatu", e);
        }
    }

    public void gehituErronka(Erabiltzailea erabiltzaile, Json42 erronkaBerriaInfo) {
        // TODO
    }

    public Json41 getErronkenHistoriala(Erabiltzailea erabiltzailea) {
        // TODO
        return null;
    }

    // ===== Marco Mateos =====
    public boolean desaktibatuErabiltzailea(String erabiltzailea) {
        if (hutsik(erabiltzailea)) {
            return false;
        }
        String sql = "UPDATE ERABILTZAILEA SET desaktibatuta = 1 "
                   + "WHERE lower(erabiltzaileIzena) = lower(?) AND desaktibatuta = 0";
        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, erabiltzailea.trim());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da erabiltzailea desaktibatu", e);
        }
    }

    // ===== Marco Mateos =====
    private static boolean hutsik(String balioa) {
        return balioa == null || balioa.isBlank();
    }

    public void kudeatuErabiltzailearenIntsigniak(Erabiltzailea pErabiltzailea, String insigniarenIzena) {
        // TODO
    }

    // === Asier Valdelvira ===
    public boolean egiaztatuEgunekoHitzaJokatuta(int erabiltzaileId, Date gaurkoData) {
        String data = new SimpleDateFormat("yyyy-MM-dd").format(gaurkoData);
        // Jokatuta: hitza jokatuta edo egun hori pasatuta dago
        String sql = "SELECT 1 FROM EGUNEKO_HITZA_ERREGISTROA WHERE idErab = ? AND ((data = ? AND saiakerak > 0) OR data > ?)";

        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, erabiltzaileId);
            ps.setString(2, data);
            ps.setString(3, data);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da erregistroa kontsultatu", e);
        }
    }

    // === Asier Valdelvira ===
    public void gordeEgunekoEmaitza(int erabiltzaileId, Date eguna, String hitza, boolean asmatuta, int saiakerak) {
        String data = new SimpleDateFormat("yyyy-MM-dd").format(eguna);
        // "EZ JOKATUTA" errenkada badago, eguneratu (behin bakarrik)
        String sql = "INSERT INTO EGUNEKO_HITZA_ERREGISTROA "
                   + "(idErab, data, hitza, asmatuta, saiakerak) VALUES (?, ?, ?, ?, ?) "
                   + "ON CONFLICT (idErab, data) DO UPDATE SET "
                   + "asmatuta = excluded.asmatuta, saiakerak = excluded.saiakerak "
                   + "WHERE saiakerak = 0";

        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, erabiltzaileId);
            ps.setString(2, data);
            ps.setString(3, hitza);
            ps.setInt(4, asmatuta ? 1 : 0);
            ps.setInt(5, saiakerak);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da emaitza gorde", e);
        }
    }

    // === Asier Valdelvira ===
    public void erregistratuJokatuGabe(int erabiltzaileId, Date eguna, String hitza) {
    // Egun bat "EZ JOKATUTA" bezala erregistratu (saiakerak = 0).
    // Errenkada badago, ez da ezer aldatzen
        String sql = "INSERT OR IGNORE INTO EGUNEKO_HITZA_ERREGISTROA "
                   + "(idErab, data, hitza, asmatuta, saiakerak) VALUES (?, ?, ?, 0, 0)";

        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, erabiltzaileId);
            ps.setString(2, new SimpleDateFormat("yyyy-MM-dd").format(eguna));
            ps.setString(3, hitza);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da eguna erregistratu", e);
        }
    }

    // === Asier Valdelvira ===
    private void beteJokatuGabekoEgunak(int erabiltzaileId, Date gaur) {
    // Erabiltzailea sartu ez den egunak bete, lehen egunetik atzo arte
        String sql = "SELECT MIN(data) FROM EGUNEKO_HITZA_ERREGISTROA WHERE idErab = ?";
        String lehena;

        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, erabiltzaileId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                lehena = rs.getString(1);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da erregistroa irakurri", e);
        }
        if (lehena == null) {
            return; // inoiz ez da sartu: erregistroa hutsik
        }

        LocalDate azkena = LocalDate.parse(new SimpleDateFormat("yyyy-MM-dd").format(gaur));
        Dictionary hiztegia = new Dictionary();
        for (LocalDate eguna = LocalDate.parse(lehena); eguna.isBefore(azkena); eguna = eguna.plusDays(1)) {
            Date data = java.sql.Date.valueOf(eguna);
            // Egun horretan hitzik ez bazegoen, orain sortzen da
            erregistratuJokatuGabe(erabiltzaileId, data, hiztegia.lortuGaurkoHitza(data));
        }
    }

    // === Asier Valdelvira ===
    public Json31[] lortuEgunekoHitzenErregistroa(int erabiltzaileId, Date gaur) {
    // Erabiltzailearen eguneko hitzen erregistroa, berrienetik zaharrenera.
    // saiakerak = 0 bada, egun hori ez zuen jokatu
        beteJokatuGabekoEgunak(erabiltzaileId, gaur);

        // Gaurko eguna amaituta badago bakarrik erakusten da
        String sql = """
                SELECT data, hitza, asmatuta, saiakerak
                FROM EGUNEKO_HITZA_ERREGISTROA
                WHERE idErab = ? AND (saiakerak > 0 OR data < ? OR data < (SELECT MAX(data) FROM EGUNEKO_HITZA_ERREGISTROA WHERE idErab = ?))
                ORDER BY data DESC
                """;
        SimpleDateFormat formatua = new SimpleDateFormat("yyyy-MM-dd");
        ArrayList<Json31> erregistroa = new ArrayList<>();

        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, erabiltzaileId);
            ps.setString(2, formatua.format(gaur));
            ps.setInt(3, erabiltzaileId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    erregistroa.add(new Json31(
                            formatua.parse(rs.getString("data")),
                            rs.getString("hitza"),
                            rs.getInt("asmatuta") == 1,
                            rs.getInt("saiakerak")));
                }
            }
        } catch (SQLException | ParseException e) {
            throw new IllegalStateException("Ezin izan da erregistroa irakurri", e);
        }
        return erregistroa.toArray(new Json31[0]);
    }

    // === Asier Valdelvira ===
    public void gordeSaiakera(int erabiltzaileId, Date eguna, int ordena, String saiakera) {
    // Amaitu gabeko partidaren saiakera bat gorde
        String sql = "INSERT OR REPLACE INTO EGUNEKO_HITZA_AURRERAPENA "
                   + "(idErab, data, ordena, saiakera) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, erabiltzaileId);
            ps.setString(2, new SimpleDateFormat("yyyy-MM-dd").format(eguna));
            ps.setInt(3, ordena);
            ps.setString(4, saiakera);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da saiakera gorde", e);
        }
    }

    // === Asier Valdelvira ===
    public List<String> lortuAurrerapena(int erabiltzaileId, Date eguna) {
    // Egun horretako saiakerak ordenan itzuli. Aurreko egunetakoak ezabatu egiten dira
        String data = new SimpleDateFormat("yyyy-MM-dd").format(eguna);
        String ezabatu = "DELETE FROM EGUNEKO_HITZA_AURRERAPENA WHERE data < ?";
        String bilatu = "SELECT saiakera FROM EGUNEKO_HITZA_AURRERAPENA "
                      + "WHERE idErab = ? AND data = ? ORDER BY ordena";
        List<String> saiakerak = new ArrayList<>();

        try (Connection conn = DBKudeatzailea.konektatu();
             PreparedStatement delete = conn.prepareStatement(ezabatu);
             PreparedStatement select = conn.prepareStatement(bilatu)) {
            delete.setString(1, data);
            delete.executeUpdate();

            select.setInt(1, erabiltzaileId);
            select.setString(2, data);
            try (ResultSet rs = select.executeQuery()) {
                while (rs.next()) {
                    saiakerak.add(rs.getString("saiakera"));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da aurrerapena irakurri", e);
        }
        return saiakerak;
    }

    public Json41 erronkaEzJolastuakAtera(Erabiltzailea erabiltzailea) {
        // TODO
        return null;
    }

    public Json51 estatistikaGlobalakLortu(String irizpidea) {
        // TODO
        return null;
    }

    public Json52 estatistikaPertsonalakLortu(String erabiltzaileIzena) {
        // TODO
        return null;
    }

    public Json63 kudeatuErabiltzailearenIntsigniak(Erabiltzailea erabiltzailea, Json json62) {
        // TODO
        return null;
    }

    public Json63 getErabiltzailearenIntsigniak(Erabiltzailea erabiltzailea) {
        // TODO
        return null;
    }
}
