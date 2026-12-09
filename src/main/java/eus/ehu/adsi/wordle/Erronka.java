package eus.ehu.adsi.wordle;

import java.util.Date;

import eus.ehu.adsi.wordle.json.Json42;

public class Erronka{
private int id;
private String sortzailea;
private String jasotzailea;
private String emaitza;
private String Hitza;
private String saiakerak;
private Date epemugaData;
private Date sorreraData;
private Date jolasData;

public Erronka(int id, String sortzailea, String jasotzailea, String emaitza, String hitza, String saiakerak, Date epemugaData, Date sorreraData, Date jolasData) {
    this.id = id;
    this.sortzailea = sortzailea;
    this.jasotzailea = jasotzailea;
    this.emaitza = emaitza;
    this.Hitza = hitza;
    this.saiakerak = saiakerak;
    this.epemugaData = epemugaData;
    this.sorreraData = sorreraData;
    this.jolasData = jolasData;

}

public Erronka getErronka() {
    return this;
}

public boolean erronkaDa(int idErronka){
    return this.id == idErronka;
}


public Json42 getErronkaInfo(){
    Json42 json42 = new Json42();
    json42.setId(this.id);
    json42.setSortzailea(this.sortzailea);
    json42.setJasotzailea(this.jasotzailea);
    json42.setEmaitza(this.emaitza);
    json42.setHitza(this.Hitza);
    json42.setSaiakerak(this.saiakerak);
    json42.setEpemugaData(this.epemugaData);
    json42.setSorreraData(this.sorreraData);
    json42.setJolasData(this.jolasData);

    return json42;
    
}
}