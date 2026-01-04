/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author ayy
 */

import java.io.File;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javax.swing.JOptionPane;

public class kalkulator1 extends javax.swing.JFrame {
    
    // Objek untuk membaca dan menyimpan informasi kalkulator dari file txt
    databaseinfokalkulator dbInfo = new databaseinfokalkulator();
    
    /**
    *Formatter untuk menampilkan angka dengan format Indonesia
    * saat ditulis awal langsung ada titiknya, contoh 7.000  7.000.000
    */
    private DecimalFormat formatter;

    String tanda = "";
    String angkaAwal = "";
    String sign = "";
    String angkaAkhir = "";
    boolean sedangInput = false;
    boolean hasilDitampilkan = false;

    
    /**
    * Constructor kalkulator1
    * Menginisialisasi komponen GUI, formatter angka,
    * serta memuat informasi kalkulator dari file teks
    */
    public kalkulator1() {
        initComponents();
        initFormatter();
        
        // Memuat data informasi kalkulator dari file txt
        File file = new File("infokalkulator.txt");
        dbInfo.loadData(file);
    }

    /**
    * Mengatur format angka menggunakan lokal Indonesia
    * (aturan penulisan angka yang berlaku di Indonesia)
    * titik sebagai pemisah ribuan dan koma sebagai desimal
    */
    private void initFormatter() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("id", "ID"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');

        formatter = new DecimalFormat("#,##0.########", symbols);
    }

    /**
    * Mengubah teks angka berformat Indonesia menjadi double
    * Contoh: "1.234,56" menjadi 1234.56
    */
    private double parseAngka(String teks) {
        if (teks == null || teks.isEmpty()) return 0;
        return Double.parseDouble(
            teks.replace(".", "").replace(",", ".")
        );
    }

    /**
    * Memformat input angka secara real-time saat user mengetik
    * tanpa mengganggu proses input (misalnya saat mengetik koma)
    */
    private void formatLiveInput() {
    String teks = layar.getText();

    if (teks == null || teks.equals("") || teks.equals("-")) return;

    // simpan tanda minus
    boolean negatif = teks.startsWith("-");
    if (negatif) teks = teks.substring(1);

    // pisah desimal
    String[] bagian = teks.split(",", -1);
    String integerPart = bagian[0].replace(".", "");

    // cegah error saat user baru ketik koma
    if (integerPart.equals("")) return;

    try {
        long angka = Long.parseLong(integerPart);
        String hasil = formatter.format(angka);

        if (bagian.length > 1) {
            hasil += "," + bagian[1];
        }

        if (negatif) hasil = "-" + hasil;

        layar.setText(hasil);
    } catch (NumberFormatException e) {
        
    }
    }

    /**
    * Menampilkan angka ke layar dan mengatur transisi
    * antara input angka, operasi, dan hasil perhitungan
    */
    public void tampilAngka(String angka) {

        if (hasilDitampilkan) {
            layar.setText("0");
            angkaAwal = "";
            hasilDitampilkan = false;
        }

        if (!tanda.equals("")) {
            angkaAwal = layar.getText();
            sign = tanda;
            layar.setText("");
        }

        String temp = layar.getText();
        if (temp.equals("0")) temp = "";

        layar.setText(temp + angka);
        formatLiveInput();
        tanda = "";
        sedangInput = true;
    }

    /**
    * Melakukan perhitungan berdasarkan operator yang dipilih
    * (tambah, kurang, kali, bagi) dan menampilkan hasil ke layar
    */
    public void hitung() {
        if (!angkaAwal.equals("")) {
            angkaAkhir = layar.getText();
            double hasil = 0;

            switch (sign) {
                case "tambah":
                    hasil = parseAngka(angkaAwal) + parseAngka(angkaAkhir);
                    break;
                case "kurang":
                    hasil = parseAngka(angkaAwal) - parseAngka(angkaAkhir);
                    break;
                case "kali":
                    hasil = parseAngka(angkaAwal) * parseAngka(angkaAkhir);
                    break;
                case "bagi":
                    double pembagi = parseAngka(angkaAkhir);
                    if (pembagi == 0) {
                        layar.setText("Cannot divide by zero");
                        angkaAwal = "";
                        sign = "";
                        return;
                    }
                    hasil = parseAngka(angkaAwal) / pembagi;
                    break;
            }

            angkaAwal = formatHasil(hasil);
            layar.setText(angkaAwal);
            hasilDitampilkan = true;
        }
    }

    /**
    * Memformat hasil perhitungan agar sesuai
    * dengan format angka Indonesia
    */
    private String formatHasil(double hasil) {
        return formatter.format(hasil);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        button_7 = new javax.swing.JButton();
        button_8 = new javax.swing.JButton();
        button_9 = new javax.swing.JButton();
        button_4 = new javax.swing.JButton();
        button_5 = new javax.swing.JButton();
        button_6 = new javax.swing.JButton();
        button_1 = new javax.swing.JButton();
        button_2 = new javax.swing.JButton();
        button_3 = new javax.swing.JButton();
        button_equals = new javax.swing.JButton();
        button_plus = new javax.swing.JButton();
        button_0 = new javax.swing.JButton();
        button_clear = new javax.swing.JButton();
        button_kali = new javax.swing.JButton();
        button_bagi = new javax.swing.JButton();
        button_kurang = new javax.swing.JButton();
        button_koma = new javax.swing.JButton();
        button_plusminus = new javax.swing.JButton();
        button_clearall = new javax.swing.JButton();
        button_persen = new javax.swing.JButton();
        layar = new javax.swing.JTextField();
        button_info = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        button_7.setText("7");
        button_7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_7ActionPerformed(evt);
            }
        });

        button_8.setText("8");
        button_8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_8ActionPerformed(evt);
            }
        });

        button_9.setText("9");
        button_9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_9ActionPerformed(evt);
            }
        });

        button_4.setText("4");
        button_4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_4ActionPerformed(evt);
            }
        });

        button_5.setText("5");
        button_5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_5ActionPerformed(evt);
            }
        });

        button_6.setText("6");
        button_6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_6ActionPerformed(evt);
            }
        });

        button_1.setText("1");
        button_1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_1ActionPerformed(evt);
            }
        });

        button_2.setText("2");
        button_2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_2ActionPerformed(evt);
            }
        });

        button_3.setText("3");
        button_3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_3ActionPerformed(evt);
            }
        });

        button_equals.setText("=");
        button_equals.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_equalsActionPerformed(evt);
            }
        });

        button_plus.setText("+");
        button_plus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_plusActionPerformed(evt);
            }
        });

        button_0.setText("0");
        button_0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_0ActionPerformed(evt);
            }
        });

        button_clear.setText("C");
        button_clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_clearActionPerformed(evt);
            }
        });

        button_kali.setText("x");
        button_kali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_kaliActionPerformed(evt);
            }
        });

        button_bagi.setText("/");
        button_bagi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_bagiActionPerformed(evt);
            }
        });

        button_kurang.setText("-");
        button_kurang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_kurangActionPerformed(evt);
            }
        });

        button_koma.setText(",");
        button_koma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_komaActionPerformed(evt);
            }
        });

        button_plusminus.setText("+/-");
        button_plusminus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_plusminusActionPerformed(evt);
            }
        });

        button_clearall.setText("CE");
        button_clearall.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_clearallActionPerformed(evt);
            }
        });

        button_persen.setText("%");
        button_persen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_persenActionPerformed(evt);
            }
        });

        layar.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        layar.setHorizontalAlignment(javax.swing.JTextField.RIGHT);

        button_info.setText("Info Kalkulator");
        button_info.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_infoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(button_info, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(layar)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(button_persen, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(button_clearall, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(button_7, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(button_8, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(button_clear, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(button_9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(button_1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(button_4, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(button_plusminus, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(button_5, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(button_2, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(button_0, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(button_6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 66, Short.MAX_VALUE)
                                            .addComponent(button_3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(button_koma, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(button_equals, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(button_kali, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(button_bagi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(button_kurang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(button_plus, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(layar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(button_clear, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button_bagi, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button_clearall, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button_persen, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(button_7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(button_8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(button_kali, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(button_9, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(button_4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(button_5, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8, 8, 8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(button_2, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(button_3, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(button_1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(button_6, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(button_kurang, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(button_plus, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(button_equals, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(button_koma, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(button_plusminus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(button_0, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(button_info, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void button_8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_8ActionPerformed
        tampilAngka("8");
    }//GEN-LAST:event_button_8ActionPerformed

    private void button_9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_9ActionPerformed
        tampilAngka("9");
    }//GEN-LAST:event_button_9ActionPerformed

    private void button_5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_5ActionPerformed
        tampilAngka("5");
    }//GEN-LAST:event_button_5ActionPerformed

    private void button_6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_6ActionPerformed
        tampilAngka("6");
    }//GEN-LAST:event_button_6ActionPerformed

    private void button_2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_2ActionPerformed
        tampilAngka("2");
    }//GEN-LAST:event_button_2ActionPerformed

    private void button_3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_3ActionPerformed
        tampilAngka("3");
    }//GEN-LAST:event_button_3ActionPerformed

    private void button_equalsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_equalsActionPerformed
        hitung();
        hasilDitampilkan = true;
        sedangInput = false;
    }//GEN-LAST:event_button_equalsActionPerformed

    private void button_0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_0ActionPerformed
        tampilAngka("0");
    }//GEN-LAST:event_button_0ActionPerformed

    private void button_1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_1ActionPerformed
        tampilAngka("1");
    }//GEN-LAST:event_button_1ActionPerformed

    private void button_4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_4ActionPerformed
        tampilAngka("4");
    }//GEN-LAST:event_button_4ActionPerformed

    private void button_7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_7ActionPerformed
        tampilAngka("7");
    }//GEN-LAST:event_button_7ActionPerformed

    /**
    * Menghapus satu karakter terakhir dari input.
    * 
    * Jika tombol C ditekan setelah hasil perhitungan,
    * maka layar akan direset ke nilai awal (0).
    */
    private void button_clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_clearActionPerformed
        String teks = layar.getText();
        // kalau baru selesai hitung, reset biasa
        if (hasilDitampilkan) {
            layar.setText("0");
            angkaAwal = "";
            sign = "";
            tanda = "";
            hasilDitampilkan = false;
            return;
        }
        // hapus 1 karakter terakhir
        if (teks.length() > 1) {
            layar.setText(teks.substring(0, teks.length() - 1));
            formatLiveInput();
        } else {
            layar.setText("0");
        }
    }//GEN-LAST:event_button_clearActionPerformed

    private void button_plusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_plusActionPerformed
        if (sedangInput) {
            hitung();
        }
        tanda = "tambah";
        sign = "tambah";
        hasilDitampilkan = false;
        sedangInput = false;
    }//GEN-LAST:event_button_plusActionPerformed

    private void button_kaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_kaliActionPerformed
        if (sedangInput) {
            hitung();
        }
        tanda = "kali";
        sign = "kali";
        hasilDitampilkan = false;
        sedangInput = false;
    }//GEN-LAST:event_button_kaliActionPerformed

    private void button_bagiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_bagiActionPerformed
        if (sedangInput) {
            hitung();
        }
        tanda = "bagi";
        sign = "bagi";
        hasilDitampilkan = false;
        sedangInput = false;
    }//GEN-LAST:event_button_bagiActionPerformed

    private void button_kurangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_kurangActionPerformed
        if (sedangInput) {
            hitung();
        }
        tanda = "kurang";
        sign = "kurang";
        hasilDitampilkan = false;
        sedangInput = false;
    }//GEN-LAST:event_button_kurangActionPerformed

    /**
    * Menambahkan tanda koma sebagai pemisah desimal
    * sesuai dengan format angka Indonesia.
    * 
    * Tombol ini hanya dapat digunakan satu kali
    * untuk setiap input angka.
    */
    private void button_komaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_komaActionPerformed
        String teks = layar.getText();
        // jika baru selesai hitung, mulai angka baru
        if (hasilDitampilkan) {
            layar.setText("0");
            hasilDitampilkan = false;
        }
        // cegah koma ganda
        if (!teks.contains(",")) {
            layar.setText(teks + ",");
            sedangInput = true;
        }
    }//GEN-LAST:event_button_komaActionPerformed

    /**
    * Mengubah tanda bilangan yang sedang ditampilkan
    * dari positif menjadi negatif atau sebaliknya.
    * 
    * Jika perubahan dilakukan setelah hasil perhitungan,
    * maka nilai tersebut dianggap sebagai nilai awal baru.
    */
    private void button_plusminusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_plusminusActionPerformed
        // Mengubah tanda bilangan (positif ↔ negatif)
        // Contoh: 123 → -123, atau -45 → 45
        String teks = layar.getText();
        if (teks.equals("0") || teks.equals("-0") || teks.equals("")) return;

        // Jika sudah negatif, hilangkan tanda minus
        // Jika masih positif, tambahkan tanda minus
        if (teks.startsWith("-")) {
            teks = teks.substring(1);
        } else {
            teks = "-" + teks;
        }
        
        // Tampilkan kembali ke layar dan format ulang sesuai format Indonesia
        layar.setText(teks);
        formatLiveInput();

        // Jika tombol +/- ditekan setelah hasil ditampilkan,
        // maka nilai ini dianggap sebagai nilai awal baru
        if (hasilDitampilkan) {
            angkaAwal = teks;   // reset basis hitung
            sign = "";
            tanda = "";
            hasilDitampilkan = false;
            sedangInput = false;
        return;
        }
        sedangInput = true;
    }//GEN-LAST:event_button_plusminusActionPerformed

    /**
    * Menghapus seluruh data dan status kalkulator.
    * 
    * Semua variabel perhitungan dikembalikan
    * ke kondisi awal sehingga pengguna dapat
    * memulai perhitungan dari awal.
    */
    private void button_clearallActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_clearallActionPerformed
        angkaAwal = "";
        angkaAkhir = "";
        sign = "";
        tanda = "";
        layar.setText("0");
        sedangInput = false;
        hasilDitampilkan = false;
    }//GEN-LAST:event_button_clearallActionPerformed
    
    /**
    * Mengubah nilai yang ditampilkan menjadi persen (dibagi 100)
    * Hasil persen dianggap sebagai hasil akhir sehingga
    * input selanjutnya dimulai dari angka baru
    */
    private void button_persenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_persenActionPerformed
        String teks = layar.getText();
        if (teks.equals("") || teks.equals("0")) return;
            double nilai = parseAngka(teks);
            double hasil = nilai / 100;
            layar.setText(formatHasil(hasil));
            // anggap hasil persen sebagai hasil akhir
            angkaAwal = layar.getText();
            sign = "";
            tanda = "";

            hasilDitampilkan = true;
            sedangInput = false;
    }//GEN-LAST:event_button_persenActionPerformed
    
    /**
    * Menampilkan informasi kalkulator yang dibaca
    * dari file teks txt ke dalam dialog pop-up
    */
    private void button_infoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_infoActionPerformed
        JOptionPane.showMessageDialog(
        this,
        dbInfo.getAllInfo(),
        "Informasi Kalkulator",
        JOptionPane.INFORMATION_MESSAGE
    );
    }//GEN-LAST:event_button_infoActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(kalkulator1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(kalkulator1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(kalkulator1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(kalkulator1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new kalkulator1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton button_0;
    private javax.swing.JButton button_1;
    private javax.swing.JButton button_2;
    private javax.swing.JButton button_3;
    private javax.swing.JButton button_4;
    private javax.swing.JButton button_5;
    private javax.swing.JButton button_6;
    private javax.swing.JButton button_7;
    private javax.swing.JButton button_8;
    private javax.swing.JButton button_9;
    private javax.swing.JButton button_bagi;
    private javax.swing.JButton button_clear;
    private javax.swing.JButton button_clearall;
    private javax.swing.JButton button_equals;
    private javax.swing.JButton button_info;
    private javax.swing.JButton button_kali;
    private javax.swing.JButton button_koma;
    private javax.swing.JButton button_kurang;
    private javax.swing.JButton button_persen;
    private javax.swing.JButton button_plus;
    private javax.swing.JButton button_plusminus;
    private javax.swing.JTextField layar;
    // End of variables declaration//GEN-END:variables
}
