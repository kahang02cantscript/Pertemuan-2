public class LuasBangunan {
    static int Luas(int panjang, int lebar){
        return panjang * lebar;
    }
    public static void main(String[] args){
        int panjang = 10;
        int lebar = 5;
        int luas = Luas(panjang, lebar);
        System.out.println("Luas bangunan: " + luas);
    }
}
