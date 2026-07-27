public class Enkapsulasi {
    private int alas, tinggi;
    private double luas;

    public void setAlas(int alas) {
        this.alas = alas;
    }

    public int getAlas() {
        return alas;
    }

    public void setTinggi(int tinggi){
        this.tinggi = tinggi;
    }

    public int getTinggi() {
        return tinggi;
    }

    public double hitungLuas() {
        luas = 0.5 * alas * tinggi;
        return luas;
    }

}
