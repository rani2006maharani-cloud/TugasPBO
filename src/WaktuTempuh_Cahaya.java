public class WaktuTempuh_Cahaya {
    public static void main(String[] args) {
        double jarakBulan = 384400;         
        double jarakMatahari = 152100000;   
        double kecepatanCahaya = 300000;    

        double waktuKeBulan = jarakBulan / kecepatanCahaya;
        double waktuKeMatahari = jarakMatahari / kecepatanCahaya;

        System.out.println("Waktu tempuh cahaya ke Bulan: " + waktuKeBulan + " detik");
        System.out.println("Waktu tempuh cahaya ke Matahari: " + waktuKeMatahari + " detik");
        
    }
}
