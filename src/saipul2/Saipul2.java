/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package saipul2;

/**
 *
 * @author ThinkPad
 */
public class Saipul2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String data[][] = {
            {"ABDUL", "085646668991","Kediri"},
            {"KUSNO", "085646668992","Bojonegoro"},
            {"PONIRAN", "085646668999","Bojonegoro"}
        };
        System.out.printf("%-10s %-15s %-15s\n", "NAMA", "ALAMAT", "TELEPON");
        for (int i = 0; i < data.length; i++)
        {
            System.out.printf("%-10s %-15s %-15s\n",
                    data[i][0], // Nama
                    data[i][2], // Alamat
                    data[i][1] //Telepon
            );
        }       
    }
}
