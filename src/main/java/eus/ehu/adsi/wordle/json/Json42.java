package eus.ehu.adsi.wordle.json;

import java.util.Date;

// JSON42: erronka baten informazioa
public class Json42 {
    private int id;
    private String sortzailea;
    private String jasotzailea;
    private String emaitza;
    private String hitza;
    private String saiakerak;
    private Date sorreraData;
    private Date jolasData;
    private Date epemugaData;

    public Json42() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json42(int id, String sortzailea, String jasotzailea, String emaitza, String hitza, String saiakerak, Date sorreraData, Date jolasData, Date epemugaData) {
        this.id = id;
        this.sortzailea = sortzailea;
        this.jasotzailea = jasotzailea;
        this.emaitza = emaitza;
        this.hitza = hitza;
        this.saiakerak = saiakerak;
        this.sorreraData = sorreraData;
        this.jolasData = jolasData;
        this.epemugaData = epemugaData;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSortzailea() { return sortzailea; }
    public void setSortzailea(String sortzailea) { this.sortzailea = sortzailea; }

    public String getJasotzailea() { return jasotzailea; }
    public void setJasotzailea(String jasotzailea) { this.jasotzailea = jasotzailea; }

    public String getEmaitza() { return emaitza; }
    public void setEmaitza(String emaitza) { this.emaitza = emaitza; }

    public String getHitza() { return hitza; }
    public void setHitza(String hitza) { this.hitza = hitza; }

    public String getSaiakerak() { return saiakerak; }
    public void setSaiakerak(String saiakerak) { this.saiakerak = saiakerak; }

    public Date getSorreraData() { return sorreraData; }
    public void setSorreraData(Date sorreraData) { this.sorreraData = sorreraData; }

    public Date getJolasData() { return jolasData; }
    public void setJolasData(Date jolasData) { this.jolasData = jolasData; }

    public Date getEpemugaData() { return epemugaData; }
    public void setEpemugaData(Date epemugaData) { this.epemugaData = epemugaData; }
}
