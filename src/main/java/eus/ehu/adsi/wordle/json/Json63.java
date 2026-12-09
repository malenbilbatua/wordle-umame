package eus.ehu.adsi.wordle.json;

import java.util.List;

// JSON63: lorpenen (intsignien) zerrenda. Elementu bakoitza Json64 bat da
// (izenburua, irudia, deskribapena, data)
public class Json63 {
    private List<Json64> zerrenda;

    public Json63() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json63(List<Json64> zerrenda) {
        this.zerrenda = zerrenda;
    }

    public List<Json64> getZerrenda() { return zerrenda; }
    public void setZerrenda(List<Json64> zerrenda) { this.zerrenda = zerrenda; }
}
