package eus.ehu.adsi.wordle.json;

import java.util.List;

public class Json52 {
    private String erabiltzaileIzena;
    private List<Json521> irizpidea;

    public Json52() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json52(String erabiltzaileIzena, List<Json521> irizpidea) {
        this.erabiltzaileIzena = erabiltzaileIzena;
        this.irizpidea = irizpidea;
    }

    public String getErabiltzaileIzena() { return erabiltzaileIzena; }
    public void setErabiltzaileIzena(String erabiltzaileIzena) { this.erabiltzaileIzena = erabiltzaileIzena; }
   
    public List<Json521> getIrizpidea() { return irizpidea; }
    public void setIrizpidea(List<Json521> irizpidea) { this.irizpidea = irizpidea; }

}
