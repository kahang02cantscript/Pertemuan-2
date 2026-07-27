package motor;
public class Main {
     public static void main(String[] args){
        SepedaMotor motor = new SepedaMotor();
        motor.setMerk("Yamaha");
        System.out.println("Motor ini bermerk " + motor.getMerk());
        System.out.println("Motor ini berharga " + motor.harga(1100000000));
    }
}
