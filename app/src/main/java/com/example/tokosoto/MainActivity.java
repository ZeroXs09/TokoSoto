package com.example.tokosoto;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    EditText Namapaket, harga, jumlahpesan, jumlahharga, diskon, totalbayar, uangpembayaran, kembali, Keterangan;

    Button proses, bayar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.soto);

        Keterangan = findViewById(R.id.NamaKeterangan);
        Namapaket = findViewById(R.id.NamaMenu);
        harga = findViewById(R.id.NamaHarga);
        jumlahpesan = findViewById(R.id.NamaPesan);
        jumlahharga = findViewById(R.id.NamaJumlahHarga);
        diskon = findViewById(R.id.NamaDiskon);
        totalbayar = findViewById(R.id.NamaDibayar);
        uangpembayaran = findViewById(R.id.NamaPembayaran);
        kembali = findViewById(R.id.NamaKembali);
        proses = findViewById(R.id.PROSES);
        bayar = findViewById(R.id.BAYAR);


        proses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String namapaketmenu = Namapaket.getText().toString();
                String namaHarga = harga.getText().toString();
                String Pesanan = jumlahpesan.getText().toString();


                if (namapaketmenu.isEmpty() || namaHarga.isEmpty() || Pesanan.isEmpty()) {
                    Keterangan.setText("Isi semua data terlebih dahulu!");
                    return;
                }


                int namaharga = Integer.parseInt(namaHarga);
                int pesanan = Integer.parseInt(Pesanan);


                int jmlHarga = namaharga * pesanan;


                double diskonValue;
                if (pesanan > 9) {
                    diskonValue = jmlHarga * 0.10;
                } else if (pesanan > 4) {
                    diskonValue = jmlHarga * 0.07;
                } else if (pesanan > 1) {
                    diskonValue = jmlHarga * 0.05;
                } else {
                    diskonValue = 0;
                }


                double total = jmlHarga - diskonValue;


                jumlahharga.setText(String.valueOf(jmlHarga));
                diskon.setText(String.valueOf((int) diskonValue));
                totalbayar.setText(String.valueOf((int) total));


                Keterangan.setText("Berhasil Memproses!");
            }
        });

        bayar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String totalBayarStr = totalbayar.getText().toString();
                String uangPembayaranStr = uangpembayaran.getText().toString();


                if (totalBayarStr.isEmpty() || uangPembayaranStr.isEmpty()) {
                    Keterangan.setText("Total dan uang pembayaran harus di isi!");
                    return;
                }

                double total = Double.parseDouble(totalBayarStr);
                double uang = Double.parseDouble(uangPembayaranStr);

                double hasilKembali = uang - total;

                kembali.setText(String.valueOf(hasilKembali));

                if (hasilKembali < 0) {
                    Keterangan.setText("Uang kurang!");
                } else {
                    Keterangan.setText("Pembayaran berhasil!");
                }
            }
        });








    }
}