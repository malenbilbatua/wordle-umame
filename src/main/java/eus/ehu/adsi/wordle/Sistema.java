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
    public int identifikatu(String pErabiltzailea, String pPasahitza) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .identifikatu(pErabiltzailea, pPasahitza);
    }

    // ===== Marco Mateos =====
    public int berreskuratuPasahitza(String pErabiltzailea, String pGalderarenErantzuna, String pPasahitzBerria, String pPasahitzKonfirmaketa) {
        ErabiltzaileKudeatzailea kudeatzailea = ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea();
        return kudeatzailea.berreskuratuPasahitza(
                pErabiltzailea, pGalderarenErantzuna, pPasahitzBerria, pPasahitzKonfirmaketa)
                ? kudeatzailea.izenaEgiaztatu(pErabiltzailea) : -1;
    }

    // ===== Marco Mateos =====
    public boolean desaktibatu(String pErabiltzailea) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .desaktibatuErabiltzailea(pErabiltzailea);
    }

    // ===== Marco Mateos =====
    public boolean administratzaileaDa(int pErabiltzaileId) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .administratzaileaDa(pErabiltzaileId);
    }

    public List<ErabiltzaileLaburpena> erabiltzaileGuztiakLortu() {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .erabiltzaileGuztiakLortu();
    }

    public boolean erabiltzaileAktibatutaEzarri(int erabiltzaileId, boolean aktibatuta) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .erabiltzaileAktibatutaEzarri(erabiltzaileId, aktibatuta);
    }

    // ===== Marco Mateos =====
    public Json12 konprobatuSortuta(Json11 pJson11) {
        ErabiltzaileKudeatzailea kudeatzailea = ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea();
        if (!kudeatzailea.erabiltzaileBerriaSortu(pJson11)) {
            return null;
        }
        return new Json12(
                pJson11.getErabiltzaileIzena().trim().toLowerCase(java.util.Locale.ROOT),
                pJson11.getEmaila().trim(),
                pJson11.getGalderaPertsonala().trim(),
                pJson11.getErantzuna().trim(),
                pJson11.getJaioData(),
                pJson11.getPasahitza());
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
