/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugaspert10;

/**
 *
 * @author RAISSA
 */
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JRException;
public class Converter {
    public static void main(String[] args) {
        try {
            // Lokasi file JRXML
            String jrxmlPath = "src/tugaspert10/LembaranLaporan.jrxml";
            
            // Lokasi hasil file JASPER
            String jasperPath = "src/tugaspert10/LembaranLaporan.jasper";
            
            // Compile JRXML ke JASPER
            JasperCompileManager.compileReportToFile(jrxmlPath, jasperPath);
            
            System.out.println("Konversi berhasil! File .jasper telah dibuat di: " + jasperPath);
            
        } catch (JRException e) {
            e.printStackTrace();
        }
    }
}
