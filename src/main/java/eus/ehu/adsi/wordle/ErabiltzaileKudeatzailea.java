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
        // TODO
        return false;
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
