package eus.ehu.adsi.wordle;

import java.util.Date;
import java.util.List;

import eus.ehu.adsi.wordle.json.Json;
import eus.ehu.adsi.wordle.json.Json11;
import eus.ehu.adsi.wordle.json.Json12;
import eus.ehu.adsi.wordle.json.Json31;
import eus.ehu.adsi.wordle.json.Json51;
import eus.ehu.adsi.wordle.json.Json52;
import eus.ehu.adsi.wordle.json.Json63;

public class Sistema {

    private String egunekoHitza;
    private Date egunekoData;

    // ===== Marco Mateos =====
    public int identifikatu(String erabiltzailea, String pasahitza) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .identifikatu(erabiltzailea, pasahitza);
    }

    // ===== Marco Mateos =====
    public int berreskuratuPasahitza(String erabilatzailea, String galderarenErantzuna, String pasahitzBerria, String pasahitzKonfirmaketa) {
        ErabiltzaileKudeatzailea kudeatzailea = ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea();
        return kudeatzailea.berreskuratuPasahitza(
                erabilatzailea, galderarenErantzuna, pasahitzBerria, pasahitzKonfirmaketa)
                ? kudeatzailea.izenaEgiaztatu(erabilatzailea) : -1;
    }

    // ===== Marco Mateos =====
    public boolean desaktibatu(String erabiltzailea) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .desaktibatuErabiltzailea(erabiltzailea);
    }

    // ===== Marco Mateos =====
    public boolean administratzaileaDa(int erabiltzaileId) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .administratzaileaDa(erabiltzaileId);
    }

    // ===== Marco Mateos =====
    public Json12 konprobatuSortuta(Json11 json11) {
        ErabiltzaileKudeatzailea kudeatzailea = ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea();
        if (!kudeatzailea.erabiltzaileBerriaSortu(json11)) {
            return null;
        }
        return new Json12(
                json11.getErabiltzaileIzena().trim().toLowerCase(java.util.Locale.ROOT),
                json11.getEmaila().trim(),
                json11.getGalderaPertsonala().trim(),
                json11.getErantzuna().trim(),
                json11.getJaioData(),
                json11.getPasahitza());
    }

    public Json partidaAbiarazi(String aukeratua) {
        // TODO
        return null;
    }

    // === Asier Valdelvira ===
    public boolean hasiEgunekoHitza(int erabId, Date gaurkoData) {
        // false: erabiltzaileak gaur jokatu du. true: has daiteke, eta hitza prest dago
        egunekoData = gaurkoData; // erregistroak ere behar du
        boolean jokatuDu = ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .egiaztatuEgunekoHitzaJokatuta(erabId, gaurkoData);
        if (jokatuDu) {
            return false;
        }
        egunekoHitza = new Dictionary().lortuGaurkoHitza(gaurkoData);
        // Sartu orduko erregistratu: amaitu ezean "EZ JOKATUTA" geratzen da
        ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .erregistratuJokatuGabe(erabId, gaurkoData, egunekoHitza);
        return true;
    }

    // === Asier Valdelvira ===
    public void gordeEgunekoEmaitza(int erabId, boolean asmatuta, int saiakerak) {
        // Eguneko partida amaitzean emaitza gorde
        ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea().gordeEgunekoEmaitza(erabId, egunekoData, egunekoHitza, asmatuta, saiakerak);
    }

    // === Asier Valdelvira ===
    public Date getEgunekoData() {
        return egunekoData;
    }

    // === Asier Valdelvira ===
    public void gordeSaiakera(int erabId, int ordena, String saiakera) {
        ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .gordeSaiakera(erabId, egunekoData, ordena, saiakera);
    }

    // === Asier Valdelvira ===
    public List<String> lortuAurrerapena(int erabId) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea().lortuAurrerapena(erabId, egunekoData);
    }

    // === Asier Valdelvira ===
    public String getEgunekoHitza() {
        return egunekoHitza;
    }

    // === Asier Valdelvira ===
    public Json31[] lortuEgunekoHitzenErregistroa(int erabId) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea().lortuEgunekoHitzenErregistroa(erabId, egunekoData);
    }

    public Json63 partidaKalkulatu(Json json) {
        // TODO
        return null;
    }

    public Json51 estatistikaGlobalakLortu(String irizpidea) {
        // TODO
        return null;
    }

    public void erronkaAukeratuaBistaratu(int idErronka) {
        // TODO
    }

    public void gordeErronka(int idErab, String jasotzaileIzena, String hitza, String saiakeraKop, Date epemuga) {
        // TODO
    }

    public void erronkaAukeratua(int idErronka) {
        // TODO
    }

    public void erronkenHistorialaBistaratu(int idErab) {
        // TODO
    }

    public void erronkaAukeratuaJolastu(int idErronka) {
        // TODO
    }

    public boolean hitzaEgiaztatu(String hitza) {
        // TODO
        return false;
    }

    public Json52 estatistikaPertsonalakLortu(String erabiltzaileIzena) {
        // TODO
        return null;
    }

    public Json63 erabiltzailearenLorpenakJaso(String erabiltzaileIzena) {
        // TODO
        return null;
    }
}
