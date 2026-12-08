public class Json { // JSON0 (el json que todos usaremos)
    private int erabId;
    private int partidaId;

    public Json() {}
        // Constructor vacío necesario para las librería

    public Json(int erabId, int partidaId) {
        this.erabId = erabId;
        this.partidaId = partidaId;
    }

    public int getErabId() { return erabId;}
    public void setErabId(int erabId) { this.erabId = erabId; }

    public int getPartidaId() { return partidaId;}
    public void setPartidaId(int partidaId) { this.partidaId = partidaId; }
}

public class Json11 {
    private String erabiltzaileIzena;
    private String emaila;
    private String galderaPertsonala;
    private String erantzuna;
    private Date jaioData;
    private String pasahitza;
    private String pasahitzaKonfirmaketa;

    public Json11() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json11(String erabiltzaileIzena, String emaila, String galderaPertsonala, String erantzuna, Date jaioData, String pasahitza, String pasahitzaKonfirmaketa) {
        this.erabiltzaileIzena = erabiltzaileIzena;
        this.emaila = emaila;
        this.galderaPertsonala = galderaPertsonala;
        this.erantzuna = erantzuna;
        this.jaioData = jaioData;
        this.pasahitza = pasahitza;
        this.pasahitzaKonfirmaketa = pasahitzaKonfirmaketa;
    }

    public String getErabiltzaileIzena() { return erabiltzaileIzena; }
    public void setErabiltzaileIzena(String erabiltzaileIzena) { this.erabiltzaileIzena = erabiltzaileIzena; }
   
    public String getEmaila() { return emaila; }
    public void setEmaila(String emaila) { this.emaila = emaila; }
    
    public String getGalderaPertsonala() { return galderaPertsonala; }
    public void setGalderaPertsonala(String galderaPertsonala) { this.galderaPertsonala = galderaPertsonala; }
    
    public String getErantzuna() { return erantzuna; }
    public void setErantzuna(String erantzuna) { this.erantzuna = erantzuna; }
    
    public Date getJaioData() { return jaioData; }
    public void setJaioData(Date jaioData) { this.jaioData = jaioData; }
   
    public String getPasahitza() { return pasahitza; }
    public void setPasahitza(String pasahitza) { this.pasahitza = pasahitza; }
   
    public String getPasahitzaKonfirmaketa() { return pasahitzaKonfirmaketa; }
    public void setPasahitzaKonfirmaketa(String pasahitzaKonfirmaketa) {
        this.pasahitzaKonfirmaketa = pasahitzaKonfirmaketa;
    }
}

public class Json12 {
    private String erabiltzaileIzena;
    private String emaila;
    private String galderaPertsonala;
    private String erantzuna;
    private Date jaioData;
    private String pasahitza;

    public Json12() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json12(String erabiltzaileIzena, String emaila, String galderaPertsonala, String erantzuna, Date jaioData, String pasahitza) {
        this.erabiltzaileIzena = erabiltzaileIzena;
        this.emaila = emaila;
        this.galderaPertsonala = galderaPertsonala;
        this.erantzuna = erantzuna;
        this.jaioData = jaioData;
        this.pasahitza = pasahitza;
    }

    public String getErabiltzaileIzena() { return erabiltzaileIzena; }
    public void setErabiltzaileIzena(String erabiltzaileIzena) { this.erabiltzaileIzena = erabiltzaileIzena; }
   
    public String getEmaila() { return emaila; }
    public void setEmaila(String emaila) { this.emaila = emaila; }
   
    public String getGalderaPertsonala() { return galderaPertsonala; }
    public void setGalderaPertsonala(String galderaPertsonala) { this.galderaPertsonala = galderaPertsonala; }
   
    public String getErantzuna() { return erantzuna; }
    public void setErantzuna(String erantzuna) { this.erantzuna = erantzuna; }
   
    public Date getJaioData() { return jaioData; }
    public void setJaioData(Date jaioData) { this.jaioData = jaioData; }
    
    public String getPasahitza() { return pasahitza; }
    public void setPasahitza(String pasahitza) { this.pasahitza = pasahitza; }
}

public class Json21 {
    private int luzeraMax;
    private int saiakeraKop;
    private int denboraMuga;

    // 1. Constructor vacío (Necesario para las librerías JSON)
    public Json21() {}

    // 2. Constructor con parámetros (Para crearlo fácil en tu código)
    public Json21(int luzeraMax, int saiakeraKop, int denboraMuga) {
        this.luzeraMax = luzeraMax;
        this.saiakeraKop = saiakeraKop;
        this.denboraMuga = denboraMuga;
    }

    // 3. Getters y Setters
    public int getLuzeraMax() { return luzeraMax; }
    public void setLuzeraMax(int luzeraMax) { this.luzeraMax = luzeraMax; }

    public int getSaiakeraKop() { return saiakeraKop; }
    public void setSaiakeraKop(int saiakeraKop) { this.saiakeraKop = saiakeraKop; }

    public int getDenboraMuga() { return denboraMuga; }
    public void setDenboraMuga(int denboraMuga) { this.denboraMuga = denboraMuga; }

    // 4. toString() (Para ver el contenido fácilmente en consola)
    @Override
    public String toString() {
        return "Json21{" +
                "luzeraMax=" + luzeraMax +
                ", saiakeraKop=" + saiakeraKop +
                ", denboraMuga=" + denboraMuga +
                '}';
    }
}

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

class Json41 {
    private int erabId;
    private String izena;
    private String erabiltzaileIzena;
    private String pasahitza;
    private String pasahitzaGaldera;
    private String pasahitzaErantzuna;
    private boolean administratzailea;
    private boolean aktibatua;
    private String emaila;
    private Date jaioData;

    public json41() {
        // Constructor vacío necesario para las librerías JSON
    }

    public json41(int erabId, String izena, String erabiltzaileIzena, String pasahitza, String pasahitzaGaldera, String pasahitzaErantzuna, boolean administratzailea, boolean aktibatua, String emaila, Date jaioData) {
        this.erabId = erabId;
        this.izena = izena;
        this.erabiltzaileIzena = erabiltzaileIzena;
        this.pasahitza = pasahitza;
        this.pasahitzaGaldera = pasahitzaGaldera;
        this.pasahitzaErantzuna = pasahitzaErantzuna;
        this.administratzailea = administratzailea;
        this.aktibatua = aktibatua;
        this.emaila = emaila;
        this.jaioData = jaioData;
    }

    public int getErabId() { return erabId; }
    public void setErabId(int erabId) { this.erabId = erabId; }

    public String getIzena() { return izena; }
    public void setIzena(String izena) { this.izena = izena}

    public String getErabiltzaileIzena() { return erabiltzaileIzena; }
    public void setErabiltzaileIzena(String erabiltzaileIzena) { this.erabiltzaileIzena = erabiltzaileIzena; }
    public String getPasahitza() { return pasahitza; }
    public void setPasahitza(String pasahitza) { this.pasahitza = pasahitza; }  

    public String getPasahitzaGaldera() { return pasahitzaGaldera; }
    public void setPasahitzaGaldera(String pasahitzaGaldera) { this.pasahitzaGaldera = pasahitzaGaldera; }
   
    public String getPasahitzaErantzuna() { return pasahitzaErantzuna; }
    public void setPasahitzaErantzuna(String pasahitzaErantzuna) { this.pasahitzaErantzuna = pasahitzaErantzuna; }
  
    public boolean isAdministratzailea() { return administratzailea; }  
    public void setAdministratzailea(boolean administratzailea) { this.administratzailea = administratzailea; }
   
    public boolean isAktibatua() { return aktibatua; }
    public void setAktibatua(boolean aktibatua) { this.aktibatua = aktibatua; }
   
    public String getEmaila() { return emaila; }
    public void setEmaila(String emaila) { this.emaila = emaila; }
    
    public Date getJaioData() { return jaioData; }
    public void setJaioData(Date jaioData) { this.jaioData = jaioData; }

}

public class Json42 {
    private int erabId;
    private String sortzailea;
    private String jasotzailea;
    private String emaitza;
    private String hitza;
    private String saiakerak;
    private Date sorreraData;
    private Date epemugaData;

    public Json42() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json42(int erabId, String sortzailea, String jasotzailea, String emaitza, String hitza, String saiakerak, Date sorreraData, Date epemugaData) {
        this.erabId = erabId;
        this.sortzailea = sortzailea;
        this.jasotzailea = jasotzailea;
        this.emaitza = emaitza;
        this.hitza = hitza;
        this.saiakerak = saiakerak;
        this.sorreraData = sorreraData;
        this.epemugaData = epemugaData;
    }

    public int getErabId() { return erabId; }
    public void setErabId(int erabId) { this.erabId = erabId; }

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

    public Date getEpemugaData() { return epemugaData; }
    public void setEpemugaData(Date epemugaData) { this.epemugaData = epemugaData; }
}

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

public class Json61 {
    private int idPartida;
    private int saiakeraKop;
    private int denbora;
    private boolean asmatuta;

    public Json61() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json61(int idPartida, int saiakeraKop, int denbora, boolean asmatuta) {
        this.idPartida = idPartida;
        this.saiakeraKop = saiakeraKop;
        this.denbora = denbora;
        this.asmatuta = asmatuta;
    }

    public int getIdPartida() { return idPartida; }
    public void setIdPartida(int idPartida) { this.idPartida = idPartida; }
    
    public int getSaiakeraKop() { return saiakeraKop; }
    public void setSaiakeraKop(int saiakeraKop) { this.saiakeraKop = saiakeraKop; }
   
    public int getDenbora() { return denbora; }
    public void setDenbora(int denbora) { this.denbora = denbora; }
   
    public boolean isAsmatuta() { return asmatuta; }
    public void setAsmatuta(boolean asmatuta) { this.asmatuta = asmatuta; }
}

public class Json63  {
    private List<Json631> zerrenda;

    public Json63() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json63(List<Json631> zerrenda) {
        this.zerrenda = zerrenda;
    }

    public List<Json631> getZerrenda() { return zerrenda; }
    public void setZerrenda(List<Json631> zerrenda) { this.zerrenda = zerrenda; }
}

public class Json631 {
    private String izenburua;
    private Image irudia;
    private String deskribapena;
    private Date data;

    public Json631() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json631(String izenburua, Image irudia, String deskribapena, Date data) {
        this.izenburua = izenburua;
        this.irudia = irudia;
        this.deskribapena = deskribapena;
        this.data = data;
    }

    public String getIzenburua() { return izenburua; }
    public void setIzenburua(String izenburua) { this.izenburua = izenburua; }
   
    public Image getIrudia() { return irudia; }
    public void setIrudia(Image irudia) { this.irudia = irudia; }
   
    public String getDeskribapena() { return deskribapena; }
    public void setDeskribapena(String deskribapena) { this.deskribapena = deskribapena; }
   
    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

}

public class Json64 {
    private String izenburua;
    private Image irudia;
    private String deskribapena;
    private Date data;

    public Json64() {
        // Constructor vacío necesario para las librerías JSON
    }

    public Json64(String izenburua, Image irudia, String deskribapena, Date data) {
        this.izenburua = izenburua;
        this.irudia = irudia;
        this.deskribapena = deskribapena;
        this.data = data;
    }

    public String getIzenburua() { return izenburua; }
    public void setIzenburua(String izenburua) { this.izenburua = izenburua; }
   
    public Image getIrudia() { return irudia; }
    public void setIrudia(Image irudia) { this.irudia = irudia; }
   
    public String getDeskribapena() { return deskribapena; }
    public void setDeskribapena(String deskribapena) { this.deskribapena = deskribapena; }
   
    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }
}