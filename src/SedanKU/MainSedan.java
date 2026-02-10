package SedanKU;

class Kendaraan {
    public void jenisKendaraan(){
        System.out.println("Jenis Kendaraan : Mobil ");
    }
}

class Sedan extends Kendaraan {
    public void merek_sedan(){
        System.out.println("Merek : Sedan Family");
    }
    public void kecepatan_sedan(){
        System.out.println("Kecepatan max : 120KM/Jam");
    }
}

class Sport extends Kendaraan {
    public void merek_sport(){
        System.out.println("Merek : Sedan Sport");
    }
    public void kecepatan_sport(){
        System.out.println("Kecepatan max : 200KM/Jam");
    }
}

class SedanKU3 extends Sedan {
    public void tampil(){
        jenisKendaraan();
        merek_sedan();
        kecepatan_sedan();
    }
}

class SedanKU2 extends Sport {
    public void tampil(){
        jenisKendaraan();
        merek_sport();
        kecepatan_sport();
    }
}

public class MainSedan {
    public static void main(String[] args) {
        SedanKU3 sedanMurah = new SedanKU3();
        SedanKU2 sedanSport = new SedanKU2();

        System.out.println("=== Sedan Murah ===");
        sedanMurah.tampil();

        System.out.println("\n=== Sedan Sport ===");
        sedanSport.tampil();
    }
}
