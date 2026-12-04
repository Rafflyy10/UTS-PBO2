package pertanian;

import java.math.BigDecimal;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormJadwalKegiatan extends javax.swing.JFrame {

    private DefaultTableModel model;

    public FormJadwalKegiatan() {
        initComponents();
        setLocationRelativeTo(null);
        initTable();
        loadComboLahan();
        loadComboTanaman();
        txtTanggal.setText("2026-12-03");
        loadData("");
    }

    private void initTable() {
        String[] columns = {"ID Jadwal", "Lahan", "Tanaman", "Nama Kegiatan", "Tanggal", "Status", "Keterangan"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table.setModel(model);
        table.setRowHeight(24);
    }

    private void loadComboLahan() {
        cmbLahan.removeAllItems();
        try (Connection conn = Koneksi.configDB();
             ResultSet rs = conn.createStatement().executeQuery("SELECT id_lahan, nama_lahan FROM lahan ORDER BY id_lahan ASC")) {
            while (rs.next()) {
                cmbLahan.addItem(rs.getInt("id_lahan") + " - " + rs.getString("nama_lahan"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat daftar lahan: " + ex.getMessage());
        }
    }

    private void loadComboTanaman() {
        cmbTanaman.removeAllItems();
        try (Connection conn = Koneksi.configDB();
             ResultSet rs = conn.createStatement().executeQuery("SELECT id_tanaman, nama_tanaman FROM tanaman ORDER BY id_tanaman ASC")) {
            while (rs.next()) {
                cmbTanaman.addItem(rs.getInt("id_tanaman") + " - " + rs.getString("nama_tanaman"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat daftar tanaman: " + ex.getMessage());
        }
    }

    private int getSelectedId(JComboBox<String> combo) {
        return Integer.parseInt(combo.getSelectedItem().toString().split(" - ")[0]);
    }

    private boolean validasiInput() {
        if (cmbLahan.getSelectedItem() == null || cmbTanaman.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Pastikan data Lahan dan Tanaman sudah terisi di database.");
            return false;
        }
        if (txtKegiatan.getText().trim().isEmpty() || txtTanggal.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kegiatan dan tanggal wajib diisi.");
            return false;
        }
        try {
            java.sql.Date.valueOf(txtTanggal.getText().trim());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus YYYY-MM-DD (contoh: 2026-12-03).");
            return false;
        }
        return true;
    }

    private void loadData(String keyword) {
        model.setRowCount(0);
        String sql = "SELECT j.id_jadwal, CONCAT(l.id_lahan, ' - ', l.nama_lahan) AS lahan_info, "
                   + "CONCAT(t.id_tanaman, ' - ', t.nama_tanaman) AS tanaman_info, "
                   + "j.nama_kegiatan, j.tanggal_kegiatan, j.status_kegiatan, j.keterangan "
                   + "FROM jadwal_kegiatan j "
                   + "JOIN lahan l ON j.id_lahan = l.id_lahan "
                   + "JOIN tanaman t ON j.id_tanaman = t.id_tanaman "
                   + "WHERE j.nama_kegiatan LIKE ? OR l.nama_lahan LIKE ? OR t.nama_tanaman LIKE ? "
                   + "ORDER BY j.id_jadwal ASC";
        try (Connection conn = Koneksi.configDB(); PreparedStatement pst = conn.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            for (int i = 1; i <= 3; i++) pst.setString(i, key);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("id_jadwal"),
                        rs.getString("lahan_info"),
                        rs.getString("tanaman_info"),
                        rs.getString("nama_kegiatan"),
                        rs.getDate("tanggal_kegiatan"),
                        rs.getString("status_kegiatan"),
                        rs.getString("keterangan")
                    });
                }
            }
            lblTotal.setText("Total Jadwal Kegiatan: " + model.getRowCount());
            lblStatus.setText("Status: Terhubung ke database pertanian_2410010443");
        } catch (SQLException ex) {
            lblStatus.setText("Status: Error (" + ex.getMessage() + ")");
            JOptionPane.showMessageDialog(this, "Gagal memuat jadwal: " + ex.getMessage());
        }
    }

    private void clearForm() {
        txtId.setText("");
        if (cmbLahan.getItemCount() > 0) cmbLahan.setSelectedIndex(0);
        if (cmbTanaman.getItemCount() > 0) cmbTanaman.setSelectedIndex(0);
        txtKegiatan.setText("");
        txtTanggal.setText("2026-12-03");
        cmbStatus.setSelectedIndex(0);
        txtKeterangan.setText("");
        table.clearSelection();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        panelForm = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cmbLahan = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cmbTanaman = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtKegiatan = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtTanggal = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        scroll_txtKeterangan = new javax.swing.JScrollPane();
        txtKeterangan = new javax.swing.JTextArea();
        jLabel8 = new javax.swing.JLabel();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        panelTable = new javax.swing.JPanel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Form Jadwal Kegiatan - Sistem Informasi Pertanian");

        panelHeader.setBackground(new java.awt.Color(232, 244, 233));

        lblTitle.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(42, 91, 58));
        lblTitle.setText("FORM JADWAL KEGIATAN PERTANIAN");

        lblSubtitle.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(65, 95, 72));
        lblSubtitle.setText("Sistem Informasi Pertanian - Kelompok Tani");

        javax.swing.GroupLayout panelHeaderLayout = new javax.swing.GroupLayout(panelHeader);
        panelHeader.setLayout(panelHeaderLayout);
        panelHeaderLayout.setHorizontalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(lblSubtitle))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelHeaderLayout.setVerticalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        panelForm.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Input Jadwal Kegiatan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("SansSerif", 1, 12))); // NOI18N

        jLabel1.setText("ID Jadwal");
        txtId.setEditable(false);
        txtId.setBackground(new java.awt.Color(235, 237, 235));
        jLabel2.setText("Lahan");
        cmbLahan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        jLabel3.setText("Tanaman");
        cmbTanaman.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        jLabel4.setText("Nama Kegiatan");
        jLabel5.setText("Tanggal (YYYY-MM-DD)");
        jLabel6.setText("Status Kegiatan");
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Direncanakan", "Berjalan", "Selesai", "Ditunda" }));
        jLabel7.setText("Keterangan");
        txtKeterangan.setColumns(20);
        txtKeterangan.setRows(3);
        scroll_txtKeterangan.setViewportView(txtKeterangan);
        jLabel8.setText("Cari Kegiatan:");

        btnSimpan.setBackground(new java.awt.Color(82, 171, 96));
        btnSimpan.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setBackground(new java.awt.Color(57, 137, 194));
        btnUbah.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btnUbah.setForeground(new java.awt.Color(255, 255, 255));
        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setBackground(new java.awt.Color(207, 77, 77));
        btnHapus.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btnHapus.setForeground(new java.awt.Color(255, 255, 255));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnReset.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelFormLayout = new javax.swing.GroupLayout(panelForm);
        panelForm.setLayout(panelFormLayout);
        panelFormLayout.setHorizontalGroup(
            panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFormLayout.createSequentialGroup()
                        .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFormLayout.createSequentialGroup()
                        .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                        )
                        .addGap(20, 20, 20)
                        .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtId)
                            .addComponent(cmbLahan, 0, 220, Short.MAX_VALUE)
                            .addComponent(cmbTanaman, 0, 220, Short.MAX_VALUE)
                            .addComponent(txtKegiatan)
                            .addComponent(txtTanggal)
                            .addComponent(cmbStatus, 0, 220, Short.MAX_VALUE)
                            .addComponent(scroll_txtKeterangan, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                        )))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        panelFormLayout.setVerticalGroup(
            panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbLahan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cmbTanaman, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtKegiatan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(scroll_txtKeterangan, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );

        panelTable.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Daftar Jadwal Kegiatan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("SansSerif", 1, 12))); // NOI18N

        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCariKeyReleased(evt);
            }
        });

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID Jadwal", "Lahan", "Tanaman", "Nama Kegiatan", "Tanggal", "Status", "Keterangan"}
        ));
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);

        lblTotal.setText("Total Jadwal Kegiatan: 0");

        javax.swing.GroupLayout panelTableLayout = new javax.swing.GroupLayout(panelTable);
        panelTable.setLayout(panelTableLayout);
        panelTableLayout.setHorizontalGroup(
            panelTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTableLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
                    .addGroup(panelTableLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtCari)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelTableLayout.createSequentialGroup()
                        .addComponent(lblTotal)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(12, 12, 12))
        );
        panelTableLayout.setVerticalGroup(
            panelTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTableLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(panelTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTotal)
                .addGap(12, 12, 12))
        );

        lblStatus.setText("Status: Siap");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblStatus)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panelForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(panelTable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelTable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblStatus)
                .addGap(12, 12, 12))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        if (!validasiInput()) return;
        String sql = "INSERT INTO jadwal_kegiatan (id_lahan, id_tanaman, nama_kegiatan, tanggal_kegiatan, status_kegiatan, keterangan) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Koneksi.configDB(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, getSelectedId(cmbLahan));
            pst.setInt(2, getSelectedId(cmbTanaman));
            pst.setString(3, txtKegiatan.getText().trim());
            pst.setDate(4, java.sql.Date.valueOf(txtTanggal.getText().trim()));
            pst.setString(5, String.valueOf(cmbStatus.getSelectedItem()));
            pst.setString(6, txtKeterangan.getText().trim());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Jadwal kegiatan berhasil disimpan.");
            loadData(txtCari.getText().trim());
            clearForm();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan jadwal: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data jadwal pada tabel terlebih dahulu.");
            return;
        }
        if (!validasiInput()) return;
        String sql = "UPDATE jadwal_kegiatan SET id_lahan=?, id_tanaman=?, nama_kegiatan=?, tanggal_kegiatan=?, status_kegiatan=?, keterangan=? WHERE id_jadwal=?";
        try (Connection conn = Koneksi.configDB(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, getSelectedId(cmbLahan));
            pst.setInt(2, getSelectedId(cmbTanaman));
            pst.setString(3, txtKegiatan.getText().trim());
            pst.setDate(4, java.sql.Date.valueOf(txtTanggal.getText().trim()));
            pst.setString(5, String.valueOf(cmbStatus.getSelectedItem()));
            pst.setString(6, txtKeterangan.getText().trim());
            pst.setInt(7, Integer.parseInt(txtId.getText().trim()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Jadwal kegiatan berhasil diubah.");
            loadData(txtCari.getText().trim());
            clearForm();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah jadwal: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data jadwal pada tabel terlebih dahulu.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus jadwal ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        String sql = "DELETE FROM jadwal_kegiatan WHERE id_jadwal=?";
        try (Connection conn = Koneksi.configDB(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, Integer.parseInt(txtId.getText().trim()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Jadwal kegiatan berhasil dihapus.");
            loadData(txtCari.getText().trim());
            clearForm();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus jadwal: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        clearForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        loadData(txtCari.getText().trim());
    }//GEN-LAST:event_btnCariActionPerformed

    private void txtCariKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCariKeyReleased
        loadData(txtCari.getText().trim());
    }//GEN-LAST:event_txtCariKeyReleased

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        int r = table.getSelectedRow();
        if (r >= 0) {
            txtId.setText(String.valueOf(model.getValueAt(r, 0)));
            cmbLahan.setSelectedItem(String.valueOf(model.getValueAt(r, 1)));
            cmbTanaman.setSelectedItem(String.valueOf(model.getValueAt(r, 2)));
            txtKegiatan.setText(String.valueOf(model.getValueAt(r, 3)));
            txtTanggal.setText(String.valueOf(model.getValueAt(r, 4)));
            cmbStatus.setSelectedItem(String.valueOf(model.getValueAt(r, 5)));
            txtKeterangan.setText(model.getValueAt(r, 6) != null ? String.valueOf(model.getValueAt(r, 6)) : "");
        }
    }//GEN-LAST:event_tableMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormJadwalKegiatan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JTextField txtId;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JComboBox<String> cmbLahan;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JComboBox<String> cmbTanaman;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField txtKegiatan;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField txtTanggal;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane scroll_txtKeterangan;
    private javax.swing.JTextArea txtKeterangan;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel panelForm;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JPanel panelTable;
    private javax.swing.JTable table;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}
