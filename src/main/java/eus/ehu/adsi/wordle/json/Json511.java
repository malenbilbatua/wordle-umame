package eus.ehu.adsi.wordle.json;

public class Json511 {
    private String erabiltzaileIzena;
    private int kopurua;

    public Json511() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json511(String erabiltzaileIzena, int kopurua) {
        this.erabiltzaileIzena = erabiltzaileIzena;
        this.kopurua = kopurua;
    }

    public String getErabiltzaileIzena() { return erabiltzaileIzena; }
    public void setErabiltzaileIzena(String erabiltzaileIzena) { this.erabiltzaileIzena = erabiltzaileIzena; }
    
    public int getKopurua() { return kopurua; }
    public void setKopurua(int kopurua) { this.kopurua = kopurua; }

}
