public class OperasiMatematika {
    public static void tambah(int x, int y) {
	        int hasil = x + y;
	        System.out.println("Hasil penjumlahan: " + hasil);
	    }

	    public static void kurang(int x, int y) {
	        int hasil = x - y;
	        System.out.println("Hasil pengurangan: " + hasil);
	    }

	    public static void kali(int x, int y) {
	        int hasil = x * y;
	        System.out.println("Hasil perkalian: " + hasil);
	    }

	    public static void bagi(int x, int y) {
	            double hasil = (double) x / y;
	            System.out.println("Hasil pembagian: " + hasil);
	        } 
	    
	public static void main(String[] args) {
	 int x = 22;
	 int y = 33;
		 
             tambah(x, y);
	     kurang(x, y);
	     kali(x, y);
	     bagi(x, y);
	}
      
}
