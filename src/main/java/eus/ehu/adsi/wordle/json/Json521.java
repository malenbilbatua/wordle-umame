package eus.ehu.adsi.wordle.json;

public class Json521 {
    private String erabiltzaileIzena;
    private int bolada;
    private int winrate;
    private int saiakerak;

    public Json521() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json521(String erabiltzaileIzena, int bolada, int winrate, int saiakerak) {
        this.erabiltzaileIzena = erabiltzaileIzena;
        this.bolada = bolada;
        this.winrate = winrate;
        this.saiakerak = saiakerak;
    }

    public String getErabiltzaileIzena() { return erabiltzaileIzena; }
    public void setErabiltzaileIzena(String erabiltzaileIzena) { this.erabiltzaileIzena = erabiltzaileIzena; }
   
    public int getBolada() { return bolada; }
    public void setBolada(int bolada) { this.bolada = bolada; }
    
    public int getWinrate() { return winrate; }
    public void setWinrate(int winrate) { this.winrate = winrate; }
  
    public int getSaiakerak() { return saiakerak; }
    public void setSaiakerak(int saiakerak) { this.saiakerak = saiakerak; }

}
