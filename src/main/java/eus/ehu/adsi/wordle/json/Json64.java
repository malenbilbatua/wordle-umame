package eus.ehu.adsi.wordle.json;

import java.util.Date;

public class Json64 {
    private String izenburua;
    private String irudia; // irudiaren helbidea edo URL-a
    private String deskribapena;
    private Date data;

    public Json64() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json64(String izenburua, String irudia, String deskribapena, Date data) {
        this.izenburua = izenburua;
        this.irudia = irudia;
        this.deskribapena = deskribapena;
        this.data = data;
    }

    public String getIzenburua() { return izenburua; }
    public void setIzenburua(String izenburua) { this.izenburua = izenburua; }
   
    public String getIrudia() { return irudia; }
    public void setIrudia(String irudia) { this.irudia = irudia; }
   
    public String getDeskribapena() { return deskribapena; }
    public void setDeskribapena(String deskribapena) { this.deskribapena = deskribapena; }
   
    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }
}
