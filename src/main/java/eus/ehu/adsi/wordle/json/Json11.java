package eus.ehu.adsi.wordle.json;

import java.util.Date;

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
