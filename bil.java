public class bil {
    public static void main(String[] args) {
        // Membuat objek dari class Mobil
        motor motor1 = new motor();

        // Mengisi properti
        motor1.warna = "Merah";
        motor1.tipe = "HONDA";

        // Memanggil method
        motor1.nyalakanMesin();
        motor1.klakson();
        motor1.matikanMesin();
    }

}