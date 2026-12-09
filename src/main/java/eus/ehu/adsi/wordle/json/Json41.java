package eus.ehu.adsi.wordle.json;

import java.util.List;

// JSON41: erronken zerrenda. Elementu bakoitza Json42 bat da
// (id, sortzailea, jasotzailea, emaitza, hitza, saiakerak, sorreraData, jolasData, epemugaData)
public class Json41 {
    private List<Json42> erronkak;

    public Json41() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json41(List<Json42> erronkak) {
        this.erronkak = erronkak;
    }

    public List<Json42> getErronkak() { return erronkak; }
    public void setErronkak(List<Json42> erronkak) { this.erronkak = erronkak; }
}
