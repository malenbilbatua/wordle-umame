package eus.ehu.adsi.wordle;

import java.util.ArrayList;
import java.util.Date;

import eus.ehu.adsi.wordle.json.Json;
import eus.ehu.adsi.wordle.json.Json11;
import eus.ehu.adsi.wordle.json.Json31;
import eus.ehu.adsi.wordle.json.Json41;
import eus.ehu.adsi.wordle.json.Json42;
import eus.ehu.adsi.wordle.json.Json51;
import eus.ehu.adsi.wordle.json.Json52;
import eus.ehu.adsi.wordle.json.Json63;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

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

    public void identifikatu(String erabiltzaileIzena, String pasahitza) {
        // TODO
    }

    public void berreskuratuPasahitza(String erabiltzaileIzena, String erantzuna, String pasahitzaBerria, String pasahitzaBerriaErrepikatu) {
        // TODO
    }

    public boolean konprobatu(Json11 json) {
        // TODO
        return false;
    }

    public int izenaEgiaztatu(String erabiltzaileIzena) {
        // TODO
        return -1;
    }

    public String getErabiltzaileIzena(int erabiltzaileId) {
        // TODO
        return null;
    }

    public void gehituErronka(Erabiltzailea erabiltzaile, Json42 erronkaBerriaInfo) {
        // TODO
    }

    public Json41 getErronkenHistoriala(Erabiltzailea erabiltzailea) {
        // TODO
        return null;
    }

    public boolean desaktibatuErabiltzailea(String erabiltzailea) {
        // TODO
        return false;
    }

    public void kudeatuErabiltzailearenIntsigniak(Erabiltzailea pErabiltzailea, String insigniarenIzena) {
        // TODO
    }

    public boolean egiaztatuEgunekoHitzaJokatuta(int erabiltzaileId, Date gaurkoData) {
        // true itzultzen du erabiltzaileak egun horretako hitza dagoeneko jokatu badu
        // Data testu bihurtu, datu-basean bezala
        String data = new SimpleDateFormat("yyyy-MM-dd").format(gaurkoData);
        // Erabiltzaile eta data horretarako erregistrorik dagoen bilatu
        String sql = "SELECT 1 FROM EGUNEKO_HITZA_ERREGISTROA WHERE idErab = ? AND data = ?";

        try (Connection conn = DBKudeatzailea.konektatu();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, erabiltzaileId);
            ps.setString(2, data);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); // errenkadarik badago, jokatu du
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Ezin izan da erregistroa kontsultatu", e);
        }
    }

    public void gordeEgunekoEmaitza(int erabiltzaileId, Date eguna, String hitza, boolean asmatuta, int saiakerak) {
        // Eguneko partidaren emaitza gordetzen du (egunean behin bakarrik)
        String data = new SimpleDateFormat("yyyy-MM-dd").format(eguna);
        String sql = "INSERT OR IGNORE INTO EGUNEKO_HITZA_ERREGISTROA (idErab, data, hitza, asmatuta, saiakerak) VALUES (?, ?, ?, ?, ?)";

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

    public Json31[] lortuEgunekoHitzenErregistroa(int erabiltzaileId) {
        // TODO
        return null;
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
