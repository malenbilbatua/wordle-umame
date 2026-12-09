package eus.ehu.adsi.wordle.json;

import java.util.List;

public class Json51 {
    private String irizpidea;
    private List<Json511> sailkapena;

    public Json51() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json51(String irizpidea, List<Json511> sailkapena) {
        this.irizpidea = irizpidea;
        this.sailkapena = sailkapena;
    }

    public String getIrizpidea() { return irizpidea; }
    public void setIrizpidea(String irizpidea) { this.irizpidea = irizpidea; }

    public List<Json511> getSailkapena() { return sailkapena; }
    public void setSailkapena(List<Json511> sailkapena) { this.sailkapena = sailkapena; }
}
