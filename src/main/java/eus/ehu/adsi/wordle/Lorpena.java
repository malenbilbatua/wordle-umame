package eus.ehu.adsi.wordle;

import java.awt.Image;
import java.util.Date;

import eus.ehu.adsi.wordle.json.Json64;

public class Lorpena{

 private Image irudia;
 private String izenburua;
 private String deskribapena;
 private Date data;

 public Lorpena(Image irudia, String izenburua, String deskribapena, Date data) {
        this.irudia = irudia;
        this.izenburua = izenburua;
        this.deskribapena = deskribapena;
        this.data = data;
    }

    public Image getIrudia() {
        return irudia;
    }

    public String getIzenburua() {
        return izenburua;
    }

    public String getDeskribapena() {
        return deskribapena;
    }

    public Date getData() {
        return data;
    }

//method(type): type

public boolean hauBadago(String lorpenizenburua) {
    return this.izenburua.equals(lorpenizenburua);
}

public Json64 getInfoGuztia() {
    // TODO
    return null;
}

}