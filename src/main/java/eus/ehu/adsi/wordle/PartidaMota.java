package eus.ehu.adsi.wordle;

public class PartidaMota{
    private String mota;
    private int hitzLuzera;
    private int saiakeraMax;
    private Integer denboraMuga;

    public PartidaMota(String mota, int hitzLuzera, int saiakeraMax, Integer denboraMuga) {
        this.mota = mota;
        this.hitzLuzera = hitzLuzera;
        this.saiakeraMax = saiakeraMax;
        this.denboraMuga = denboraMuga;
    }

    public String getMota() {
        return mota;
    }

    public int getHitzLuzera() {
        return hitzLuzera;
    }

    public int getSaiakeraMax() {
        return saiakeraMax;
    }

    public Integer getDenboraMuga() {
        return denboraMuga;
    }

}