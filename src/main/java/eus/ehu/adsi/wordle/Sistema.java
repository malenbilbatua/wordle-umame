package eus.ehu.adsi.wordle;

import java.util.Date;

import eus.ehu.adsi.wordle.json.Json;
import eus.ehu.adsi.wordle.json.Json11;
import eus.ehu.adsi.wordle.json.Json12;
import eus.ehu.adsi.wordle.json.Json31;
import eus.ehu.adsi.wordle.json.Json51;
import eus.ehu.adsi.wordle.json.Json52;
import eus.ehu.adsi.wordle.json.Json63;

public class Sistema {

    public int identifikatu(String erabiltzailea, String pasahitza) {
        // TODO
        return -1;
    }

    public int berreskuratuPasahitza(String erabilatzailea, String galderarenErantzuna, String pasahitzBerria, String pasahitzKonfirmaketa) {
        // TODO
        return -1;
    }

    public boolean desaktibatu(String erabiltzailea) {
        // TODO
        return false;
    }

    public Json12 konprobatuSortuta(Json11 json11) {
        // TODO
        return null;
    }

    public Json partidaAbiarazi(String aukeratua) {
        // TODO
        return null;
    }

    private String egunekoHitza;
    private Date egunekoData;

    // false: erabiltzaileak gaur jokatu du. true: has daiteke, eta hitza prest dago
    public boolean hasiEgunekoHitza(int erabId, Date gaurkoData) {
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

    // Eguneko partida amaitzean emaitza gorde
    public void gordeEgunekoEmaitza(int erabId, boolean asmatuta, int saiakerak) {
        ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .gordeEgunekoEmaitza(erabId, egunekoData, egunekoHitza, asmatuta, saiakerak);
    }

    public Date getEgunekoData() {
        return egunekoData;
    }

    public void gordeSaiakera(int erabId, int ordena, String saiakera) {
        ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .gordeSaiakera(erabId, egunekoData, ordena, saiakera);
    }

    public java.util.List<String> lortuAurrerapena(int erabId) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .lortuAurrerapena(erabId, egunekoData);
    }

    public String getEgunekoHitza() {
        return egunekoHitza;
    }

    public Json31[] lortuEgunekoHitzenErregistroa(int erabId) {
        return ErabiltzaileKudeatzailea.getErabiltzaileKudeatzailea()
                .lortuEgunekoHitzenErregistroa(erabId, egunekoData);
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
