public class ErabiltzaileKudeatzailea{
    
private static ErabiltzaileKudeatzailea nireErabiltzaileKudeatzailea = null;
private ArrayList<Erabiltzaile> erabiltzaileZerrenda;

    private ErabiltzaileKudeatzailea() {
        erabiltzaileZerrenda = new ArrayList<Erabiltzaile>();
    }

    public static ErabiltzaileKudeatzailea getErabiltzaileKudeatzailea() {
        if (nireErabiltzaileKudeatzailea == null) {
            nireErabiltzaileKudeatzailea = new ErabiltzaileKudeatzailea();
        }
        return nireErabiltzaileKudeatzailea;
    }

    public void erabiltzaileBerriaGehitu(Erabiltzaile pErabiltzaile) {
        erabiltzaileZerrenda.add(pErabiltzaile);
    }

    public Erabiltzaile erabiltzaileaAurkitu(int erabiltzaileId) {
       /*  for (Erabiltzaile erabiltzaile : erabiltzaileZerrenda) {
            if (erabiltzaile.getId() == erabiltzaileId) {
                return erabiltzaile;
            }
        }
        return null;*/
    }

    public void identifikatu(String erabiltzaileIzena, String pasahitza) {
        
    
    }

    public void berreskuratuPasahitza(String erabiltzaileIzena, String erantzuna, String pasahitzaBerria, String pasahitzaBerriaErrepikatu) {
        
    }

    public boolean konprobatu(JSON11 json){

    }
    
    public int izenaEgiaztatu(String erabiltzaileIzena) {
        
    }

    public String getErabiltzaileIzena(int erabiltzaileId) {
        
        
    }

    public void gehituErronka(Erabiltzailea erabiltzaile, JSON42 erronkaBerriaInfo) {
        
    }

    public JSON41 getErronkenHistoriala(Erabiltzailea erabiltzailea) {
        
    }

    public boolean desaktibatuErabiltzailea(String erabiltzailea) {
        
    }
    
    public void kudeatuErabiltzailearenIntsigniak(Erabiltzailea pErabiltzailea, String insigniarenIzena) {

    }

    public boolean egiaztatuEgunekoHitzaJokatuta(int erabiltzaileId, Date gaurkoData) {
        
    }

    public JSON31[] lortuEgunekoHitzenErregistroa(int erabiltzaileId) {
        
    }

    
    public JSON41 erronkaEzJolastuakAtera(Erabiltzailea erabiltzailea){}

    public JSON51 estatistikaGlobalakLortu(String irizpidea){

        


    }
    public JSON52 estatistikaPertsonalakLortu(String erabiltzaileIzena){

    }

    public JSON63 kudeatuErabitlzailearenIntsigniak(Erabiltzailea erabiltzailea, JSON JSON62){}
    public JSON63 getErabiltzailearenIntsigniak(Erabiltzailea erabiltzailea){}
























}













