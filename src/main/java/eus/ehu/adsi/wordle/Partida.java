package eus.ehu.adsi.wordle;

public class Partida{
    // ATRIBUTUAK
    private static int kont = 0;
    private int idPartida;
    private String hitza;
    private int saiakeraKop;
    private int denbora;
    private int hitzLuzera;
    private int saiakeraMax;
    private int denboraMuga;
    private boolean asmatuta;

    // KONSTRUKTOREA
    public Partida(String pHitza, int phitzLuzera, int pSaiakeraMax, int pDenboraMuga) {
        this.idPartida = kont++;
        this.hitza = pHitza;
        this.hitzLuzera = phitzLuzera;
        this.saiakeraMax = pSaiakeraMax;
        this.denboraMuga = pDenboraMuga;
        this.saiakeraKop = 0;
        this.denbora = 0;
        this.asmatuta = false;
    }

}