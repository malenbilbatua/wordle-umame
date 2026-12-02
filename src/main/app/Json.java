class Json {
    private int erabId;
    private int partidaId;
}

class Json11 {
    private String erabiltzaileIzena;
    private String emaila;
    private String galderaPertsonala;
    private String erantzuna;
    private Date jaioData;
    private String pasahitza;
    private String pasahitzaKonfirmaketa;
}

class Json12 {
    private String erabiltzaileIzena;
    private String emaila;
    private String galderaPertsonala;
    private String erantzuna;
    private Date jaioData;
    private String pasahitza;
}

class Json21{
    private int luzeraMax;
    private int saiakeraKop;
    private int denboraMuga;
}

class Json31{
    private Date data;
    private String hitza;
    private boolean asmatuta;
    private int saiakerak;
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
}

class Json42 {
    private int erabId;
    private String sortzailea;
    private String jasotzailea;
    private String emaitza;
    private String hitza;
    private String saiakerak;
    private Date sorreraData;
    private Date epemugaData;
}

class Json51 {
    private String irizpidea;
    private List<Json511> sailkapena;
}

class Json511 {
    private String erabiltzaileIzena;
    private int kopurua;
}

class Json52 {
    private String erabiltzaileIzena;
    private List<Json521> irizpidea;
}

class Json521 {
    private String erabiltzaileIzena;
    private int bolada;
    private int winrate;
    private int saiakerak;
}

class Json61 {
    private int idPartida;
    private int saiakeraKop;
    private int denbora;
    private boolean asmatuta;
}

class Json63  {
    private List<Json631> zerrenda;
}

class Json631 {
    private String izenburua;
    private Image irudia;
    private String deskribapena;
    private Date data;
}

class Json64 {
    private String izenburua;
    private Image irudia;
    private String deskribapena;
    private Date data;
}