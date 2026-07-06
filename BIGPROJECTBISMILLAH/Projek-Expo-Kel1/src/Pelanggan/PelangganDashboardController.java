package Pelanggan;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;

public class PelangganDashboardController {

    @FXML private AnchorPane paneKontenTengah;
    @FXML private Text txtNamaUser;
    @FXML private Button btnDashboard;
    @FXML private Button btnDaftarMenu;
    @FXML private Button btnBuatPesanan;
    @FXML private Button btnRiwayatPesanan;
    @FXML private Button btnLangganan;
    @FXML private Button btnPembayaran;

    private String userAktifSession = "Pelanggan Aktif";

    @FXML
    public void initialize() {
        txtNamaUser.setText(userAktifSession);
        // Default ke Daftar Menu
        bukaHalamanKonten("/Pelanggan/DaftarMenu.fxml");
        setActiveMenu(btnDaftarMenu);
    }

    private void bukaHalamanKonten(String fxmlPath) {
        try {
            Parent halaman = FXMLLoader.load(getClass().getResource(fxmlPath));
            paneKontenTengah.getChildren().setAll(halaman);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setActiveMenu(Button activeButton) {
        // Reset semua tombol ke inactive
        String inactiveStyle = "-fx-font-family: 'Roboto'; -fx-font-size: 15px; -fx-background-color: transparent; -fx-text-fill: #333333; -fx-alignment: center-left; -fx-background-radius: 6;";
        btnDaftarMenu.setStyle(inactiveStyle);
        btnBuatPesanan.setStyle(inactiveStyle);
        btnRiwayatPesanan.setStyle(inactiveStyle);
        btnLangganan.setStyle(inactiveStyle);
        btnPembayaran.setStyle(inactiveStyle);

        // Set tombol yang aktif ke style orange
        String activeStyle = "-fx-font-family: 'Roboto'; -fx-font-size: 15px; -fx-font-weight: bold; -fx-background-color: #F54D2D; -fx-text-fill: white; -fx-alignment: center-left; -fx-background-radius: 6;";
        activeButton.setStyle(activeStyle);
    }

    @FXML void tampilkanDaftarMenu(ActionEvent event) { 
        bukaHalamanKonten("/Pelanggan/DaftarMenu.fxml");
        setActiveMenu(btnDaftarMenu);
    }

    @FXML void tampilkanBuatPesanan(ActionEvent event) { 
        bukaHalamanKonten("/Pelanggan/BuatPesanan.fxml");
        setActiveMenu(btnBuatPesanan);
    }

    @FXML void tampilkanRiwayatPesanan(ActionEvent event) { 
        bukaHalamanKonten("/Pelanggan/RiwayatPesanan.fxml");
        setActiveMenu(btnRiwayatPesanan);
    }

    @FXML void tampilkanLangganan(ActionEvent event) { 
        bukaHalamanKonten("/Pelanggan/Langganan.fxml");
        setActiveMenu(btnLangganan);
    }

    @FXML void tampilkanPembayaran(ActionEvent event) { 
        bukaHalamanKonten("/Pelanggan/Pembayaran.fxml");
        setActiveMenu(btnPembayaran);
    }

    public void handleLogout(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/Login/Login.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("SINARING - Login");
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}