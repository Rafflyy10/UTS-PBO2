package pertanian;

import java.math.BigDecimal;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormHasilPanen extends javax.swing.JFrame {

    private DefaultTableModel model;

    public FormHasilPanen() {
        initComponents();
        setLocationRelativeTo(null);
        initTable();
        loadComboLahan();
        loadComboTanaman();
        txtTanggal.setText("2026-12-03");
        loadData("");
    }

    private void initTable() {
        String[] columns = {"ID Panen", "Lahan", "Tanaman", "Tanggal", "Jumlah", "Satuan", "Kualitas", "Keterangan"};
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
            JOptionPane.showMessageDialog(this, "Gagal memuat lahan: " + ex.getMessage());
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
            JOptionPane.showMessageDialog(this, "Gagal memuat tanaman: " + ex.getMessage());
        }
    }

    private int getSelectedId(JComboBox<String> combo) {
        return Integer.parseInt(combo.getSelectedItem().toString().split(" - ")[0]);
    }

    private boolean validasiInput() {
        if (cmbLahan.getSelectedItem() == null || cmbTanaman.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Pastikan data Lahan dan Tanaman sudah ada.");
            return false;
        }
        if (txtTanggal.getText().trim().isEmpty() || txtJumlah.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal panen dan jumlah panen wajib diisi.");
            return false;
        }
        try {
            java.sql.Date.valueOf(txtTanggal.getText().trim());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus YYYY-MM-DD.");
            return false;
        }
        try {
            if (Double.parseDouble(txtJumlah.getText().trim()) <= 0) {
                JOptionPane.showMessageDialog(this, "Jumlah panen harus lebih dari 0.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Jumlah panen harus berupa angka.");
            return false;
        }
        return true;
    }

    private void loadData(String keyword) {
        model.setRowCount(0);
        String sql = "SELECT hp.id_hasil_panen, CONCAT(l.id_lahan, ' - ', l.nama_lahan) AS lahan_info, "
                   + "CONCAT(t.id_tanaman, ' - ', t.nama_tanaman) AS tanaman_info, "
                   + "hp.tanggal_panen, hp.jumlah_panen, hp.satuan, hp.kualitas, hp.keterangan "
                   + "FROM hasil_panen hp "
                   + "JOIN lahan l ON hp.id_lahan = l.id_lahan "
                   + "JOIN tanaman t ON hp.id_tanaman = t.id_tanaman "
                   + "WHERE t.nama_tanaman LIKE ? OR l.nama_lahan LIKE ? OR hp.kualitas LIKE ? "
                   + "ORDER BY hp.id_hasil_panen ASC";
        try (Connection conn = Koneksi.configDB(); PreparedStatement pst = conn.prepareStatement(sql)) {
            String key = "%" + keyword + "%";
            for (int i = 1; i <= 3; i++) pst.setString(i, key);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("id_hasil_panen"),
                        rs.getString("lahan_info"),
                        rs.getString("tanaman_info"),
                        rs.getDate("tanggal_panen"),
                        rs.getBigDecimal("jumlah_panen"),
                        rs.getString("satuan"),
                        rs.getString("kualitas"),
                        rs.getString("keterangan")
                    });
                }
            }
            lblTotal.setText("Total Data Panen: " + model.getRowCount());
            lblStatus.setText("Status: Terhubung ke database pertanian_2410010443");
        } catch (SQLException ex) {
            lblStatus.setText("Status: Error (" + ex.getMessage() + ")");
            JOptionPane.showMessageDialog(this, "Gagal memuat hasil panen: " + ex.getMessage());
        }
    }

    private void clearForm() {
        txtId.setText("");
        if (cmbLahan.getItemCount() > 0) cmbLahan.setSelectedIndex(0);
        if (cmbTanaman.getItemCount() > 0) cmbTanaman.setSelectedIndex(0);
        txtTanggal.setText("2026-12-03");
        txtJumlah.setText("");
        cmbSatuan.setSelectedIndex(0);
        cmbKualitas.setSelectedIndex(0);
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
        txtTanggal = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtJumlah = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbSatuan = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        cmbKualitas = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        scroll_txtKeterangan = new javax.swing.JScrollPane();
        txtKeterangan = new javax.swing.JTextArea();
        jLabel9 = new javax.swing.JLabel();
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
        setTitle("Form Hasil Panen - Sistem Informasi Pertanian");

        panelHeader.setBackground(new java.awt.Color(232, 244, 233));

        lblTitle.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(42, 91, 58));
        lblTitle.setText("FORM HASIL PANEN PERTANIAN");

        lblSubtitle.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(65, 95, 72));
        lblSubtitle.setText("Sistem Informasi Pertanian - Pencatatan Hasil Panen Kelompok Tani");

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

        panelForm.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Input Data Hasil Panen", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("SansSerif", 1, 12))); // NOI18N

        jLabel1.setText("ID Hasil Panen");
        txtId.setEditable(false);
        txtId.setBackground(new java.awt.Color(235, 237, 235));
        jLabel2.setText("Lahan");
        cmbLahan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        jLabel3.setText("Tanaman");
        cmbTanaman.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));
        jLabel4.setText("Tanggal (YYYY-MM-DD)");
        jLabel5.setText("Jumlah Panen");
        jLabel6.setText("Satuan");
        cmbSatuan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "kg", "ton", "kwintal", "karung", "ikat" }));
        jLabel7.setText("Kualitas");
        cmbKualitas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Grade A (Sangat Baik)", "Grade B (Baik)", "Grade C (Standar)" }));
        jLabel8.setText("Keterangan");
        txtKeterangan.setColumns(20);
        txtKeterangan.setRows(3);
        scroll_txtKeterangan.setViewportView(txtKeterangan);
        jLabel9.setText("Cari Data Panen:");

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
                            .addComponent(jLabel8)
                        )
                        .addGap(20, 20, 20)
                        .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtId)
                            .addComponent(cmbLahan, 0, 220, Short.MAX_VALUE)
                            .addComponent(cmbTanaman, 0, 220, Short.MAX_VALUE)
                            .addComponent(txtTanggal)
                            .addComponent(txtJumlah)
                            .addComponent(cmbSatuan, 0, 220, Short.MAX_VALUE)
                            .addComponent(cmbKualitas, 0, 220, Short.MAX_VALUE)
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
                    .addComponent(txtTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(cmbSatuan, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(cmbKualitas, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(scroll_txtKeterangan, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );

        panelTable.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Daftar Hasil Panen", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("SansSerif", 1, 12))); // NOI18N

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
            new String [] {"ID Panen", "Lahan", "Tanaman", "Tanggal", "Jumlah", "Satuan", "Kualitas", "Keterangan"}
        ));
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);

        lblTotal.setText("Total Data Panen: 0");

        javax.swing.GroupLayout panelTableLayout = new javax.swing.GroupLayout(panelTable);
        panelTable.setLayout(panelTableLayout);
        panelTableLayout.setHorizontalGroup(
            panelTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTableLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelTableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
                    .addGroup(panelTableLayout.createSequentialGroup()
                        .addComponent(jLabel9)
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
                    .addComponent(jLabel9)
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
        String sql = "INSERT INTO hasil_panen (id_lahan, id_tanaman, tanggal_panen, jumlah_panen, satuan, kualitas, keterangan) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Koneksi.configDB(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, getSelectedId(cmbLahan));
            pst.setInt(2, getSelectedId(cmbTanaman));
            pst.setDate(3, java.sql.Date.valueOf(txtTanggal.getText().trim()));
            pst.setBigDecimal(4, new BigDecimal(txtJumlah.getText().trim()));
            pst.setString(5, String.valueOf(cmbSatuan.getSelectedItem()));
            pst.setString(6, String.valueOf(cmbKualitas.getSelectedItem()));
            pst.setString(7, txtKeterangan.getText().trim());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data hasil panen berhasil disimpan.");
            loadData(txtCari.getText().trim());
            clearForm();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan hasil panen: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data panen pada tabel terlebih dahulu.");
            return;
        }
        if (!validasiInput()) return;
        String sql = "UPDATE hasil_panen SET id_lahan=?, id_tanaman=?, tanggal_panen=?, jumlah_panen=?, satuan=?, kualitas=?, keterangan=? WHERE id_hasil_panen=?";
        try (Connection conn = Koneksi.configDB(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, getSelectedId(cmbLahan));
            pst.setInt(2, getSelectedId(cmbTanaman));
            pst.setDate(3, java.sql.Date.valueOf(txtTanggal.getText().trim()));
            pst.setBigDecimal(4, new BigDecimal(txtJumlah.getText().trim()));
            pst.setString(5, String.valueOf(cmbSatuan.getSelectedItem()));
            pst.setString(6, String.valueOf(cmbKualitas.getSelectedItem()));
            pst.setString(7, txtKeterangan.getText().trim());
            pst.setInt(8, Integer.parseInt(txtId.getText().trim()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data hasil panen berhasil diubah.");
            loadData(txtCari.getText().trim());
            clearForm();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah hasil panen: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data panen pada tabel terlebih dahulu.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data panen ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        String sql = "DELETE FROM hasil_panen WHERE id_hasil_panen=?";
        try (Connection conn = Koneksi.configDB(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, Integer.parseInt(txtId.getText().trim()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data hasil panen berhasil dihapus.");
            loadData(txtCari.getText().trim());
            clearForm();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data (mungkin sudah dipakai di distribusi): " + ex.getMessage());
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
            txtTanggal.setText(String.valueOf(model.getValueAt(r, 3)));
            txtJumlah.setText(String.valueOf(model.getValueAt(r, 4)));
            cmbSatuan.setSelectedItem(String.valueOf(model.getValueAt(r, 5)));
            cmbKualitas.setSelectedItem(String.valueOf(model.getValueAt(r, 6)));
            txtKeterangan.setText(model.getValueAt(r, 7) != null ? String.valueOf(model.getValueAt(r, 7)) : "");
        }
    }//GEN-LAST:event_tableMouseClicked

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormHasilPanen().setVisible(true));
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
    private javax.swing.JTextField txtTanggal;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JComboBox<String> cmbSatuan;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JComboBox<String> cmbKualitas;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane scroll_txtKeterangan;
    private javax.swing.JTextArea txtKeterangan;
    private javax.swing.JLabel jLabel9;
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
