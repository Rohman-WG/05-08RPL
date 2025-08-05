import java.util.Scanner;

public class BelanjaBarangRohman {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.println("Masukkan Nama barang 1 : ");
       String namabarang1 = input.nextLine();
       System.out.println("Masukkan Harga Barang 1 : ");
       Double hargabarang1 = input.nextDouble();
       input.nextLine();
       System.out.println("Masukkan Nama Barang 2 : ");
       String namabarang2 = input.nextLine();
       System.out.println("Masukkan Harga barang 2 : ");
       Double hargabarang2 = input.nextDouble();

       System.out.println("===");
       System.out.println("Barang yang kamu beli adalah : "+namabarang1+" dan" +namabarang2+"dengan harga : "+hargabarang1+" dan" +hargabarang2+" Rupiah");

    }  
}
