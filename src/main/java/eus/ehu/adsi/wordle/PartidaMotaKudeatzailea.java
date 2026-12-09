package eus.ehu.adsi.wordle;

import java.util.ArrayList;

import eus.ehu.adsi.wordle.json.Json21;

public class PartidaMotaKudeatzailea{
    private static PartidaMotaKudeatzailea nireEMAPartidaMotaKud  = null;
    
    private PartidaMotaKudeatzailea() {}

    private ArrayList<PartidaMota> partidaMotaZerrenda = new ArrayList<PartidaMota>();
    
    public static PartidaMotaKudeatzailea getEMAPartidaMotaKud() {
        if(nireEMAPartidaMotaKud == null) {
            nireEMAPartidaMotaKud = new PartidaMotaKudeatzailea();
        }
        return nireEMAPartidaMotaKud;
    }

    public Json21 konfigurazioaLortu(String aukeratua){
        /*PartidaMota partida = null;
        Json21 arauak  = null;
        for (PartidaMota partidaMota : partidaMotaZerrenda) {
            if (partidaMota.getMota().equals(aukeratua)) {
                partida = partidaMota;
            }
        }
        if (partida != null) {
            arauak = new Json21();
            arauak.luzeraMax = partida.getHitzLuzera();
            arauak.saiakeraKop = partida.getSaiakeraMax();
            arauak.denboraMuga = partida.getDenboraMuga();      
        }
        return arauak;*/
        // TODO
        return null;
    }
    
    public String hitzaLortu(int luzera){
        return new Dictionary().getRandomHitza(luzera);
    }
}