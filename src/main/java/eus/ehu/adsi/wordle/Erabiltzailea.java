package eus.ehu.adsi.wordle;

import java.util.Date;
import java.util.List;

import eus.ehu.adsi.wordle.json.Json31;
import eus.ehu.adsi.wordle.json.Json41;
import eus.ehu.adsi.wordle.json.Json42;
import eus.ehu.adsi.wordle.json.Json52;
import eus.ehu.adsi.wordle.json.Json63;

public class Erabiltzailea{
    private int erabId;
    private String izena;
    private String erabiltzaileIzena;
    private String pasahitza;
    private String pasahitzaGaldera;
    private String pasahitzaErantzuna;
    private boolean administratzailea;
    private boolean aktibatua;
    private String emaila;
    private Date jaioData;
    private List<Lorpena> lorpenak;
    private Json41 erronkenHistoriala;
    private Json41 jolastuGabekoErronkak;
    private List<Json31> egunekoHitzaErregsitroa;
    private Json52 estatistikaPertsonalak;

    public Erabiltzailea(int erabId, String izena, String erabiltzaileIzena, String pasahitza, String pasahitzaGaldera, String pasahitzaErantzuna, boolean administratzailea, boolean aktibatua, String emaila, Date jaioData){
        this.erabId = erabId;
        this.izena = izena;
        this.erabiltzaileIzena = erabiltzaileIzena;
        this.pasahitza = pasahitza;
        this.pasahitzaGaldera = pasahitzaGaldera;
        this.pasahitzaErantzuna = pasahitzaErantzuna;
        this.administratzailea = administratzailea;
        this.aktibatua = aktibatua;
        this.emaila = emaila;
        this.jaioData = jaioData;
    }

    public int getErabId() {
        return erabId;
    }

    public boolean egunekoHitzaJokatuDu(Date pGaurkoData) {
        // TODO
        return false;
    }

    public List<Json31> lortuEgunekoHitzaErregistroa() {
        return egunekoHitzaErregsitroa;
    }

    public Erabiltzailea getErabiltzailea() {
        return this;
    }

    public Json63 kudeatuIntsigniak(List<String> pIntsigniak) {
        // TODO
        return null;
    }

    public Json63 getIntsigniak() {
        // TODO
        return null;
    }

    public boolean berdinak(String pErabiltzaileIzena, String pPasahitza) {
        return this.erabiltzaileIzena.equals(pErabiltzaileIzena) && this.pasahitza.equals(pPasahitza);
    }

    public boolean zuzena(String pErabiltzaileIzena, String pGalderarenErantzuna, String pPasahitza, String pasahitzKonfirmaketa) {
        // TODO
        return false;
    }
    
    public boolean erabiltzaileaDa(int pErabId) {
        return this.erabId == pErabId;
    }

    public int izenEgokia(String pIzena) {
        // TODO
        return -1;
    }

    public String getIzena() {
        return izena;
    }

    public Json41 getErronkenEzJolastuak() {
        //TODO
        return null;
    }

    public void gehituErronka(Json42 pErronkaBerriaInfo) {
        //TODO
    }

    public Json41 getErronkenHistoriala() {
        //TODO
        return this.erronkenHistoriala;
    }
}