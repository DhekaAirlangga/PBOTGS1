public class motor {
    String warna;
    String tipe;

    public void nyalakanMesin() {
        System.out.println("motor " + tipe + " warna " + warna + " menyalakan mesin.");
    }

    public void matikanMesin() {
        System.out.println("motor " + tipe + " warna " + warna + " mematikan mesin.");
    }

    public void klakson() {
        System.out.println("motor " + tipe + " warna " + warna + " membunyikan klakson: Beep! Beep!");
    }
}