/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bragantialessandro_FIFile;

/**
 *
 * @author braganti.alessandro
 */
public class BragantiAlessandro_FIFile {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Thread threadServer = new Thread(new Runnable() {
            public void run() {
                new Server();
            }
        });
        threadServer.start();

        try {
            Thread.sleep(500);
        } catch (Exception e) {
        }

        FormCampionato finestra = new FormCampionato();
        finestra.setLocationRelativeTo(null);
        finestra.setVisible(true);
    }
}