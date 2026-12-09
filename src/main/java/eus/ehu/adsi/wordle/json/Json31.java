package eus.ehu.adsi.wordle.json;

import java.util.Date;

public class Json31{
    private Date data;
    private String hitza;
    private boolean asmatuta;
    private int saiakerak;

    public Json31() {
        // Constructor vacío necesario para las librerías JSON
    }  

    public Json31(Date data, String hitza, boolean asmatuta, int saiakerak) {
        this.data = data;
        this.hitza = hitza;
        this.asmatuta = asmatuta;
        this.saiakerak = saiakerak;
    }   

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

    public String getHitza() { return hitza; }
    public void setHitza(String hitza) { this.hitza = hitza; }

    public boolean isAsmatuta() { return asmatuta; }
    public void setAsmatuta(boolean asmatuta) { this.asmatuta = asmatuta; }

    public int getSaiakerak() { return saiakerak; }
    public void setSaiakerak(int saiakerak) { this.saiakerak = saiakerak; }
}
