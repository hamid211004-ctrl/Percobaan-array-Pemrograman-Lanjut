/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coba.array;

/**
 *
 * @author ASUS
 */
public class percobaan2 {
    public static void main(String[] args) {
        String[][] data = {
            {"ABDUL", "\t085646668991", "Kediri"},
            {"KUSNO", "085646668992", "Trenggalek"},
            {"PONIRAN", "085646668999", "Bojonegoro"}};
        
        System.out.println("NAMA\t\tALAMAT\t\tTELEPON");
        
        for (int a = 0; a<data.length; a++){
            String nama = data[a][0];
            String alamat = data[a][2];
            String telepon = data[a][1];
            
            System.out.println(nama + "\t\t" + alamat + "\t" + telepon);
        }
    }
    
}