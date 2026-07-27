public class SepedaMotor {
    private String merk;
    private long harga;

    public void setMerk(String merkMotor) {
        merk = merkMotor;
    }

    public String getMerk() {
        return merk;
    }

    public long Harga(long hargaMotor) {
        return harga = hargaMotor;
    }
}
public class Main{
    public static void main(String[] args){
        SepedaMotor motor = new SepedaMotor();
        motor.setMerk("Yamaha");
        System.out.println("Motor ini bermerk " + motor.getMerk());
        System.out.println("Motor ini berharga " + motor.Harga(1100000000));
    }}