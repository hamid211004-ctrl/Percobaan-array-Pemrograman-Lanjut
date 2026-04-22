/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coba.array;
import javax.swing.JOptionPane;
/**
 *
 * @author ASUS
 */
public class Percobaan1 {
    public static void main(String[] args) {
        int data[][] = {{4, 6, 4, 2, 8, 4, 2, 10}, {4, 6, 4, 2, 8, 4, 2, 10}};
        for (int a=0; a < data.length; a++){
            for (int b=0; b < data[a].length; b++){
                System.out.print(data[a][b]+" ");
            }
            System.out.println("\n");
         }
        int hasil = 0;
        int jumlahelemen = 0;
        
        for (int c=0; c<data.length; c++){
            for (int d=0; d<data[c].length; d++){
                int nilai = data[c][d];
                hasil = hasil + nilai;
                jumlahelemen++;
            }
            
        }
        double ratarata = (double)hasil / (double)jumlahelemen;
        System.out.println("\nHasil = "+ hasil);
        System.out.println("Jumlah Elemen = "+ jumlahelemen);
        System.out.println("Rata - Rata Array = "+ ratarata);
        
        //Jumlahkan elemen pada indeks ganjil sebelum perubahan
         int elemenganjillama = 0;
        
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[a].length; b++){
                if (b % 2 == 1){
                    elemenganjillama = elemenganjillama + data[a][b];
                }
            }
        }
        System.out.println("Jumlah elemen indeks ganjil sebelum perubahan : "+elemenganjillama);
        
        //Cari posisi dan ubah nilai menggunakan JOptionPane
        int Cari = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nilai yang dicari : "));
        
        boolean ditemukan = false;
        
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[a].length; b++){
                if (data[a][b] == Cari){
                    JOptionPane.showMessageDialog(null, "Ditemukan di baris : "+ a +", kolom : "+ b);
                    
                    int nilaibaru = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nilai Baru : "));
                    data[a][b] = nilaibaru;
                    
                    ditemukan = true;
                }
            }
        }
        if (!ditemukan){
            JOptionPane.showMessageDialog(null, "Nilai tidak ditemukan");
        }
        //Tampilkan array setelah dirubah
        System.out.println("\nArray setelah perubahan : ");
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[a].length; b++){
                System.out.print(data[a][b]+ " ");
            }
            System.out.println();
        }
        //Jumlahkan elemen pada indeks ganjil setelah perubahan
        int elemenganjilbaru = 0;
        
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[a].length; b++){
                if (b % 2 == 1){
                    elemenganjilbaru = elemenganjilbaru + data[a][b];
                }
            }
        }
        //Menentukan hasil, jumlah elemen, rata-rata, dan jumlah elemen indeks ganjil setelah perubahan
        int hasilbaru = 0;
        int jumlahelemenbaru = 0;
        
        for (int c=0; c<data.length; c++){
            for (int d=0; d<data[c].length; d++){
                int nilaibaru = data[c][d];
                hasilbaru = hasilbaru + nilaibaru;
                jumlahelemenbaru++;
            }
            
        }
        double rataratabaru = (double)hasilbaru / (double)jumlahelemenbaru;
        System.out.println("\nHasil baru = "+ hasilbaru);
        System.out.println("Jumlah Elemen baru = "+ jumlahelemenbaru);
        System.out.println("Rata - Rata Array baru = "+ rataratabaru);
        System.out.println("Jumlah elemen indeks ganjil setelah perubahan : "+elemenganjilbaru);
    }
     
}
        