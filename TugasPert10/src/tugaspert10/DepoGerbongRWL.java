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
import java.awt.event.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.view.JasperViewer;

    /**
     * Creates new form DepoGerbongRWL
     */
    
    public class DepoGerbongRWL extends javax.swing.JFrame {

    private DefaultTableModel model;

    public DepoGerbongRWL() {
        initComponents();
        model = (DefaultTableModel) jTable1.getModel();
        loadTableData();

        // Tombol Insert
        btnInsert.addActionListener(e -> {
            InsertPert10 insertDialog = new InsertPert10(this, true);
            insertDialog.setVisible(true);
            loadTableData(); // refresh table setelah insert
        });

        // Tombol Update
        btnUpdate.addActionListener(e -> {
            int selectedRow = jTable1.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Pilih baris dulu!");
                return;
            }
            String nomorArmada = model.getValueAt(selectedRow, 0).toString();
            UpdatePert10 updateDialog = new UpdatePert10(this, true, nomorArmada);
            updateDialog.setVisible(true);
            loadTableData(); // refresh table setelah update
        });

        // Tombol Delete
        btnDelete.addActionListener(e -> {
            int selectedRow = jTable1.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Pilih baris dulu!");
                return;
            }
            String nomorArmada = model.getValueAt(selectedRow, 0).toString();
            int confirm = JOptionPane.showConfirmDialog(this, "Hapus nomor armada " + nomorArmada + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                deleteData(nomorArmada);
                loadTableData();
            }
        });

        // Tombol Cetak (JasperReport)
        btnCetak.addActionListener(e -> cetakLaporan());
        btnUnggah.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                uploadCSV(fc.getSelectedFile().getAbsolutePath());
                loadTableData();
            }
        });
    }

    private void cetakLaporan() {
    try (Connection conn = getConnection()) {
        if (conn == null) return;

        // Path JRXML
        File jrxmlFile = new File("src" + File.separator + "tugaspert10" + File.separator + "LembaranLaporan.jrxml");
        if (!jrxmlFile.exists()) {
            JOptionPane.showMessageDialog(this, "File JRXML tidak ditemukan:\n" + jrxmlFile.getAbsolutePath());
            return;
        }

        System.out.println("Memuat JRXML dari: " + jrxmlFile.getAbsolutePath());

        JasperReport jasperReport = JasperCompileManager.compileReport(jrxmlFile.getAbsolutePath());

        Map<String, Object> params = new HashMap<>();
        params.put("TANGGAL_CETAK", new java.util.Date());
        params.put("REPORT_DIR", new File("src/tugaspert10/").getAbsolutePath() + File.separator);

        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, conn);
        JasperViewer.viewReport(jasperPrint, false);

    } catch (JRException | SQLException ex) {
        JOptionPane.showMessageDialog(this, "Kesalahan JasperReports: " + ex.getMessage());
        ex.printStackTrace();
    }
}




    
    // Koneksi database PostgreSQL
    private Connection getConnection() {
    try {
        Class.forName("org.postgresql.Driver"); // PostgreSQL driver
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/PBO_Pert10",
                "postgres",
                "ABCDE12345");
    } catch (ClassNotFoundException | SQLException ex) {
        JOptionPane.showMessageDialog(this, "Koneksi gagal: " + ex.getMessage());
        ex.printStackTrace();
        return null;
    }
}



    // Load data ke tabel
    private void loadTableData() {
    try (Connection conn = getConnection()) {
        if (conn == null) return;

        String sql = "SELECT * FROM armada_mutasi";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            model.setRowCount(0); // clear table

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("nomor_armada"),
                    rs.getString("jenis_gerbong"),
                    rs.getString("kapasitas_muat"),
                    rs.getDate("tanggal_md"),
                    rs.getDate("p24_akhir"),
                    rs.getDate("p24_lanjut")
                });
            }
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Kesalahan SQL: " + ex.getMessage());
        ex.printStackTrace();
    }
}



    // Hapus data
    private void deleteData(String nomorArmada) {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                PreparedStatement ps = conn.prepareStatement("DELETE FROM armada_mutasi WHERE nomor_armada=?");
                ps.setString(1, nomorArmada);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                } else {
                    JOptionPane.showMessageDialog(this, "Data gagal dihapus!");
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error SQL: " + ex.getMessage());
        }
    }

    // Upload CSV
    private void uploadCSV(String filePath) {
    try (Connection conn = getConnection()) {
        if (conn == null) return;

        String sql = "INSERT INTO armada_mutasi (nomor_armada, jenis_gerbong, kapasitas_muat, tanggal_md, p24_akhir, p24_lanjut) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            List<String> lines = Files.readAllLines(Paths.get(filePath));

            for (int i = 1; i < lines.size(); i++) { // skip header
                String line = lines.get(i).trim();
                if (line.isEmpty()) continue; // skip baris kosong

                String[] data = line.split(";");
                if (data.length < 6) {
                    System.out.println("Baris CSV invalid: " + line);
                    continue; // skip baris tidak lengkap
                }

                pst.setString(1, data[0]);
                pst.setString(2, data[1]);
                pst.setString(3, data[2]);

                // Konversi tanggal dd/MM/yyyy ke java.sql.Date
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
                pst.setDate(4, new java.sql.Date(sdf.parse(data[3]).getTime()));
                pst.setDate(5, new java.sql.Date(sdf.parse(data[4]).getTime()));
                pst.setDate(6, new java.sql.Date(sdf.parse(data[5]).getTime()));

                pst.addBatch();
            }

            pst.executeBatch();
            JOptionPane.showMessageDialog(this, "CSV berhasil diunggah!");
        }
    } catch (IOException | SQLException | java.text.ParseException ex) {
        JOptionPane.showMessageDialog(this, "Kesalahan: " + ex.getMessage());
        ex.printStackTrace();
    }
}



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnInsert = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        btnUnggah = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("DEPO GERBONG REWULU (RWL), DAERAH OPERASI VI YOGYAKARTA");

        jTable1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "no_armada", "jenis_gerbong", "kapasitas_muat", "tanggal_md", "p24_akhir", "p24_lanjut"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        btnInsert.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnInsert.setText("Insert");

        btnUpdate.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnUpdate.setText("Update");

        btnDelete.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnDelete.setText("Delete");

        btnCetak.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCetak.setText("Cetak");

        btnUnggah.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnUnggah.setText("Unggah");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnInsert, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnUnggah, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 346, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnInsert, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCetak, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUnggah, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new DepoGerbongRWL().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnInsert;
    private javax.swing.JButton btnUnggah;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
