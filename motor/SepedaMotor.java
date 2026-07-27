package motor;
public class SepedaMotor {
    private String merk;
    private long harga;

    public void setMerk(String merkMotor) {
        merk = merkMotor;
    }

    public String getMerk() {
        return merk;
    }

    public void setHarga(int hargaMotor){
        harga = hargaMotor;
    }

    public long getHarga() {
        return harga;
    }
}