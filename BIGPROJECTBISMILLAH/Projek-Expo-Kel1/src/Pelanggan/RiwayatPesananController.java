package Pelanggan;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Pesanan;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RiwayatPesananController {

    @FXML private VBox riwayatContainer;

    @FXML
    public void initialize() {
        // ===== GUNAKAN DUMMY DATA SEMENTARA =====
        List<Pesanan> daftar = new ArrayList<>();
        daftar.add(new Pesanan("ORD-011", "Pelanggan Aktif", "Nasi Box Spesial", 10, "25 Jun 2026", "Jl. Contoh No. 1", "", "Dikirim", "Lunas", 250000));
        daftar.add(new Pesanan("ORD-009", "Pelanggan Aktif", "Nasi Gudeg Komplit", 5, "18 Jun 2026", "Jl. Contoh No. 2", "", "Dikirim", "Lunas", 140000));
        daftar.add(new Pesanan("ORD-012", "Pelanggan Aktif", "Catering Prasmanan", 50, "10 Jul 2026", "Jl. Contoh No. 3", "", "Dikonfirmasi", "DP", 2250000));

        if (daftar == null || daftar.isEmpty()) {
            Label empty = new Label("Belum ada pesanan.");
            empty.setStyle("-fx-font-size: 14; -fx-fill: #666666;");
            riwayatContainer.getChildren().add(empty);
            return;
        }

        for (Pesanan p : daftar) {
            VBox card = buatCard(p);
            riwayatContainer.getChildren().add(card);
        }
    }

    private VBox buatCard(Pesanan p) {
        VBox card = new VBox(5);
        card.setStyle("-fx-background-color: white; -fx-border-color: #FAF5EC; -fx-border-radius: 8; -fx-padding: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);");

        // ID
        Label lblId = new Label(p.getIdPesanan());
        lblId.setStyle("-fx-font-weight: bold; -fx-font-size: 16; -fx-fill: #F54D2D;");

        // Status
        Label lblStatus = new Label(p.getStatusPesanan());
        String color = p.getStatusPesanan().equalsIgnoreCase("Dikirim") ? "#2E7D32" : "#F39C12";
        lblStatus.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-padding: 2 8 2 8; -fx-background-radius: 4; -fx-font-size: 11;");

        // Status Bayar
        Label lblBayar = new Label(p.getStatusPembayaran());
        lblBayar.setStyle("-fx-background-color: #1B5E20; -fx-text-fill: white; -fx-padding: 2 8 2 8; -fx-background-radius: 4; -fx-font-size: 11;");

        // Menu
        Label lblMenu = new Label(p.getNamaMenu());
        lblMenu.setStyle("-fx-font-weight: bold; -fx-font-size: 14; -fx-fill: #000000;");

        // Detail
        Label lblDetail = new Label(p.getJumlahPorsi() + " porsi • " + p.getTanggalPengiriman());
        lblDetail.setStyle("-fx-font-size: 12; -fx-fill: #666666;");

        // Harga
        Label lblHarga = new Label("Rp " + String.format("%,.0f", p.getTotalHarga()));
        lblHarga.setStyle("-fx-font-weight: bold; -fx-font-size: 16; -fx-fill: #F54D2D;");

        // Tombol Pesan Ulang
        Button btnUlang = new Button("Pesan Ulang");
        btnUlang.setStyle("-fx-background-color: #F54D2D; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 6 16;");
        btnUlang.setOnAction(e -> bukaBuatPesanan(p));

        HBox statusBox = new HBox(10, lblStatus, lblBayar);
        statusBox.setStyle("-fx-padding: 0 0 5 0;");

        card.getChildren().addAll(lblId, statusBox, lblMenu, lblDetail, lblHarga, btnUlang);
        return card;
    }

    private void bukaBuatPesanan(Pesanan pesananLama) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Pelanggan/BuatPesanan.fxml"));
            Parent root = loader.load();

            BuatPesananController controller = loader.getController();
            controller.setDataPesanLama(pesananLama);

            Stage stage = (Stage) riwayatContainer.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Buat Pesanan - SINARING");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}