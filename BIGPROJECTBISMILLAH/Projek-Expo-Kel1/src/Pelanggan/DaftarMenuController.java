package Pelanggan;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Menu;
import java.io.IOException;
import java.util.List;

public class DaftarMenuController {

    @FXML private GridPane menuGrid;
    private List<Menu> daftarMenu;

    @FXML
    public void initialize() {
        daftarMenu = Menu.getAllMenu();

        if (daftarMenu == null || daftarMenu.isEmpty()) {
            daftarMenu = List.of(
                new Menu("M001", "Nasi Box Spesial", "Nasi putih, ayam goreng, tempe", 25000, "aktif"),
                new Menu("M002", "Nasi Gudeg Komplit", "Nasi gudeg, ayam, krecek", 28000, "aktif"),
                new Menu("M003", "Nasi Padang", "Rendang, gulai, sambal", 30000, "aktif"),
                new Menu("M004", "Ayam Bakar", "Ayam bakar, nasi, lalapan", 32000, "aktif"),
                new Menu("M005", "Mie Goreng", "Mie, udang, telur, sayur", 20000, "aktif"),
                new Menu("M006", "Prasmanan", "Paket acara 50+ porsi", 45000, "aktif")
            );
        }

        int row = 0;
        int col = 0;
        for (Menu m : daftarMenu) {
            VBox card = buatCardMenu(m);
            menuGrid.add(card, col, row);
            col++;
            if (col == 2) {
                col = 0;
                row++;
            }
        }
    }

    private VBox buatCardMenu(Menu m) {
        VBox card = new VBox(8);
        card.setStyle("-fx-background-color: white; -fx-border-color: #E0E0E0; -fx-border-radius: 10; -fx-padding: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 8, 0, 0, 3);");
        card.setPrefWidth(300);
        card.setPrefHeight(280);

        // ===== FOTO MENU (PAKE IMAGEVIEW) =====
        ImageView foto = new ImageView();
        foto.setFitWidth(260);
        foto.setFitHeight(140);
        foto.setPreserveRatio(false);
        foto.setStyle("-fx-border-radius: 6; -fx-background-radius: 6;");

        // Coba load gambar dari folder images/menu/
        String imagePath = "/images/menu/" + getImageName(m.getNamaMenu());
        try {
            Image img = new Image(getClass().getResourceAsStream(imagePath));
            if (img != null && !img.isError()) {
                foto.setImage(img);
            } else {
                // fallback ke placeholder
                foto.setImage(new Image(getClass().getResourceAsStream("/images/menu/placeholder.jpg")));
            }
        } catch (Exception e) {
            // fallback: pake emoji
            foto.setImage(null);
        }

        // Nama Menu
        Label lblNama = new Label(m.getNamaMenu());
        lblNama.setStyle("-fx-font-weight: bold; -fx-font-size: 16; -fx-fill: #000000;");

        // Deskripsi
        Label lblDeskripsi = new Label(m.getDeskripsi());
        lblDeskripsi.setStyle("-fx-font-size: 12; -fx-fill: #666666;");
        lblDeskripsi.setWrapText(true);

        // Harga
        Label lblHarga = new Label("Rp " + String.format("%,.0f", m.getHarga()));
        lblHarga.setStyle("-fx-font-weight: bold; -fx-font-size: 16; -fx-fill: #F54D2D;");

        // Tombol Pesan
        Button btnPesan = new Button("Pesan");
        btnPesan.setStyle("-fx-background-color: #F54D2D; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-font-size: 14; -fx-padding: 8 16;");
        btnPesan.setPrefWidth(150.0);
        btnPesan.setOnAction(e -> bukaBuatPesanan(m.getNamaMenu(), m.getHarga()));

        // Susun card
        card.getChildren().addAll(foto, lblNama, lblDeskripsi, lblHarga, btnPesan);
        return card;
    }

    // ===== KONVERSI NAMA MENU KE NAMA FILE GAMBAR =====
    private String getImageName(String namaMenu) {
    switch (namaMenu) {
        case "Nasi Box Spesial":
            return "nasi_box.jpg";
        case "Nasi Gudeg Komplit":
            return "nasi_gudeg.jpg";
        case "Nasi Padang":
            return "nasi_padang.jpg";
        case "Ayam Bakar":
            return "ayam_bakar.jpg";
        case "Mie Goreng":
            return "mie_goreng.jpg";
        case "Prasmanan":
            return "prasmanan.jpg";
        default:
            return "placeholder.jpg";
    }
}

    private void bukaBuatPesanan(String namaMenu, double harga) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Pelanggan/BuatPesanan.fxml"));
            Parent root = loader.load();

            BuatPesananController controller = loader.getController();
            controller.setMenuPilihan(namaMenu);

            Stage stage = (Stage) menuGrid.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Buat Pesanan - SINARING");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}