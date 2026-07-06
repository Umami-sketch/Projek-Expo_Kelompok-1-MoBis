package Login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.User;

public class LoginController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblPesanError;

    @FXML
    public void handleLogin(ActionEvent event) {
        String inputUser = txtUsername.getText().trim();
        String inputPass = txtPassword.getText().trim();

        if (inputUser.isEmpty() || inputPass.isEmpty()) {
            lblPesanError.setText("Username dan Password wajib diisi!");
            return;
        }

        User userAktif = User.laksanakanLogin(inputUser, inputPass);

        if (userAktif != null) {
            try {
                String fxmlPath = "";
                String judulWindow = "";
                String role = userAktif.getRole();

                // ===== CEK ROLE =====
                if (role.equalsIgnoreCase("Admin")) {
                    fxmlPath = "/Admin/AdminDashboard.fxml";
                    judulWindow = "SINARING - Dashboard Admin";
                } else if (role.equalsIgnoreCase("Owner")) {
                    fxmlPath = "/Owner/OwnerDashboard.fxml";
                    judulWindow = "SINARING - Dashboard Owner";
                } else {
                    fxmlPath = "/Pelanggan/PelangganDashboard.fxml";
                    judulWindow = "SINARING - Dashboard Pelanggan";
                }

                Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setTitle(judulWindow);
                stage.setScene(new Scene(root, 1000, 650));
                stage.show();
            } catch (Exception e) {
                lblPesanError.setText("Gagal memuat halaman dashboard!");
                e.printStackTrace();
            }
        } else {
            lblPesanError.setText("Akun salah atau belum terdaftar! Silakan registrasi.");
        }
    }

    @FXML
    public void keHalamanRegistrasi(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/Login/Registrasi.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("SINARING - Registrasi");
            stage.setScene(new Scene(root, 400, 300));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}